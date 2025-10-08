package com.google.protobuf;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class f6 implements e6 {

    /* renamed from: a, reason: collision with root package name */
    public final Method f26694a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f26695b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f26696c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f26697d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f26698e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f26699f;

    /* renamed from: g, reason: collision with root package name */
    public final Method f26700g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f26701h;

    public f6(b4 b4Var, String str, Class cls, Class cls2, String str2, boolean z16, boolean z17) {
        Method methodAccess$1000;
        Method methodAccess$10002;
        Method methodAccess$10003;
        String strValueOf = String.valueOf(str);
        Method methodAccess$10004 = l6.access$1000(cls, strValueOf.length() != 0 ? "get".concat(strValueOf) : new String("get"), new Class[0]);
        this.f26694a = methodAccess$10004;
        String strValueOf2 = String.valueOf(str);
        this.f26695b = l6.access$1000(cls2, strValueOf2.length() != 0 ? "get".concat(strValueOf2) : new String("get"), new Class[0]);
        Class<?> returnType = methodAccess$10004.getReturnType();
        String strValueOf3 = String.valueOf(str);
        this.f26696c = l6.access$1000(cls2, strValueOf3.length() != 0 ? "set".concat(strValueOf3) : new String("set"), new Class[]{returnType});
        Method methodAccess$10005 = null;
        if (z17) {
            String strValueOf4 = String.valueOf(str);
            methodAccess$1000 = l6.access$1000(cls, strValueOf4.length() != 0 ? "has".concat(strValueOf4) : new String("has"), new Class[0]);
        } else {
            methodAccess$1000 = null;
        }
        this.f26697d = methodAccess$1000;
        if (z17) {
            String strValueOf5 = String.valueOf(str);
            methodAccess$10002 = l6.access$1000(cls2, strValueOf5.length() != 0 ? "has".concat(strValueOf5) : new String("has"), new Class[0]);
        } else {
            methodAccess$10002 = null;
        }
        this.f26698e = methodAccess$10002;
        String strValueOf6 = String.valueOf(str);
        this.f26699f = l6.access$1000(cls2, strValueOf6.length() != 0 ? "clear".concat(strValueOf6) : new String("clear"), new Class[0]);
        if (z16) {
            StringBuilder sb6 = new StringBuilder(String.valueOf(str2).length() + 7);
            sb6.append("get");
            sb6.append(str2);
            sb6.append("Case");
            methodAccess$10003 = l6.access$1000(cls, sb6.toString(), new Class[0]);
        } else {
            methodAccess$10003 = null;
        }
        this.f26700g = methodAccess$10003;
        if (z16) {
            StringBuilder sb7 = new StringBuilder(String.valueOf(str2).length() + 7);
            sb7.append("get");
            sb7.append(str2);
            sb7.append("Case");
            methodAccess$10005 = l6.access$1000(cls2, sb7.toString(), new Class[0]);
        }
        this.f26701h = methodAccess$10005;
    }
}
