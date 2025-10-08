package gd1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class s {

    /* renamed from: e, reason: collision with root package name */
    public static final r f237578e;

    /* renamed from: f, reason: collision with root package name */
    public static final s f237579f;

    /* renamed from: g, reason: collision with root package name */
    public static final s f237580g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ s[] f237581h;

    /* renamed from: d, reason: collision with root package name */
    public final int f237582d;

    static {
        s sVar = new s("NOT_PROXY", 0, 0);
        f237579f = sVar;
        s sVar2 = new s("PROXY_DEFAULT", 1, 1);
        s sVar3 = new s("PROXY_CDN", 2, 2);
        f237580g = sVar3;
        s[] sVarArr = {sVar, sVar2, sVar3};
        f237581h = sVarArr;
        wh5.b.a(sVarArr);
        f237578e = new r(null);
    }

    public s(String str, int i16, int i17) {
        this.f237582d = i17;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f237581h.clone();
    }
}
