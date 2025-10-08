package com.tencent.mm.vfs;

import java.util.List;

/* loaded from: classes10.dex */
public final class i6 implements j65.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f199687a;

    /* renamed from: b, reason: collision with root package name */
    public final String f199688b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.p f199689c;

    /* renamed from: d, reason: collision with root package name */
    public final g6 f199690d;

    /* renamed from: e, reason: collision with root package name */
    public final k6[] f199691e;

    /* renamed from: f, reason: collision with root package name */
    public final List f199692f;

    public i6(int i16, String basePath, di5.p pVar, g6 context) {
        kotlin.jvm.internal.o.g(basePath, "basePath");
        kotlin.jvm.internal.o.g(context, "context");
        this.f199687a = i16;
        this.f199688b = basePath;
        this.f199689c = pVar;
        this.f199690d = context;
        k6[] k6VarArr = {l2.f199739l};
        this.f199691e = k6VarArr;
        this.f199692f = ph5.v.f(k6VarArr);
    }

    @Override // j65.a
    public Iterable a(Object obj) {
        j65.i iVar;
        Iterable iterableB;
        x1 x1Var = (x1) obj;
        if (x1Var == null) {
            return null;
        }
        boolean z16 = x1Var.f199922f;
        int i16 = this.f199687a;
        if (!z16) {
            return b(i16, null, x1Var);
        }
        String str = this.f199688b + '/' + x1Var.f199918b;
        g6 g6Var = this.f199690d;
        String str2 = (String) g6Var.f199643b.get(str);
        boolean z17 = g6Var.f199647f;
        l6 l6Var = g6Var.f199648g;
        if (str2 != null) {
            m6 m6Var = (m6) g6Var.f199642a.remove(str2);
            if (m6Var == null) {
                return b(i16, null, x1Var);
            }
            int i17 = i16 | m6Var.f199760a;
            String str3 = m6Var.f199761b;
            if (kotlin.jvm.internal.o.b(l6Var != null ? Boolean.valueOf(l6Var.c(i17, str3, x1Var)) : null, Boolean.FALSE)) {
                return null;
            }
            final h6 h6Var = l6Var != null ? new h6(l6Var, i17, m6Var) : null;
            b8 b8Var = h6Var != null ? new b8(h6Var) { // from class: com.tencent.mm.vfs.k2

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ di5.l f199712a;

                {
                    kotlin.jvm.internal.o.g(h6Var, "function");
                    this.f199712a = h6Var;
                }

                @Override // com.tencent.mm.vfs.b8
                public final /* synthetic */ boolean accept(Object obj2) {
                    return ((Boolean) this.f199712a.invoke(obj2)).booleanValue();
                }
            } : null;
            q2 q2Var = m6Var.f199762c;
            Iterable iterableO = e8.o(q2Var, "", z17, b8Var);
            if (iterableO == null) {
                return b(i17, null, x1Var);
            }
            j65.l lVar = new j65.l(iterableO, new j6(i17, str3, (di5.p) g6Var.f199646e.get(str3)));
            x1 x1VarM = q2Var.m("");
            if (x1VarM == null || (iterableB = b(1073741824 | i17, str3, x1VarM)) == null) {
                iterableB = b(i17, null, x1Var);
            }
            iVar = z17 ? new j65.i(lVar, iterableB) : new j65.i(iterableB, lVar);
        } else {
            Integer num = (Integer) g6Var.f199644c.get(str);
            int iIntValue = num != null ? num.intValue() : 0;
            if ((Integer.MIN_VALUE & iIntValue) != 0) {
                return null;
            }
            int i18 = i16 | (iIntValue & 268435455);
            Iterable iterableB2 = b(i18, null, x1Var);
            if (kotlin.jvm.internal.o.b(l6Var != null ? Boolean.valueOf(l6Var.c(i18, null, x1Var)) : null, Boolean.FALSE)) {
                return null;
            }
            Iterable iterableD = x1Var.d();
            if (iterableD == null) {
                return iterableB2;
            }
            j65.b bVar = new j65.b(iterableD, new i6(i18, str, (di5.p) g6Var.f199645d.get(str), g6Var));
            iVar = z17 ? new j65.i(bVar, iterableB2) : new j65.i(iterableB2, bVar);
        }
        return iVar;
    }

    public final Iterable b(int i16, String str, x1 x1Var) {
        di5.p pVar = this.f199689c;
        if (pVar != null) {
            i16 = ((Number) pVar.invoke(x1Var, Integer.valueOf(i16))).intValue();
        }
        this.f199691e[0] = new k6(i16, str, x1Var);
        return this.f199692f;
    }
}
