package com.tencent.mm.plugin.finder.storage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c30 {

    /* renamed from: d, reason: collision with root package name */
    public static final c30 f119433d;

    /* renamed from: e, reason: collision with root package name */
    public static final c30 f119434e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c30[] f119435f;

    static {
        c30 c30Var = new c30("Data", 0);
        f119433d = c30Var;
        c30 c30Var2 = new c30("FinderMention", 1);
        f119434e = c30Var2;
        c30[] c30VarArr = {c30Var, c30Var2, new c30("WxMention", 2), new c30("Message", 3)};
        f119435f = c30VarArr;
        wh5.b.a(c30VarArr);
    }

    public c30(String str, int i16) {
    }

    public static c30 valueOf(String str) {
        return (c30) Enum.valueOf(c30.class, str);
    }

    public static c30[] values() {
        return (c30[]) f119435f.clone();
    }
}
