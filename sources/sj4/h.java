package sj4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class h {

    /* renamed from: e, reason: collision with root package name */
    public static final h f356845e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f356846f;

    /* renamed from: g, reason: collision with root package name */
    public static final h f356847g;

    /* renamed from: h, reason: collision with root package name */
    public static final h f356848h;

    /* renamed from: i, reason: collision with root package name */
    public static final h f356849i;

    /* renamed from: m, reason: collision with root package name */
    public static final h f356850m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ h[] f356851n;

    /* renamed from: d, reason: collision with root package name */
    public final int f356852d;

    static {
        h hVar = new h("ACTION_PREFETCH_RESP_VALID", 0, 1);
        f356845e = hVar;
        h hVar2 = new h("ACTION_MATCH_MANIFEST", 1, 2);
        f356846f = hVar2;
        h hVar3 = new h("ACTION_MANIFEST_OPEN_PREFETCH", 2, 3);
        f356847g = hVar3;
        h hVar4 = new h("ACTION_HIT_PREFETCH_CACHE", 3, 4);
        f356848h = hVar4;
        h hVar5 = new h("ACTION_ONLY_GETA8KEY_ASYNC", 4, 5);
        f356849i = hVar5;
        h hVar6 = new h("ACTION_PREFETCH_PAGE_COMMIT", 5, 6);
        f356850m = hVar6;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6};
        f356851n = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16, int i17) {
        this.f356852d = i17;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f356851n.clone();
    }
}
