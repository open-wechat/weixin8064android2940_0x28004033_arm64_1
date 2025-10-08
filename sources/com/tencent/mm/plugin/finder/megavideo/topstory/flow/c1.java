package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c1 {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f113983d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ c1[] f113984e;

    static {
        c1 c1Var = new c1("ADD", 0, 1);
        f113983d = c1Var;
        c1[] c1VarArr = {c1Var, new c1("DELETE", 1, 2)};
        f113984e = c1VarArr;
        wh5.b.a(c1VarArr);
    }

    public c1(String str, int i16, int i17) {
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) f113984e.clone();
    }
}
