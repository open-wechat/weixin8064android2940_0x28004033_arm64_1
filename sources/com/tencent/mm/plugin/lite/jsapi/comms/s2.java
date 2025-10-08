package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes8.dex */
public class s2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f135166d;

    public s2(t2 t2Var, Context context) {
        this.f135166d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((Activity) this.f135166d).finish();
    }
}
