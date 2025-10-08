package com.tencent.mm.plugin.game.ui;

/* loaded from: classes3.dex */
public class g3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h3 f132957d;

    public g3(h3 h3Var) {
        this.f132957d = h3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f132957d.invalidateSelf();
    }
}
