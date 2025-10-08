package um3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final h f374350d;

    /* renamed from: e, reason: collision with root package name */
    public static final h f374351e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f374352f;

    /* renamed from: g, reason: collision with root package name */
    public static final h f374353g;

    /* renamed from: h, reason: collision with root package name */
    public static final h f374354h;

    /* renamed from: i, reason: collision with root package name */
    public static final h f374355i;

    /* renamed from: m, reason: collision with root package name */
    public static final h f374356m;

    /* renamed from: n, reason: collision with root package name */
    public static final h f374357n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ h[] f374358o;

    static {
        h hVar = new h("CHECK_RES", 0);
        f374350d = hVar;
        h hVar2 = new h("CHECK_RES_FAIL", 1);
        f374351e = hVar2;
        h hVar3 = new h("CONNECTING_WATCH", 2);
        f374352f = hVar3;
        h hVar4 = new h("CONNECTING_WATCH_FAIL", 3);
        f374353g = hVar4;
        h hVar5 = new h("WAITING_LOGIN", 4);
        f374354h = hVar5;
        h hVar6 = new h("LOGGING", 5);
        f374355i = hVar6;
        h hVar7 = new h("LOGIN_FAIL", 6);
        f374356m = hVar7;
        h hVar8 = new h("CANCEL_LOGIN", 7);
        f374357n = hVar8;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8};
        f374358o = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f374358o.clone();
    }
}
