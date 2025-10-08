package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class fe implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f195483d;

    /* renamed from: e */
    public final /* synthetic */ ge f195484e;

    public fe(ge geVar, int i16) {
        this.f195484e = geVar;
        this.f195483d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        v1 v1Var = this.f195484e.f195535d.f199280g;
        if (v1Var != null) {
            ((LauncherUIBottomTabView) v1Var).i(this.f195483d);
        }
    }
}
