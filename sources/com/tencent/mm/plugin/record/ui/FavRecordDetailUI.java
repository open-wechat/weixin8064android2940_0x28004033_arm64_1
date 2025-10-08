package com.tencent.mm.plugin.record.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.ba;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import oh3.g3;
import vz1.g4;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class FavRecordDetailUI extends RecordMsgBaseUI {
    public static final /* synthetic */ int D = 0;
    public k2 B;

    /* renamed from: y, reason: collision with root package name */
    public vz1.d2 f146042y;

    /* renamed from: w, reason: collision with root package name */
    public long f146040w = -1;

    /* renamed from: x, reason: collision with root package name */
    public boolean f146041x = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f146043z = true;
    public boolean A = false;
    public final ht4.o0 C = new h(this);

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public g0 P6() {
        return new f(this, new c(this));
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public String Q6() {
        LinkedList linkedList = this.f146042y.field_favProto.f410838f;
        if (linkedList.size() > 0) {
            return ((zk0) linkedList.getLast()).D1;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public String R6() {
        LinkedList linkedList = this.f146042y.field_favProto.f410838f;
        if (linkedList.size() > 0) {
            return ((zk0) linkedList.getFirst()).D1;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public String S6() {
        vz1.d2 d2Var = this.f146042y;
        if (14 == d2Var.field_type && !x8.K0(d2Var.field_favProto.f410846q)) {
            return this.f146042y.field_favProto.f410846q;
        }
        bm0 bm0Var = this.f146042y.field_favProto.f410836d;
        if (bm0Var == null || x8.K0(bm0Var.f395711o)) {
            return oh3.g2.v(this.f146042y.field_fromUser);
        }
        String strC = nt0.x1.c(bm0Var.f395711o);
        if (nt0.w1.s().equals(bm0Var.f395705f)) {
            String strV = oh3.g2.v(bm0Var.f395707h);
            if (!(strV != null ? strV : "").equals(bm0Var.f395707h)) {
                strC = strC + " - " + strV;
            }
        } else {
            String strV2 = oh3.g2.v(bm0Var.f395705f);
            if (!(strV2 != null ? strV2 : "").equals(bm0Var.f395705f)) {
                return strC + " - " + strV2;
            }
        }
        return strC;
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public void T6() {
        this.f146040w = getIntent().getLongExtra("key_detail_info_id", -1L);
        this.f146041x = getIntent().getBooleanExtra("show_share", true);
        vz1.d2 d2VarA = oh3.z0.a(this.f146040w);
        this.f146042y = d2VarA;
        if (d2VarA == null) {
            finish();
            return;
        }
        N6(d2VarA);
        b bVar = new b();
        vz1.d2 d2Var = this.f146042y;
        bVar.f146127c = d2Var;
        bVar.f146120a = d2Var.field_favProto.f410838f;
        bVar.f146121b = new g3();
        List list = bVar.f146120a;
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.f146043z = true;
                    break;
                } else if (((zk0) it.next()).O1 != 0) {
                    this.f146043z = false;
                    break;
                }
            }
        } else {
            this.f146043z = false;
        }
        super.T6();
        this.f146048o.h(bVar);
        this.B = new k2(this, this.f146048o, bVar);
        List list2 = bVar.f146120a;
        if (list2 != null) {
            ot4.d.b(new o(this, list2), "calc_fav_record_info");
        }
        this.f146048o.f146181s = this.B;
        ((ht4.q0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta()).add(this.C);
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().C1(((f) this.f146048o).f146163x);
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public void U6(int i16, int i17, Intent intent) {
        if (4097 == i16 && -1 == i17) {
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 32;
            baVar.f212394e = this.f146040w;
            favoriteOperationEvent.e();
            if (favoriteOperationEvent.f51592h.f212480i) {
                tw4.e1.S(getContext(), getString(R.string.f45678e));
                return;
            }
            String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
            String stringExtra2 = intent != null ? intent.getStringExtra("custom_send_text") : null;
            r3 r3VarP = tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null);
            FavoriteOperationEvent favoriteOperationEvent2 = new FavoriteOperationEvent();
            ba baVar2 = favoriteOperationEvent2.f51591g;
            baVar2.f212390a = 13;
            baVar2.f212397h = getContext();
            baVar2.f212400k = stringExtra;
            baVar2.f212401l = stringExtra2;
            baVar2.f212394e = this.f146040w;
            baVar2.f212399j = new n(this, r3VarP);
            favoriteOperationEvent2.e();
        }
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public void W6() {
        if (this.f146041x) {
            addIconOptionMenu(0, R.string.jzq, R.raw.icons_outlined_more, new m(this));
        }
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((ht4.q0) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta()).remove(this.C);
        if (this.f146048o != null) {
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().y0(((f) this.f146048o).f146163x);
        }
        this.A = true;
        k2 k2Var = this.B;
        if (k2Var != null) {
            k2Var.c();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        k2 k2Var = this.B;
        if (k2Var != null) {
            k2Var.f146216d = false;
        }
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        vz1.d2 d2VarA;
        tl0 tl0Var;
        boolean z16;
        super.onResume();
        b bVar = (b) ((f) this.f146048o).f146179q;
        vz1.d2 d2Var = bVar.f146127c;
        if (d2Var == null || (d2VarA = oh3.z0.a(d2Var.field_localId)) == null || (tl0Var = d2VarA.field_favProto) == null) {
            return;
        }
        LinkedList linkedList = tl0Var.f410838f;
        Iterator it = bVar.f146120a.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            } else if (!linkedList.contains((zk0) it.next())) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            b bVar2 = new b();
            bVar2.f146127c = d2VarA;
            bVar2.f146120a = d2VarA.field_favProto.f410838f;
            this.f146048o.h(bVar2);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }
}
