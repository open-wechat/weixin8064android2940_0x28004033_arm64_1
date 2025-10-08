package com.tencent.mm.plugin.appbrand.widget.halfscreen;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f85949d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f85950e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ n[] f85951f;

    static {
        n nVar = new n("NORMAL", 0);
        f85949d = nVar;
        n nVar2 = new n("EMBED", 1);
        f85950e = nVar2;
        n[] nVarArr = {nVar, nVar2};
        f85951f = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f85951f.clone();
    }
}
