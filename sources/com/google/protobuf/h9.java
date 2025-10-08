package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes14.dex */
public final class h9 {

    /* renamed from: c */
    public static final h9 f26782c = new h9();

    /* renamed from: b */
    public final ConcurrentMap f26784b = new ConcurrentHashMap();

    /* renamed from: a */
    public final r9 f26783a = new o7();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.protobuf.y8] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.protobuf.y8] */
    public q9 a(Class cls) {
        x8 x8VarX;
        x8 y8Var;
        Class cls2;
        Charset charset = w6.f27264a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f26784b;
        q9 q9Var = (q9) concurrentHashMap.get(cls);
        if (q9Var != null) {
            return q9Var;
        }
        o7 o7Var = (o7) this.f26783a;
        o7Var.getClass();
        Class cls3 = s9.f27114a;
        if (!n5.class.isAssignableFrom(cls) && (cls2 = s9.f27114a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        l8 l8VarA = o7Var.f26983a.a(cls);
        if (l8VarA.a()) {
            if (n5.class.isAssignableFrom(cls)) {
                y8Var = new y8(s9.f27117d, x4.f27293a, l8VarA.b());
            } else {
                qa qaVar = s9.f27115b;
                u4 u4Var = x4.f27294b;
                if (u4Var == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                y8Var = new y8(qaVar, u4Var, l8VarA.b());
            }
            x8VarX = y8Var;
        } else {
            boolean zIsAssignableFrom = n5.class.isAssignableFrom(cls);
            g9 g9Var = g9.PROTO2;
            if (zIsAssignableFrom) {
                x8VarX = l8VarA.c() == g9Var ? x8.x(cls, l8VarA, d9.f26647b, k7.f26883b, s9.f27117d, x4.f27293a, i8.f26813b) : x8.x(cls, l8VarA, d9.f26647b, k7.f26883b, s9.f27117d, null, i8.f26813b);
            } else {
                if (l8VarA.c() == g9Var) {
                    a9 a9Var = d9.f26646a;
                    k7 k7Var = k7.f26882a;
                    qa qaVar2 = s9.f27115b;
                    u4 u4Var2 = x4.f27294b;
                    if (u4Var2 == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    x8VarX = x8.x(cls, l8VarA, a9Var, k7Var, qaVar2, u4Var2, i8.f26812a);
                } else {
                    x8VarX = x8.x(cls, l8VarA, d9.f26646a, k7.f26882a, s9.f27116c, null, i8.f26812a);
                }
            }
        }
        q9 q9Var2 = (q9) concurrentHashMap.putIfAbsent(cls, x8VarX);
        return q9Var2 != null ? q9Var2 : x8VarX;
    }
}
