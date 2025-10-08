package com.tencent.mm.ui.contact.privacy;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.z4;
import com.tencent.mm.ui.xa;
import fy3.c;
import fy3.d;
import hw.a;
import i05.b;
import iw.i;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.s1;

/* loaded from: classes7.dex */
public class CommonSelectChatRoomUI extends MMBaseSelectContactUI {
    public static final /* synthetic */ int F = 0;
    public final HashSet D = new HashSet();
    public String E;

    public static void n7(CommonSelectChatRoomUI commonSelectChatRoomUI, d3 d3Var) {
        commonSelectChatRoomUI.getClass();
        m2.j("MicroMsg.CommonSelectChatRoomUI", "goToRoomMember, contact=%s.", d3Var);
        String strH1 = d3Var.h1();
        Intent intent = new Intent(commonSelectChatRoomUI, (Class<?>) SnsChatRoomMemberUI.class);
        ((a) ((i) n0.c(i.class))).getClass();
        List listM = s1.m(strH1);
        int size = listM != null ? ((LinkedList) listM).size() : 0;
        intent.putExtra("RoomInfo_Id", strH1);
        intent.putExtra("room_member_count", size);
        intent.putExtra("Add_address_titile", commonSelectChatRoomUI.getString(R.string.jbh));
        intent.putExtra("room_name", d3Var.h1());
        commonSelectChatRoomUI.startActivityForResult(intent, 1);
        l0.f155111l0.H(strH1);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 == 1) {
            this.D.remove(str);
            S6().notifyDataSetChanged();
            p7();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        c cVar = new c(this, null, true, false, false);
        i05.c cVar2 = new i05.c(this);
        SnsMethodCalculate.markStartTimeMs("setItemMoreIvClickListener", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
        cVar.f234095r = cVar2;
        SnsMethodCalculate.markEndTimeMs("setItemMoreIvClickListener", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
        return cVar;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        d dVar = new d(this, null, true);
        i05.d dVar2 = new i05.d(this);
        SnsMethodCalculate.markStartTimeMs("setItemMoreIvClickListener", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomSearchAdapter");
        dVar.f234098n = dVar2;
        SnsMethodCalculate.markEndTimeMs("setItemMoreIvClickListener", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomSearchAdapter");
        return dVar;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        return new int[]{131075};
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        return "";
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        com.tencent.mm.ui.contact.item.a aVar;
        d3 d3Var;
        int headerViewsCount = i16 - this.f193522e.getHeaderViewsCount();
        if (headerViewsCount < 0) {
            m2.j("MicroMsg.CommonSelectChatRoomUI", "offsetPosition is Smaller than 0, offsetPosition=%d | position=%s", Integer.valueOf(headerViewsCount), Integer.valueOf(i16));
            return;
        }
        com.tencent.mm.ui.contact.item.d item = S6().getItem(headerViewsCount);
        if (item == null || !(item instanceof com.tencent.mm.ui.contact.item.a) || (d3Var = (aVar = (com.tencent.mm.ui.contact.item.a) item).A) == null || d3Var.L0() == 1) {
            return;
        }
        String strH1 = aVar.A.h1();
        P6();
        this.f193526i.d(strH1);
        HashSet hashSet = this.D;
        if (hashSet.contains(strH1)) {
            hashSet.remove(strH1);
        } else {
            hashSet.add(strH1);
        }
        this.f193524g.notifyDataSetChanged();
        p7();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void a7() {
        super.a7();
        String stringExtra = getIntent().getStringExtra("privacy_source_type");
        this.E = stringExtra;
        m2.j("MicroMsg.CommonSelectChatRoomUI", "initData, blackType = %s.", stringExtra);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void i7(ListView listView, int i16) {
    }

    public final ArrayList o7(boolean z16) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = this.D.iterator();
        while (it.hasNext()) {
            hashSet.add((String) it.next());
        }
        arrayList.addAll(hashSet);
        return arrayList;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1 || intent == null) {
            m2.j("MicroMsg.CommonSelectChatRoomUI", "onActivityResult, resultCode = %s.", Integer.valueOf(i17));
            return;
        }
        if (i16 == 0) {
            String stringExtra = intent.getStringExtra("Select_Contact");
            Intent intent2 = new Intent();
            intent2.putExtra("Select_Contact", stringExtra);
            setResult(-1, intent2);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new i05.a(this));
        addTextOptionMenu(1, getString(R.string.f46473ww), new b(this), null, xa.GREEN);
        p7();
    }

    public final void p7() {
        HashSet hashSet = this.D;
        if (hashSet.size() > 0) {
            enableOptionMenu(1, true);
        } else {
            enableOptionMenu(1, false);
        }
        updateOptionMenuText(1, getString(R.string.f46473ww) + "(" + hashSet.size() + ")");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        String str;
        if (!dVar.d() || (str = dVar.f193927r) == null) {
            return false;
        }
        return this.D.contains(str);
    }
}
