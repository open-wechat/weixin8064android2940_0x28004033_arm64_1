package com.tencent.mm.plugin.appbrand.task.preload;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final u f83944d;

    /* renamed from: e, reason: collision with root package name */
    public static final v f83945e;

    /* renamed from: f, reason: collision with root package name */
    public static final v f83946f;

    /* renamed from: g, reason: collision with root package name */
    public static final v f83947g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ v[] f83948h;

    static {
        v vVar = new v("WASERVICE", 0);
        f83945e = vVar;
        v vVar2 = new v("WAGAME", 1);
        f83946f = vVar2;
        v vVar3 = new v("WASERVICE_FAKE_NATIVE", 2);
        v vVar4 = new v("NIL", 3);
        f83947g = vVar4;
        v[] vVarArr = {vVar, vVar2, vVar3, vVar4};
        f83948h = vVarArr;
        wh5.b.a(vVarArr);
        f83944d = new u(null);
    }

    public v(String str, int i16) {
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f83948h.clone();
    }
}
