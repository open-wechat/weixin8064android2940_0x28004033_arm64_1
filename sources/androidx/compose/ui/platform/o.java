package androidx.compose.ui.platform;

import android.view.View;

/* loaded from: classes12.dex */
public final class o extends g4.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2.w f6357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f6358f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f6359g;

    public o(q2.w wVar, AndroidComposeView androidComposeView, AndroidComposeView androidComposeView2) {
        this.f6357e = wVar;
        this.f6358f = androidComposeView;
        this.f6359g = androidComposeView2;
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View host, h4.l info) {
        kotlin.jvm.internal.o.g(host, "host");
        kotlin.jvm.internal.o.g(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        u2.m mVarD = u2.y.d(this.f6357e);
        kotlin.jvm.internal.o.d(mVarD);
        mVarD.c();
        int i16 = ((u2.p) ((u2.n) mVarD.f332454e)).f369088d;
        q2.w wVarN = mVarD.f332453d.f332354h.n();
        while (true) {
            if (wVarN == null) {
                wVarN = null;
                break;
            } else {
                if (Boolean.valueOf(u2.y.d(wVarN) != null).booleanValue()) {
                    break;
                } else {
                    wVarN = wVarN.n();
                }
            }
        }
        u2.m mVarD2 = wVarN != null ? u2.y.d(wVarN) : null;
        u2.x xVar = mVarD2 != null ? new u2.x(mVarD2, false) : null;
        kotlin.jvm.internal.o.d(xVar);
        int i17 = this.f6358f.getSemanticsOwner().a().f369102f;
        int i18 = xVar.f369102f;
        if (i18 == i17) {
            i18 = -1;
        }
        info.f258880b = i18;
        info.f258879a.setParent(this.f6359g, i18);
    }
}
