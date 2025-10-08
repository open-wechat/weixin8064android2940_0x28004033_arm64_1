package g10;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigNewImgMsgSendOrigin;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.bc;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.vfs.w6;
import com.tencent.wework.api.IWWAPI;
import d30.o0;
import d90.k1;
import nt0.u6;
import nt0.w1;
import p53.t0;
import qr.s0;
import rg0.j1;

/* loaded from: classes7.dex */
public final class s extends i10.i {

    /* renamed from: p, reason: collision with root package name */
    public final boolean f234967p;

    /* renamed from: q, reason: collision with root package name */
    public i8 f234968q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f234967p = qy1.d.g().c(new RepairerConfigNewImgMsgSendOrigin()) == 1;
    }

    @Override // i10.i
    public boolean I3() {
        if (Q3() != null) {
            ((c30.i) ((d30.c0) n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.e0 e0VarV2 = c2.ya().v2(Q3());
            if (e0VarV2 != null && e0VarV2.f66876a > 0) {
                return true;
            }
        } else if (w6.k(((ey4.a) O3()).m())) {
            return true;
        }
        zs4.b.g(l.f234958d);
        return false;
    }

    @Override // i10.i
    public cn.a J3() {
        return new ey4.a();
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        ((bc) ((k1) n0.c(k1.class))).getClass();
        IWWAPI.WWAppType wWAppTypeD = dc.d(action.f428831b);
        i8 i8VarQ3 = Q3();
        if (i8VarQ3 != null) {
            ((c30.i) ((d30.c0) n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.e0 e0VarV2 = c2.ya().v2(Q3());
            String str = e0VarV2.f66880e;
            kotlin.jvm.internal.o.f(str, "getBigImgPath(...)");
            if (!wk5.i0.w(str, "SERVERID://", false)) {
                d30.d0 d0Var = (d30.d0) n0.c(d30.d0.class);
                i8 i8VarQ32 = Q3();
                ((c30.i) d0Var).getClass();
                String strC = com.tencent.mm.modelimage.f0.c(i8VarQ32, e0VarV2);
                ((if3.k) ((q70.l) n0.c(q70.l.class))).Ma(strC, i8VarQ3.getMsgId(), 1);
                ((bc) ((k1) n0.c(k1.class))).aa(getActivity(), i8VarQ3, wWAppTypeD);
                return true;
            }
        } else if (w6.k(((ey4.a) O3()).m())) {
            k1 k1Var = (k1) n0.c(k1.class);
            AppCompatActivity context = getActivity();
            String strM = ((ey4.a) O3()).m();
            if (strM == null) {
                strM = "";
            }
            ((bc) k1Var).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            dc.n(context, strM, wWAppTypeD);
            return true;
        }
        r1 r1Var = new r1(getActivity());
        r1Var.g(getActivity().getString(R.string.naf));
        r1Var.a(true);
        r1Var.l(null);
        r1Var.o();
        return false;
    }

    @Override // i10.i
    public void V3(String toUser) {
        LifecycleScope lifecycleScope;
        LifecycleScope lifecycleScope2;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        i8 i8Var = this.f234968q;
        if (i8Var == null) {
            String strM = ((ey4.a) O3()).m();
            if (strM == null) {
                strM = "";
            }
            boolean z16 = this.f234967p;
            u6 u6Var = new u6();
            ey4.a aVar = (ey4.a) O3();
            u6Var.f314489d = aVar.getString(aVar.f25376d + 4);
            o0 o0Var = new o0();
            o0Var.f207679a = 4;
            o0Var.f207692n = 2;
            o0Var.f207693o = u6Var;
            un4.k kVarO = ((ey4.a) O3()).o();
            o0Var.f207688j = kVarO != null ? kVarO.m() : null;
            un4.k kVarO2 = ((ey4.a) O3()).o();
            o0Var.f207689k = kVarO2 != null ? kVarO2.o() : null;
            un4.k kVarO3 = ((ey4.a) O3()).o();
            o0Var.f207690l = kVarO3 != null ? kVarO3.k() : null;
            String strS = w1.s();
            k30.g gVar = new k30.g(strM, z16 ? 1 : 0, strS == null ? "" : strS, toUser, o0Var);
            gVar.f285961i = "forward_single_img";
            rg0.b bVar = j1.b().f345549g;
            if (bVar == null || (lifecycleScope = bVar.f345451e) == null) {
                return;
            }
            us4.i.d(lifecycleScope, null, new r(gVar, null), 1, null);
            return;
        }
        ((c30.i) ((d30.c0) n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarV2 = c2.ya().v2(i8Var);
        u6 u6Var2 = new u6();
        u6Var2.f314487b = i8Var.getMsgId();
        u6Var2.f314488c = i8Var.V0();
        u6Var2.f314486a = e0VarV2.f66876a;
        i8Var.getCreateTime();
        int i16 = e0VarV2.j() ? 1 : 0;
        o0 o0Var2 = new o0();
        o0Var2.f207679a = 4;
        o0Var2.f207692n = 2;
        o0Var2.f207693o = u6Var2;
        un4.k kVarO4 = ((ey4.a) O3()).o();
        o0Var2.f207688j = kVarO4 != null ? kVarO4.m() : null;
        un4.k kVarO5 = ((ey4.a) O3()).o();
        o0Var2.f207689k = kVarO5 != null ? kVarO5.o() : null;
        un4.k kVarO6 = ((ey4.a) O3()).o();
        o0Var2.f207690l = kVarO6 != null ? kVarO6.k() : null;
        String strS2 = w1.s();
        k30.g gVar2 = new k30.g("", i16, strS2 == null ? "" : strS2, toUser, o0Var2);
        gVar2.f285961i = "forward_single_img";
        rg0.b bVar2 = j1.b().f345549g;
        if (bVar2 == null || (lifecycleScope2 = bVar2.f345451e) == null) {
            return;
        }
        us4.i.d(lifecycleScope2, null, new o(gVar2, null), 1, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        i8 i8VarQ3 = Q3();
        if (i8VarQ3 != null) {
            bv4.m mVarC = n0.c(t0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String strP7 = t0.P7((t0) mVarC, i8VarQ3, i8VarQ3.I0(), false, 4, null);
            ((ey4.a) O3()).s(strP7.concat("hd"));
            if (!w6.k(((ey4.a) O3()).m())) {
                ((ey4.a) O3()).s(strP7);
            }
            ey4.a aVar = (ey4.a) O3();
            aVar.set(aVar.f25376d + 0, Long.valueOf(i8VarQ3.getMsgId()));
            ey4.a aVar2 = (ey4.a) O3();
            String strV0 = i8VarQ3.V0();
            if (strV0 == null) {
                strV0 = "";
            }
            aVar2.set(aVar2.f25376d + 1, strV0);
            on4.a aVarPa = ((t30.b) ((s0) n0.c(s0.class))).Pa(i8VarQ3);
            ((ey4.a) O3()).u(aVarPa.u());
            ((ey4.a) O3()).r(aVarPa.r());
        }
        this.f234968q = Q3();
    }
}
