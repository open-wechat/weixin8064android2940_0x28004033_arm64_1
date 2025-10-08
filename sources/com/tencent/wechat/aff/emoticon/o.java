package com.tencent.wechat.aff.emoticon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f202723d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f202724e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o[] f202725f;

    static {
        o oVar = new o("SUCCESS", 0);
        f202723d = oVar;
        o oVar2 = new o("FAILURE", 1);
        f202724e = oVar2;
        o[] oVarArr = {oVar, oVar2};
        f202725f = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f202725f.clone();
    }
}
