package com.google.protobuf;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes14.dex */
public class x5 {

    /* renamed from: a */
    public final r3 f27295a;

    /* renamed from: b */
    public final Method f27296b;

    /* renamed from: c */
    public final Method f27297c;

    /* renamed from: d */
    public final Method f27298d;

    /* renamed from: e */
    public final b4 f27299e;

    public x5(r3 r3Var, int i16, String str, Class cls, Class cls2) {
        this.f27295a = r3Var;
        b4[] b4VarArr = ((g4) r3Var.p().get(i16)).f26749m;
        if (b4VarArr.length == 1 && b4VarArr[0].f26529i) {
            this.f27296b = null;
            this.f27297c = null;
            this.f27299e = (b4) Collections.unmodifiableList(Arrays.asList(b4VarArr)).get(0);
        } else {
            StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 7);
            sb6.append("get");
            sb6.append(str);
            sb6.append("Case");
            this.f27296b = l6.access$1000(cls, sb6.toString(), new Class[0]);
            StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 7);
            sb7.append("get");
            sb7.append(str);
            sb7.append("Case");
            this.f27297c = l6.access$1000(cls2, sb7.toString(), new Class[0]);
            this.f27299e = null;
        }
        String strValueOf = String.valueOf(str);
        this.f27298d = l6.access$1000(cls2, strValueOf.length() != 0 ? "clear".concat(strValueOf) : new String("clear"), new Class[0]);
    }
}
