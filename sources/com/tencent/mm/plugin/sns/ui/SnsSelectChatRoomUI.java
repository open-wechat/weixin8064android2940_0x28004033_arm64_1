package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class SnsSelectChatRoomUI extends MMBaseSelectContactUI {
    public static final /* synthetic */ int G = 0;
    public final HashSet D = new HashSet();
    public int E = -1;
    public final com.tencent.mm.sdk.platformtools.e4 F = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), new com.tencent.mm.sdk.platformtools.d4() { // from class: com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI$$a
        @Override // com.tencent.mm.sdk.platformtools.d4
        public final boolean onTimerExpired() {
            int i16 = SnsSelectChatRoomUI.G;
            SnsSelectChatRoomUI snsSelectChatRoomUI = this.f157585d;
            snsSelectChatRoomUI.getClass();
            SnsMethodCalculate.markStartTimeMs("lambda$new$0", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            snsSelectChatRoomUI.setMMSubTitle(snsSelectChatRoomUI.V6());
            snsSelectChatRoomUI.setMMSubTitleColor(snsSelectChatRoomUI.getContext().getColor(R.color.a2y));
            if (snsSelectChatRoomUI.W6() > 0.0f) {
                snsSelectChatRoomUI.setMMSubTitleSize(snsSelectChatRoomUI.W6());
            }
            if (com.tencent.mm.ui.oj.C()) {
                snsSelectChatRoomUI.setMMSubTitleColor(snsSelectChatRoomUI.getContext().getColor(R.color.by));
            } else {
                snsSelectChatRoomUI.setMMSubTitleColor(snsSelectChatRoomUI.getContext().getColor(R.color.UN_BW_0_Alpha_0_9));
            }
            SnsMethodCalculate.markEndTimeMs("lambda$new$0", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            return false;
        }
    }, false);

    public static void n7(SnsSelectChatRoomUI snsSelectChatRoomUI, com.tencent.mm.storage.d3 d3Var) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        snsSelectChatRoomUI.getClass();
        SnsMethodCalculate.markStartTimeMs("goToRoomMember", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        String strH1 = d3Var.h1();
        Intent intent = new Intent(snsSelectChatRoomUI, (Class<?>) SnsChatRoomMemberUI.class);
        ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
        List listM = nt0.s1.m(strH1);
        int size = listM != null ? ((LinkedList) listM).size() : 0;
        int intExtra = snsSelectChatRoomUI.getIntent().getIntExtra("CONTACT_INFO_UI_SOURCE", 10);
        intent.putExtra("RoomInfo_Id", strH1);
        intent.putExtra("room_member_count", size);
        intent.putExtra("Add_address_titile", snsSelectChatRoomUI.getString(R.string.jbh));
        intent.putExtra("room_name", d3Var.h1());
        intent.putExtra("CONTACT_INFO_UI_SOURCE", intExtra);
        snsSelectChatRoomUI.startActivityForResult(intent, 1);
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.H(strH1);
        SnsMethodCalculate.markEndTimeMs("goToRoomMember", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("onSelectChange", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        if (i16 == 1) {
            HashSet hashSet = this.D;
            hashSet.remove(str);
            S6().notifyDataSetChanged();
            int size = hashSet.size();
            SnsMethodCalculate.markStartTimeMs("updateUIOnSelectChange", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            l7(size);
            SnsMethodCalculate.markEndTimeMs("updateUIOnSelectChange", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        }
        SnsMethodCalculate.markEndTimeMs("onSelectChange", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.z4 Q6() {
        SnsMethodCalculate.markStartTimeMs("createInitAdapter", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        boolean booleanExtra = getIntent().getBooleanExtra("key_filter_associate_chat_room", false);
        if (getIntent().getBooleanExtra("new_life_stryle", false)) {
            fy3.a aVar = new fy3.a(this, null, true, booleanExtra, com.tencent.mm.sdk.platformtools.x8.O1(getIntent().getStringExtra("recent_select_list"), ","));
            SnsMethodCalculate.markEndTimeMs("createInitAdapter", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            return aVar;
        }
        fy3.c cVar = new fy3.c(this, null, true, false, booleanExtra);
        hm hmVar = new hm(this);
        SnsMethodCalculate.markStartTimeMs("setItemMoreIvClickListener", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
        cVar.f234095r = hmVar;
        SnsMethodCalculate.markEndTimeMs("setItemMoreIvClickListener", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
        SnsMethodCalculate.markEndTimeMs("createInitAdapter", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        return cVar;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.n4 R6() {
        SnsMethodCalculate.markStartTimeMs("createSearchAdapter", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        fy3.d dVar = new fy3.d(this, null, true);
        im imVar = new im(this);
        SnsMethodCalculate.markStartTimeMs("setItemMoreIvClickListener", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomSearchAdapter");
        dVar.f234098n = imVar;
        SnsMethodCalculate.markEndTimeMs("setItemMoreIvClickListener", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomSearchAdapter");
        ((c90.o0) dVar.f193755m).f20972t = true;
        if (getIntent().getBooleanExtra("new_life_stryle", false)) {
            SnsMethodCalculate.markStartTimeMs("setShowMoreBtn", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomSearchAdapter");
            dVar.f234099o = false;
            SnsMethodCalculate.markEndTimeMs("setShowMoreBtn", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomSearchAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("createSearchAdapter", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        return dVar;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        SnsMethodCalculate.markStartTimeMs("getSearchRange", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        int[] iArr = {131075};
        SnsMethodCalculate.markEndTimeMs("getSearchRange", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        return iArr;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String V6() {
        SnsMethodCalculate.markStartTimeMs("getSubTitleString", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        String stringExtra = getIntent().getStringExtra("sub_title");
        SnsMethodCalculate.markEndTimeMs("getSubTitleString", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        return stringExtra;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public float W6() {
        SnsMethodCalculate.markStartTimeMs("getSubTitleTextSize", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        float intExtra = getIntent().getIntExtra("sub_title_text_size", -1);
        SnsMethodCalculate.markEndTimeMs("getSubTitleTextSize", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        return intExtra;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        SnsMethodCalculate.markStartTimeMs("getTitleString", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        String stringExtra = getIntent().getStringExtra("titile");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            SnsMethodCalculate.markEndTimeMs("getTitleString", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            return stringExtra;
        }
        String string = getContext().getString(R.string.jbi);
        SnsMethodCalculate.markEndTimeMs("getTitleString", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        return string;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("handleItemClick", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
        if (headerViewsCount < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSelectChatRoomUI", "offsetPosition is Smaller than 0, offsetPosition=%d | position=%s", Integer.valueOf(headerViewsCount), Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("handleItemClick", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            return;
        }
        com.tencent.mm.ui.contact.item.d item = S6().getItem(headerViewsCount);
        if (item == null) {
            SnsMethodCalculate.markEndTimeMs("handleItemClick", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            return;
        }
        if (!(item instanceof com.tencent.mm.ui.contact.item.a)) {
            SnsMethodCalculate.markEndTimeMs("handleItemClick", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            return;
        }
        com.tencent.mm.ui.contact.item.a aVar = (com.tencent.mm.ui.contact.item.a) item;
        com.tencent.mm.storage.d3 d3Var = aVar.A;
        if (d3Var == null) {
            SnsMethodCalculate.markEndTimeMs("handleItemClick", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            return;
        }
        if (d3Var.L0() == 1) {
            SnsMethodCalculate.markEndTimeMs("handleItemClick", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            return;
        }
        com.tencent.mm.storage.d3 d3Var2 = aVar.A;
        SnsMethodCalculate.markStartTimeMs("selectUser", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        String strH1 = d3Var2.h1();
        HashSet hashSet = this.D;
        if (hashSet.contains(strH1)) {
            hashSet.remove(strH1);
        } else {
            if (this.E > 0 && hashSet.size() >= this.E) {
                setMMSubTitle(getContext().getString(R.string.jyu, Integer.valueOf(this.E)));
                setMMSubTitleColor(getContext().getColor(R.color.a2y));
                if (W6() > 0.0f) {
                    setMMSubTitleSize(W6());
                }
                com.tencent.mm.sdk.platformtools.e4 e4Var = this.F;
                e4Var.d();
                e4Var.c(1500L, 1500L);
                com.tencent.mm.sdk.platformtools.x8.L1(this, true);
                SnsMethodCalculate.markEndTimeMs("selectUser", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
                this.f193524g.notifyDataSetChanged();
                SnsMethodCalculate.markEndTimeMs("handleItemClick", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            }
            hashSet.add(strH1);
        }
        P6();
        this.f193526i.d(strH1);
        int size = hashSet.size();
        SnsMethodCalculate.markStartTimeMs("updateUIOnSelectChange", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        l7(size);
        SnsMethodCalculate.markEndTimeMs("updateUIOnSelectChange", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        SnsMethodCalculate.markEndTimeMs("selectUser", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        this.f193524g.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("handleItemClick", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        super.a7();
        String stringExtra = getIntent().getStringExtra("already_select_contact");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            List listO1 = com.tencent.mm.sdk.platformtools.x8.O1(stringExtra, ",");
            if (!com.tencent.mm.sdk.platformtools.x8.L0(listO1)) {
                this.D.addAll(listO1);
            }
        }
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        SnsMethodCalculate.markStartTimeMs("isSearchBarInTop", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        SnsMethodCalculate.markEndTimeMs("isSearchBarInTop", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        SnsMethodCalculate.markStartTimeMs("isShowAlphabetScrollBar", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        SnsMethodCalculate.markEndTimeMs("isShowAlphabetScrollBar", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void i7(ListView listView, int i16) {
        SnsMethodCalculate.markStartTimeMs("setHeaderView", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        SnsMethodCalculate.markEndTimeMs("setHeaderView", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
    }

    public final ArrayList o7(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getSelectList", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = this.D.iterator();
        while (it.hasNext()) {
            hashSet.add((String) it.next());
        }
        arrayList.addAll(hashSet);
        SnsMethodCalculate.markEndTimeMs("getSelectList", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        return arrayList;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("initMenu", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        String stringExtra = getIntent().getStringExtra("key_confirm_menu_name");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            stringExtra = getString(R.string.f46430vn);
        }
        addTextOptionMenu(1, stringExtra, new gm(this), null, com.tencent.mm.ui.xa.GREEN);
        enableOptionMenu(1, true);
        SnsMethodCalculate.markEndTimeMs("initMenu", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        HashSet hashSet = this.D;
        this.f193526i.e(new ArrayList(hashSet));
        this.E = getIntent().getIntExtra("max_limit_num", -1);
        int size = hashSet.size();
        SnsMethodCalculate.markStartTimeMs("updateUIOnSelectChange", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        l7(size);
        SnsMethodCalculate.markEndTimeMs("updateUIOnSelectChange", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        SnsMethodCalculate.markStartTimeMs("isItemCheck", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            SnsMethodCalculate.markEndTimeMs("isItemCheck", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
            return false;
        }
        boolean zContains = this.D.contains(str);
        SnsMethodCalculate.markEndTimeMs("isItemCheck", "com.tencent.mm.plugin.sns.ui.SnsSelectChatRoomUI");
        return zContains;
    }
}
