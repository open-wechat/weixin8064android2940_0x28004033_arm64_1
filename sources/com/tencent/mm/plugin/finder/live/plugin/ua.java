package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerView;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class ua extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f108510p;

    /* renamed from: q, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.viewmodel.w7 f108511q;

    /* renamed from: r, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.viewmodel.t5 f108512r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x063b  */
    /* JADX WARN: Type inference failed for: r14v13, types: [int] */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ua(android.view.ViewGroup r34, aj0.c r35) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ua.<init>(android.view.ViewGroup, aj0.c):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        com.tencent.mm.plugin.finder.live.viewmodel.w7 w7Var = this.f108511q;
        if (i16 != 8) {
            w7Var.getClass();
            return;
        }
        FinderLiveTaskBannerView finderLiveTaskBannerView = w7Var.f111041x;
        if (finderLiveTaskBannerView != null) {
            finderLiveTaskBannerView.f111173p = false;
            finderLiveTaskBannerView.f111175r.removeMessages(finderLiveTaskBannerView.f111170m);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 5) {
            if (iOrdinal != 189) {
                return;
            }
            com.tencent.mm.plugin.finder.live.viewmodel.w7 w7Var = this.f108511q;
            w7Var.B = 0;
            w7Var.D3();
            return;
        }
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a((MMActivity) context).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.live.viewmodel.w7 w7Var2 = (com.tencent.mm.plugin.finder.live.viewmodel.w7) c1VarA;
        w7Var2.K3();
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.r1 r1Var = yc2.r1.U;
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        yc2.p1 p1Var = yc2.p1.f434239e;
        pp2.qa.w4(qaVar, r1Var, h0Var.Ia(p1Var), null, null, null, null, false, 124, null);
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pp2.qa.w4((pp2.qa) mVarC2, yc2.r1.f434423e, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(p1Var), null, null, null, null, false, 124, null);
        AppCompatActivity activity = w7Var2.getActivity();
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        if (mMFinderUI != null) {
            ma5.g gVarJ = new rb2.p2(1, 1, 524288, 1024, 6).j();
            gVarJ.K(new com.tencent.mm.plugin.finder.live.viewmodel.x6(w7Var2));
            gVarJ.m(mMFinderUI);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // aj0.a
    public void w0(boolean z16, int i16) {
        cc2.l8 l8Var;
        com.tencent.mm.plugin.finder.live.widget.w3 w3Var;
        cc2.p8 p8Var = this.f108512r.f110961e;
        if (p8Var == null || (l8Var = p8Var.f22527g) == null || (w3Var = l8Var.f22422b) == null) {
            return;
        }
        w3Var.a(i16, z16);
    }
}
