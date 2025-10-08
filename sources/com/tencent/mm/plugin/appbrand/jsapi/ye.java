package com.tencent.mm.plugin.appbrand.jsapi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class ye {

    /* renamed from: e, reason: collision with root package name */
    public static final xe f79015e;

    /* renamed from: f, reason: collision with root package name */
    public static final ye f79016f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ ye[] f79017g;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.task.v0 f79018d;

    static {
        ye yeVar = new ye("APP", 0, com.tencent.mm.plugin.appbrand.task.v0.WASERVICE);
        f79016f = yeVar;
        ye[] yeVarArr = {yeVar, new ye("GAME", 1, com.tencent.mm.plugin.appbrand.task.v0.WAGAME)};
        f79017g = yeVarArr;
        wh5.b.a(yeVarArr);
        f79015e = new xe(null);
    }

    public ye(String str, int i16, com.tencent.mm.plugin.appbrand.task.v0 v0Var) {
        this.f79018d = v0Var;
    }

    public static ye valueOf(String str) {
        return (ye) Enum.valueOf(ye.class, str);
    }

    public static ye[] values() {
        return (ye[]) f79017g.clone();
    }
}
