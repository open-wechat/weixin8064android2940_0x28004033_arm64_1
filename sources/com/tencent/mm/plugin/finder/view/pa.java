package com.tencent.mm.plugin.finder.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class pa {

    /* renamed from: d, reason: collision with root package name */
    public static final pa f124793d;

    /* renamed from: e, reason: collision with root package name */
    public static final pa f124794e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ pa[] f124795f;

    static {
        pa paVar = new pa("Normal", 0);
        f124793d = paVar;
        pa paVar2 = new pa("DSL", 1);
        f124794e = paVar2;
        pa[] paVarArr = {paVar, paVar2};
        f124795f = paVarArr;
        wh5.b.a(paVarArr);
    }

    public pa(String str, int i16) {
    }

    public static pa valueOf(String str) {
        return (pa) Enum.valueOf(pa.class, str);
    }

    public static pa[] values() {
        return (pa[]) f124795f.clone();
    }
}
