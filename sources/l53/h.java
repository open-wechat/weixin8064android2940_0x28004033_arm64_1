package l53;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final h f296035d;

    /* renamed from: e, reason: collision with root package name */
    public static final h f296036e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f296037f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h[] f296038g;

    static {
        h hVar = new h("MediaRemuxError", 0);
        f296035d = hVar;
        h hVar2 = new h("MediaRemuxSuccess", 1);
        f296036e = hVar2;
        h hVar3 = new h("MediaRemuxIgnore", 2);
        f296037f = hVar3;
        h[] hVarArr = {hVar, hVar2, hVar3};
        f296038g = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f296038g.clone();
    }
}
