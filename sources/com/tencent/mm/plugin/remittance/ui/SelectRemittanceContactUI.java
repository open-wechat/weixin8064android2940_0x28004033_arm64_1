package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GroupPayPfClickReportStruct;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

@tw4.a(19)
/* loaded from: classes7.dex */
public class SelectRemittanceContactUI extends MMBaseSelectContactUI {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f148282J = 0;
    public List D;
    public List E;
    public List F;
    public String G;
    public View H;
    public int I;

    public static void n7(int i16) {
        GroupPayPfClickReportStruct groupPayPfClickReportStruct = new GroupPayPfClickReportStruct();
        groupPayPfClickReportStruct.f55559d = i16;
        groupPayPfClickReportStruct.k();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.z4 Q6() {
        return new e2(this, this.E, this.D, this.I, true);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.n4 R6() {
        return new com.tencent.mm.ui.contact.e5(this, this.D, false, this.B);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        int i16 = this.I;
        return (i16 == 1 || i16 == 3) ? new int[]{131072, 131075} : new int[]{131072};
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        int i16 = this.I;
        return (i16 == 1 || i16 == 3) ? getString(R.string.kze) : getString(R.string.i1h);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        int i17;
        boolean z16 = false;
        if (i16 < this.f193522e.getHeaderViewsCount()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "Click HeaderView position=%d", Integer.valueOf(i16));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "doCallSelectContactUI", null);
            Intent intent = new Intent();
            int i18 = this.I;
            if (i18 == 1 || i18 == 3) {
                com.tencent.mm.ui.contact.h5.e();
                intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193825a, 16384, 64, 4096, 262144));
                intent.putExtra("min_limit_num", 1);
                intent.putExtra("block_contact", getIntent().getStringExtra("Select_block_List"));
                intent.putExtra("titile", getString(R.string.kzg));
                intent.putExtra("without_openim", true);
            } else {
                int iG = com.tencent.mm.ui.contact.h5.g(16, 1, 2, 4, 16384);
                intent.putExtra("list_type", 0);
                intent.putExtra("list_attr", iG);
                intent.putExtra("titile", getString(R.string.i1e));
                intent.putExtra("sub_title", getString(R.string.l18));
            }
            oq4.l.v(this, ".ui.contact.SelectContactUI", intent, 1);
            overridePendingTransition(R.anim.f34704df, R.anim.f34631bd);
            return;
        }
        com.tencent.mm.ui.contact.item.d dVar = (com.tencent.mm.ui.contact.item.d) this.f193522e.getAdapter().getItem(i16);
        if (dVar == null || (str = dVar.f193927r) == null) {
            return;
        }
        if (com.tencent.mm.storage.d3.e4(str) || com.tencent.mm.storage.d3.d4(str)) {
            Object[] objArr = new Object[1];
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            objArr[0] = str == null ? "null" : str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "username[%s] is openime || oepnimechatroom", objArr);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            tw4.e1.D(this, com.tencent.mm.storage.d3.e4(str) ? context.getString(R.string.kzd) : context.getString(R.string.kzc), "", getString(R.string.l_e), false, new o8(this));
            return;
        }
        o7(dVar.f193927r);
        if (S6() instanceof e2) {
            int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
            e2 e2Var = (e2) S6();
            int i19 = e2Var.f148373o;
            if (i19 >= 0 && ((i17 = e2Var.f148374p) < 0 || (headerViewsCount > i19 && headerViewsCount < i17))) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 6, 1);
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        this.I = getIntent().getIntExtra("key_from_scene", 0);
        String stringExtra = getIntent().getStringExtra("recent_remittance_contact_list");
        this.E = new ArrayList();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            this.E = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(","));
        }
        if (this.I == 3) {
            this.G = getIntent().getStringExtra("key_title");
            String stringExtra2 = getIntent().getStringExtra("key_include_username_list");
            this.F = new ArrayList();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                this.F = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra2.split(","));
            }
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(com.tencent.mm.ui.contact.h5.b());
        hashSet.addAll(nt0.b2.g());
        String stringExtra3 = getIntent().getStringExtra("Select_block_List");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
            hashSet.addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra3.split(",")));
        }
        ArrayList arrayList = new ArrayList();
        this.D = arrayList;
        arrayList.addAll(hashSet);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void g7() {
        super.g7();
        hideVKB();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void i7(ListView listView, int i16) {
        if (this.H == null) {
            View viewInflate = View.inflate(this, R.layout.cjm, null);
            this.H = viewInflate.findViewById(R.id.cgi);
            TextView textView = (TextView) viewInflate.findViewById(R.id.o_q);
            int i17 = this.I;
            if (i17 == 1 || i17 == 3) {
                textView.setText(R.string.kz8);
            } else {
                textView.setText(R.string.i0e);
            }
            viewInflate.setAccessibilityDelegate(new p8(this));
            listView.addHeaderView(viewInflate);
        }
        View view = this.H;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/SelectRemittanceContactUI", "setHeaderView", "(Landroid/widget/ListView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/remittance/ui/SelectRemittanceContactUI", "setHeaderView", "(Landroid/widget/ListView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.List] */
    public final void o7(String str) {
        ArrayList arrayList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "doClickUser=%s", str);
        boolean z16 = true;
        if (!(this.I == 3)) {
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_User", str);
            setResult(-1, intent);
            finish();
            hideVKB();
            return;
        }
        if (!com.tencent.mm.storage.d3.E4(str)) {
            if (!((ArrayList) this.F).contains(str)) {
                r7();
                return;
            }
            if (((ArrayList) this.F).size() != 1) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(str);
                q7(str, arrayList2, 1);
                return;
            } else {
                String str2 = this.G;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(str);
                p7(str, arrayList3, str2);
                return;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "illegal chatroomName", null);
            arrayList = new ArrayList();
        } else if (com.tencent.mm.storage.d3.E4(str)) {
            try {
                ?? D1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().d1(str);
                arrayList = D1;
                if (D1 == 0) {
                    arrayList = new ArrayList();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectRemittanceContactUI", "getChatroomMemberList error! %s", e16.getMessage());
                arrayList = new ArrayList();
            }
        } else {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(nt0.w1.s());
            arrayList4.add(str);
            arrayList = arrayList4;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (com.tencent.mm.sdk.platformtools.x8.D0((String) it.next(), nt0.w1.s())) {
                break;
            }
        }
        if (!z16) {
            r7();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectRemittanceContactUI", "self no in chatroom(%s)", str);
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = ((ArrayList) this.F).iterator();
        while (it5.hasNext()) {
            String str3 = (String) it5.next();
            if (arrayList.contains(str3)) {
                arrayList5.add(str3);
            }
        }
        if (arrayList5.size() == 0) {
            r7();
        } else if (arrayList5.size() == ((ArrayList) this.F).size()) {
            p7(str, arrayList5, this.G);
        } else {
            q7(str, arrayList5, arrayList5.size());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "onActivityResult, requestCode = " + i16 + ", resultCode = " + i17 + ", data = " + intent.toString(), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "onActivityResult, requestCode = " + i16 + ", resultCode = " + i17 + ", data = null", null);
        }
        if (i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectRemittanceContactUI", "onActivityResult, unknown requestCode = " + i16, null);
        } else if (i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "getIntent = " + getIntent(), null);
            if (!(this.I == 3)) {
                setResult(-1, intent);
                finish();
            } else {
                String stringExtra = intent.getStringExtra("Select_Conv_User");
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    return;
                }
                o7(stringExtra);
            }
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getContentView().post(new n8(this));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            return true;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            g7();
        }
        return super.onKeyUp(i16, keyEvent);
    }

    public void p7(String str, ArrayList arrayList, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "showLaunchComfirmDialog()", null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            str2 = getString(R.string.g_x);
        }
        qo4.o1 o1Var = (qo4.o1) bv4.n0.c(qo4.o1.class);
        ((xp4.j1) o1Var).da(getController(), str, getString(R.string.f45701a1) + str2, getString(R.string.f45700a0), new t8(this, str, arrayList));
        n7(11);
    }

    public final void q7(String str, ArrayList arrayList, int i16) {
        n7(17);
        tw4.e1.B(this, getString(R.string.kza, Integer.valueOf(i16)), "", getString(R.string.kz_), getString(R.string.f46319sg), false, new q8(this, str, arrayList), new r8(this));
    }

    public final void r7() {
        n7(16);
        tw4.e1.D(this, getString(R.string.kzb), "", getString(R.string.l_e), false, new s8(this));
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(iz0.b.class);
    }
}
