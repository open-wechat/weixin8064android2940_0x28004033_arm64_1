package com.tencent.mm.sdk.platformtools;

import android.view.View;

/* loaded from: classes.dex */
public class r8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f182477d;

    public r8(s8 s8Var, View view) {
        this.f182477d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f182477d.setPressed(false);
    }
}
