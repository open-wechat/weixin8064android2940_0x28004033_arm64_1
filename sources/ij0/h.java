package ij0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final h f270481d;

    /* renamed from: e, reason: collision with root package name */
    public static final h f270482e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ h[] f270483f;

    static {
        h hVar = new h("NETWORK", 0);
        f270481d = hVar;
        h hVar2 = new h("FILE", 1);
        f270482e = hVar2;
        h[] hVarArr = {hVar, hVar2};
        f270483f = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f270483f.clone();
    }
}
