package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

@rg0.a2
@tw4.a(19)
/* loaded from: classes7.dex */
public class SnsSelectConversationUI extends MMBaseSelectContactUI {
    public static final int P = h5.g(1, 2);
    public RelativeLayout D;
    public RelativeLayout E;
    public LinearLayout F;
    public ImageView G;
    public TextView H;
    public int K;
    public ib L;
    public List M;
    public final boolean I = true;

    /* renamed from: J */
    public List f193642J = new LinkedList();
    public final MenuItem.OnMenuItemClickListener N = new wb(this);

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 == 1) {
            ((LinkedList) this.f193642J).remove(str);
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.k(str);
            r7(this.f193642J);
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public String P5(com.tencent.mm.ui.contact.item.d dVar) {
        String str = dVar.f193927r;
        if (str == null || !com.tencent.mm.storage.d3.H3(str)) {
            return null;
        }
        List<String> list = this.f193642J;
        int i16 = 0;
        if (list != null) {
            for (String str2 : list) {
                ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                if (nt0.s1.y(str2)) {
                    i16++;
                }
            }
        }
        if (i16 != 0) {
            return getString(R.string.ig2, Integer.valueOf(i16));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        ib ibVar = new ib(this, this.M, true, this.I, false, this.K);
        this.L = ibVar;
        return ibVar;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return new e5((MMBaseSelectContactUI) this, this.M, true, this.B, false, true);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        int[] intArrayExtra = getIntent().getIntArrayExtra("search_range");
        return intArrayExtra != null ? intArrayExtra : super.U6();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        String stringExtra = getIntent().getStringExtra("Select_Conv_ui_title");
        return (stringExtra == null || stringExtra.length() <= 0) ? getString(R.string.jgi) : stringExtra;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException, ClassNotFoundException {
        String str;
        boolean z16;
        int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
        if (headerViewsCount < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationUI", "Click HeaderView position=%d", Integer.valueOf(i16));
            o7();
            return;
        }
        com.tencent.mm.ui.contact.item.d item = S6().getItem(headerViewsCount);
        if (item == null || (str = item.f193927r) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationUI", "ClickUser=%s", str);
        if (com.tencent.mm.storage.d3.E4(str)) {
            Intent intent = new Intent();
            intent.setClass(this, SnsSelectConversationMemberUI.class);
            intent.putExtra("no_result_tip", getContext().getString(R.string.jhp));
            intent.putExtra("Select_Conv_User", com.tencent.mm.sdk.platformtools.x8.c1(this.f193642J, ","));
            intent.putExtra("select_chatroom_name", str);
            startActivityForResult(intent, 6);
        } else {
            if ("conversationboxservice".equals(str)) {
                Intent intent2 = new Intent();
                intent2.setClass(this, SnsSelectFromConvBoxUI.class);
                intent2.putExtras(getIntent().getExtras());
                intent2.putExtra("KIsMultiSelect", true);
                intent2.putExtra("Select_Conv_User", com.tencent.mm.sdk.platformtools.x8.c1(this.f193642J, ","));
                startActivityForResult(intent2, 7);
                tw4.f.a(getContext(), intent2);
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                return;
            }
            if (!((LinkedList) this.f193642J).contains(str) && p7(((LinkedList) this.f193642J).size() + 1)) {
                P6();
                return;
            }
            P6();
            if (TextUtils.isEmpty(str) || !str.contains("openim")) {
                MultiSelectContactView multiSelectContactView = this.f193526i;
                if (multiSelectContactView != null) {
                    multiSelectContactView.d(str);
                }
                if (((LinkedList) this.f193642J).contains(str)) {
                    ((LinkedList) this.f193642J).remove(str);
                    com.tencent.mm.plugin.sns.statistics.c0.f155083a.k(str);
                } else {
                    ((LinkedList) this.f193642J).add(str);
                    com.tencent.mm.plugin.sns.statistics.c0.f155083a.a(str, 1);
                }
            } else {
                tw4.e1.s(getContext(), getString(R.string.jhm), "", new SnsSelectConversationUI$$a());
            }
        }
        r7(this.f193642J);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.K = getIntent().getIntExtra("Select_Conv_Type", P);
        HashSet hashSet = new HashSet();
        hashSet.addAll(h5.b());
        hashSet.addAll(h5.c());
        String stringExtra = getIntent().getStringExtra("Select_block_List");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            hashSet.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")));
        }
        if (h5.d(this.K, 2)) {
            HashSet hashSetG = nt0.b2.g();
            hashSetG.remove("filehelper");
            hashSet.addAll(hashSetG);
        }
        if (!h5.d(this.K, 4)) {
            hashSet.remove("conversationboxservice");
        }
        ArrayList arrayList = new ArrayList();
        this.M = arrayList;
        arrayList.addAll(hashSet);
        List list = this.M;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int size = list.size();
        list.addAll(qp4.c.a());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationUI", "[fillBlockList] cost:%sms size:%s block size:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(size), Integer.valueOf(list.size() - size));
        n7();
        this.f193642J = new LinkedList();
        String stringExtra2 = getIntent().getStringExtra("Select_Contact");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
            return;
        }
        this.f193642J.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra2.split(",")));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return !(this instanceof SnsSelectFromConvBoxUI);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(-1, R.anim.e1);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void g7() {
        super.g7();
        hideVKB();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        super.initView();
        this.D = (RelativeLayout) findViewById(R.id.lls);
        this.E = (RelativeLayout) findViewById(R.id.gzk);
        this.F = (LinearLayout) findViewById(R.id.chj);
        this.G = (ImageView) this.D.findViewById(R.id.h6y);
        TextView textView = (TextView) this.D.findViewById(R.id.gze);
        this.H = textView;
        oj.p0(textView.getPaint());
        this.H.setText(getString(R.string.iex));
        ((TextView) this.D.findViewById(R.id.ci2)).setText(getString(R.string.ifk));
        ImageView imageView = this.G;
        if (imageView != null) {
            imageView.setImageResource(R.raw.icons_filled_contacts);
        }
        this.F.setOnClickListener(new ub(this));
        List list = this.f193642J;
        MultiSelectContactView multiSelectContactView = this.f193526i;
        if (multiSelectContactView != null) {
            multiSelectContactView.e(list);
        }
        r7(list);
        this.f193522e.setOnScrollListener(new tb(this));
    }

    public void n7() {
        addTextOptionMenu(1, getString(R.string.jbc), this.N, null, com.tencent.mm.ui.xa.GREEN);
        q7();
    }

    public final void o7() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationUI", "selectContactFromAddressUI", null);
        Intent intent = new Intent();
        intent.setClass(this, SnsSelectConversationAddressUI.class);
        intent.putExtra("Contact_Compose", true);
        intent.putExtra("List_Type", 1);
        intent.putExtra("Add_address_titile", getContext().getString(R.string.jgi));
        intent.putExtra("footer_tip", getContext().getString(R.string.jhf));
        intent.putExtra("Contact_GroupFilter_Type", "@micromsg.qq.com");
        intent.putExtra("Block_list", nt0.w1.s());
        intent.putExtra("Select_Conv_User", com.tencent.mm.sdk.platformtools.x8.c1(this.f193642J, ","));
        intent.putExtra("sns_address_count", this.f193642J.size());
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(6);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(this, arrayList.toArray(), "com/tencent/mm/ui/contact/SnsSelectConversationUI", "selectContactFromAddressUI", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationUI", "onActivityResult, requestCode = " + i16 + ", resultCode = " + i17 + ", data = null", null);
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            ((LinkedList) this.f193642J).clear();
            ((LinkedList) this.f193642J).addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")));
            List list = this.f193642J;
            MultiSelectContactView multiSelectContactView = this.f193526i;
            if (multiSelectContactView != null) {
                multiSelectContactView.e(list);
            }
            r7(list);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectConversationUI", "onActivityResult, requestCode = " + i16 + ", resultCode = " + i17 + ", data = " + intent.toString(), null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.g7();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        qo4.l1.c(this);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeAllOptionMenu();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public final boolean p7(int i16) {
        if (i16 <= 10) {
            return false;
        }
        tw4.e1.s(getContext(), getString(R.string.jhs, Integer.valueOf(getIntent().getIntExtra("max_limit_num", 10))), "", new xb(this));
        return true;
    }

    public void q7() {
        MultiSelectContactView multiSelectContactView = this.f193526i;
        if (multiSelectContactView != null) {
            multiSelectContactView.setVisibility(0);
        }
        List list = this.f193642J;
        if (list != null && list.size() > 0) {
            updateOptionMenuText(1, String.format("%s(%d/%d)", getString(R.string.jbc), Integer.valueOf(this.f193642J.size()), 10));
            updateOptionMenuStyle(1, com.tencent.mm.ui.xa.GREEN);
            enableOptionMenu(1, true);
        } else {
            updateOptionMenuText(1, getString(R.string.jbc));
            enableOptionMenu(1, false);
            if (!(this instanceof SnsSelectFromConvBoxUI)) {
                Z6();
            }
        }
    }

    public void r7(List list) {
        q7();
        ib ibVar = this.L;
        if (ibVar != null) {
            ibVar.A(list);
        }
        S6().notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.f193642J.contains(str);
    }
}
