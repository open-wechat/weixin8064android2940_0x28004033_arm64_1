package com.tencent.mm.booter;

/* loaded from: classes.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r2 f60650d = new r2();

    public r2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(System.currentTimeMillis() % ((long) 2) == 1);
    }
}
