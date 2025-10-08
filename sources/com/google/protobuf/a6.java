package com.google.protobuf;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class a6 implements z5 {

    /* renamed from: a, reason: collision with root package name */
    public final Method f26476a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f26477b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f26478c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f26479d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f26480e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f26481f;

    /* renamed from: g, reason: collision with root package name */
    public final Method f26482g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f26483h;

    /* renamed from: i, reason: collision with root package name */
    public final Method f26484i;

    public a6(b4 b4Var, String str, Class cls, Class cls2) {
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 7);
        sb6.append("get");
        sb6.append(str);
        sb6.append("List");
        this.f26476a = l6.access$1000(cls, sb6.toString(), new Class[0]);
        StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 7);
        sb7.append("get");
        sb7.append(str);
        sb7.append("List");
        this.f26477b = l6.access$1000(cls2, sb7.toString(), new Class[0]);
        String strValueOf = String.valueOf(str);
        String strConcat = strValueOf.length() != 0 ? "get".concat(strValueOf) : new String("get");
        Class cls3 = Integer.TYPE;
        Method methodAccess$1000 = l6.access$1000(cls, strConcat, new Class[]{cls3});
        this.f26478c = methodAccess$1000;
        String strValueOf2 = String.valueOf(str);
        this.f26479d = l6.access$1000(cls2, strValueOf2.length() != 0 ? "get".concat(strValueOf2) : new String("get"), new Class[]{cls3});
        Class<?> returnType = methodAccess$1000.getReturnType();
        String strValueOf3 = String.valueOf(str);
        this.f26480e = l6.access$1000(cls2, strValueOf3.length() != 0 ? "set".concat(strValueOf3) : new String("set"), new Class[]{cls3, returnType});
        String strValueOf4 = String.valueOf(str);
        this.f26481f = l6.access$1000(cls2, strValueOf4.length() != 0 ? "add".concat(strValueOf4) : new String("add"), new Class[]{returnType});
        StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 8);
        sb8.append("get");
        sb8.append(str);
        sb8.append("Count");
        this.f26482g = l6.access$1000(cls, sb8.toString(), new Class[0]);
        StringBuilder sb9 = new StringBuilder(String.valueOf(str).length() + 8);
        sb9.append("get");
        sb9.append(str);
        sb9.append("Count");
        this.f26483h = l6.access$1000(cls2, sb9.toString(), new Class[0]);
        String strValueOf5 = String.valueOf(str);
        this.f26484i = l6.access$1000(cls2, strValueOf5.length() != 0 ? "clear".concat(strValueOf5) : new String("clear"), new Class[0]);
    }
}
