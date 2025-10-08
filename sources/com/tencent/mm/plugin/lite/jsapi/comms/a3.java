package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes6.dex */
public class a3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f134997d;

    public a3(b3 b3Var, Context context) {
        this.f134997d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((Activity) this.f134997d).finish();
    }
}
