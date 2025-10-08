package com.tencent.mm.ui;

import android.content.res.Resources;

/* loaded from: classes9.dex */
public class de implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f195400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ee f195401e;

    public de(ee eeVar, int i16) {
        this.f195401e = eeVar;
        this.f195400d = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        yd ydVar = this.f195401e.f195437d;
        v1 v1Var = ydVar.f199280g;
        if (v1Var != null) {
            ((LauncherUIBottomTabView) v1Var).k(this.f195400d);
            ((HomeUI) ydVar.f199278e).v(false);
        }
    }
}
