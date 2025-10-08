package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGameWelfareTaskProgressView;
import com.tencent.mm.ui.MMActivity;
import wq4.ty2;
import wq4.yp2;
import wq4.zp2;

/* loaded from: classes13.dex */
public final class ni extends i implements com.tencent.mm.modelbase.u0 {

    /* renamed from: p, reason: collision with root package name */
    public final p62.k3 f107569p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f107570q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni(ViewGroup root, FinderLiveGameWelfareTaskProgressView finderLiveGameWelfareTaskProgressView, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        p62.o3 o3Var = new p62.o3(root, context, S0(), statusMonitor, this);
        this.f107569p = o3Var;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        p62.q3 q3Var = new p62.q3(root, finderLiveGameWelfareTaskProgressView, (MMActivity) context2, o3Var, S0());
        o3Var.f325012g = q3Var;
        q3Var.f325079h = new p62.n3(o3Var);
        K0(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            super.K0(i16);
        } else {
            this.f3734d.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveGameWelfareTaskBubblePlugin", "setVisible return for isTeenMode", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f107570q = false;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskBubblePlugin", "#unMount", null);
        p62.k3 k3Var = this.f107569p;
        if (k3Var != null) {
            ((p62.o3) k3Var).onDetach();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void l1(Bundle bundle, Object obj) {
        p62.k3 k3Var = this.f107569p;
        if (k3Var != null) {
            p62.o3 o3Var = (p62.o3) k3Var;
            if (kotlin.jvm.internal.o.b(bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null, "PORTRAIT_ACTION_FinderLiveGameWelfareTaskBubblePresenter")) {
                Bundle bundle2 = obj instanceof Bundle ? (Bundle) obj : null;
                if (bundle2 == null || !bundle2.getBoolean("PORTRAIT_ACTION_BUNDLE_OPEN_MINI_APP", false)) {
                    return;
                }
                try {
                    byte[] byteArray = bundle2.getByteArray("PORTRAIT_ACTION_BUNDLE_GAME_WELFARE_INFO");
                    if (byteArray != null) {
                        com.tencent.mm.protobuf.f from = new ty2().parseFrom(byteArray);
                        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GameWelfareWxaJumpInfo");
                        ty2 ty2Var = (ty2) from;
                        String string = ty2Var.getString(0);
                        if (string == null || string.length() == 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskBubblePresenter", "#onPortraitAction-openMiniApp appid is null, return", null);
                            return;
                        }
                        p62.nb nbVar = p62.nb.f324994a;
                        Context context = o3Var.f325010e;
                        String string2 = ty2Var.getString(0);
                        String str = string2 == null ? "" : string2;
                        String string3 = ty2Var.getString(1);
                        nbVar.b(context, str, string3 == null ? "" : string3, ty2Var.getInteger(2), ty2Var.getByteString(3), null);
                        o3Var.f325015m = true;
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLiveGameWelfareTaskBubblePresenter", "onPortraitAction-openMiniApp" + e16.getLocalizedMessage(), null);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void onResume() {
        p62.k3 k3Var = this.f107569p;
        if (k3Var != null) {
            p62.o3 o3Var = (p62.o3) k3Var;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskBubblePresenter", "#requestToPreloadMiniAppOnResume", null);
            if (o3Var.f325015m) {
                o3Var.f325015m = false;
            } else {
                o3Var.c();
            }
        }
        if (k3Var != null) {
            p62.o3 o3Var2 = (p62.o3) k3Var;
            o3Var2.f(o3Var2.f325013h, true);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskBubblePlugin", "#mount", null);
        this.f107570q = true;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGameWelfareTaskBubblePlugin", "#startPollingBannerData", null);
        qb2.nc.f334695h.e(5, new yp2(), new mi(this, zp2.class), false);
    }
}
