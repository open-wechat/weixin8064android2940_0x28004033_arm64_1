package com.tencent.mm.ui.report;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.b1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final f f196494e;

    /* renamed from: f, reason: collision with root package name */
    public static final Map f196495f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g[] f196496g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f196497h;

    /* renamed from: d, reason: collision with root package name */
    public final int f196498d;

    static {
        g gVar = new g("SOURCE_OTHER", 0, 0);
        f196497h = gVar;
        g[] gVarArr = {gVar, new g("SOURCE_CHATTING", 1, 1), new g("SOURCE_MID_PAGE", 2, 2), new g("SOURCE_PREVIEW", 3, 3)};
        f196496g = gVarArr;
        List listA = wh5.b.a(gVarArr);
        f196494e = new f(null);
        int iC = b1.c(ph5.d0.q(listA, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        ph5.e eVar = new ph5.e((ph5.h) listA);
        while (eVar.hasNext()) {
            Object next = eVar.next();
            linkedHashMap.put(Integer.valueOf(((g) next).f196498d), next);
        }
        f196495f = linkedHashMap;
    }

    public g(String str, int i16, int i17) {
        this.f196498d = i17;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f196496g.clone();
    }
}
