package com.tencent.mm.ui.report;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class j0 {

    /* renamed from: e, reason: collision with root package name */
    public static final i0 f196520e;

    /* renamed from: f, reason: collision with root package name */
    public static final Map f196521f;

    /* renamed from: g, reason: collision with root package name */
    public static final j0 f196522g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ j0[] f196523h;

    /* renamed from: d, reason: collision with root package name */
    public final int f196524d;

    static {
        j0 j0Var = new j0("STEP_OTHER", 0, 0);
        f196522g = j0Var;
        j0[] j0VarArr = {j0Var, new j0("STEP_INIT", 1, 1), new j0("STEP_FIRST_BUBBLE", 2, 2), new j0("STEP_SECOND_BUBBLE", 3, 3)};
        f196523h = j0VarArr;
        List listA = wh5.b.a(j0VarArr);
        f196520e = new i0(null);
        int iC = b1.c(ph5.d0.q(listA, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        ph5.e eVar = new ph5.e((ph5.h) listA);
        while (eVar.hasNext()) {
            Object next = eVar.next();
            linkedHashMap.put(Integer.valueOf(((j0) next).f196524d), next);
        }
        f196521f = linkedHashMap;
    }

    public j0(String str, int i16, int i17) {
        this.f196524d = i17;
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) f196523h.clone();
    }
}
