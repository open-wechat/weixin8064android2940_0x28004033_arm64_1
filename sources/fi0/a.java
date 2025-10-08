package fi0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class a extends com.tencent.matrix.lifecycle.h {
    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        m2.j("FinderLiveScreenCastForegroundListener", "#appForegroundListener onEnter", null);
        boolean z16 = b.f229435a;
        b.f229435a = true;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        boolean z16 = b.f229435a;
        b.f229435a = false;
        m2.j("FinderLiveScreenCastForegroundListener", "#appForegroundListener onExit", null);
    }
}
