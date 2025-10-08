package s14;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final h f351465d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ h[] f351466e;

    static {
        h hVar = new h("FORWARD", 0, 0);
        h hVar2 = new h("BACKGROUND", 1, 1);
        f351465d = hVar2;
        h[] hVarArr = {hVar, hVar2};
        f351466e = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16, int i17) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f351466e.clone();
    }
}
