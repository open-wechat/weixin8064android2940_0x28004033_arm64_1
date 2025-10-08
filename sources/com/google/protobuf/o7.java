package com.google.protobuf;

import java.nio.charset.Charset;

/* loaded from: classes14.dex */
public final class o7 implements r9 {

    /* renamed from: b, reason: collision with root package name */
    public static final m8 f26982b = new m7();

    /* renamed from: a, reason: collision with root package name */
    public final m8 f26983a;

    public o7() {
        m8 m8Var;
        m8[] m8VarArr = new m8[2];
        m8VarArr[0] = g5.f26750a;
        try {
            int i16 = n0.f26947a;
            m8Var = (m8) n0.class.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            m8Var = f26982b;
        }
        m8VarArr[1] = m8Var;
        n7 n7Var = new n7(m8VarArr);
        Charset charset = w6.f27264a;
        this.f26983a = n7Var;
    }
}
