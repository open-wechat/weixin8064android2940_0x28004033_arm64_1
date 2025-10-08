package com.tencent.mm.modelbase;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes10.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final k2 f66571d = new k2();

    public k2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        n2 n2Var = n2.f66615a;
        return new Handler(((HandlerThread) ((oh5.n) n2.f66618d).getValue()).getLooper());
    }
}
