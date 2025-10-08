package com.tencent.mm.feature.performance;

import android.content.Context;
import android.graphics.BitmapFactory;

/* loaded from: classes3.dex */
public class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f63674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BitmapFactory.Options f63675e;

    public o2(p2 p2Var, int i16, BitmapFactory.Options options) {
        this.f63674d = i16;
        this.f63675e = options;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Integer numValueOf = Integer.valueOf(this.f63674d);
        BitmapFactory.Options options = this.f63675e;
        co.a.makeText(context, String.format("WARNING: large bitmap decode \n(%s B), [w:%s, h:%s]", numValueOf, Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight)), 1).show();
    }
}
