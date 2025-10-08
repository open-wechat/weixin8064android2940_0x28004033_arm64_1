package com.tencent.mm.booter;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes11.dex */
public final class s2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f60659d;

    /* renamed from: e */
    public final /* synthetic */ Intent f60660e;

    /* renamed from: f */
    public final /* synthetic */ String f60661f;

    public s2(Context context, Intent intent, String str) {
        this.f60659d = context;
        this.f60660e = intent;
        this.f60661f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t2.f60664a.c(this.f60659d, this.f60660e, this.f60661f);
    }
}
