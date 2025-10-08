package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.app.Activity;
import android.view.WindowInsets;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ck;

/* loaded from: classes8.dex */
public final class d implements s35.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f85906d;

    public d(f fVar) {
        this.f85906d = fVar;
    }

    @Override // s35.k
    public void h6(int i16) {
        WindowInsets windowInsetsB;
        f fVar = this.f85906d;
        Activity activityU = fVar.f85910rt.U();
        if (activityU == null) {
            return;
        }
        m2.s("MicroMsg.AppBrandHalfWindowLayoutManager", "[onStatusBarHeightChange] newHeight=" + i16 + "  rt.isResumed()=" + fVar.f85910rt.U, null);
        if (!fVar.f85910rt.U || (windowInsetsB = ck.b(activityU)) == null) {
            return;
        }
        fVar.onApplyWindowInsets(windowInsetsB);
    }
}
