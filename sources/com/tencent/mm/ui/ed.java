package com.tencent.mm.ui;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ed {

    /* renamed from: d, reason: collision with root package name */
    public static final ed f195433d;

    /* renamed from: e, reason: collision with root package name */
    public static final ed f195434e;

    /* renamed from: f, reason: collision with root package name */
    public static final ed f195435f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ ed[] f195436g;

    static {
        ed edVar = new ed("QUEUE", 0);
        f195433d = edVar;
        ed edVar2 = new ed("PROCESSING", 1);
        f195434e = edVar2;
        ed edVar3 = new ed("FINISHED", 2);
        f195435f = edVar3;
        ed[] edVarArr = {edVar, edVar2, edVar3};
        f195436g = edVarArr;
        wh5.b.a(edVarArr);
    }

    public ed(String str, int i16) {
    }

    public static ed valueOf(String str) {
        return (ed) Enum.valueOf(ed.class, str);
    }

    public static ed[] values() {
        return (ed[]) f195436g.clone();
    }
}
