package ch3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final s f23870d;

    /* renamed from: e, reason: collision with root package name */
    public static final s f23871e;

    /* renamed from: f, reason: collision with root package name */
    public static final s f23872f;

    /* renamed from: g, reason: collision with root package name */
    public static final s f23873g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ s[] f23874h;

    static {
        s sVar = new s("Stopped", 0);
        f23870d = sVar;
        s sVar2 = new s("Locating", 1);
        f23871e = sVar2;
        s sVar3 = new s("RadarSearching", 2);
        f23872f = sVar3;
        s sVar4 = new s("Waiting", 3);
        f23873g = sVar4;
        s[] sVarArr = {sVar, sVar2, sVar3, sVar4};
        f23874h = sVarArr;
        wh5.b.a(sVarArr);
    }

    public s(String str, int i16) {
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f23874h.clone();
    }
}
