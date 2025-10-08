package com.tencent.mm.modelbase;

import android.os.HandlerThread;

/* loaded from: classes10.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final l2 f66591d = new l2();

    public l2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = wd5.h.f391267b;
        HandlerThread handlerThreadA = wd5.f.a("NewInitThread", 5);
        handlerThreadA.setPriority(10);
        handlerThreadA.start();
        n2.f66617c = true;
        return handlerThreadA;
    }
}
