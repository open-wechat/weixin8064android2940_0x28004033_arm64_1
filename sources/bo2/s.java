package bo2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final s f17221d;

    /* renamed from: e, reason: collision with root package name */
    public static final s f17222e;

    /* renamed from: f, reason: collision with root package name */
    public static final s f17223f;

    /* renamed from: g, reason: collision with root package name */
    public static final s f17224g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ s[] f17225h;

    static {
        s sVar = new s("Closed", 0);
        f17221d = sVar;
        s sVar2 = new s("Peeked", 1);
        f17222e = sVar2;
        s sVar3 = new s("Expanded", 2);
        f17223f = sVar3;
        s sVar4 = new s("Custom", 3);
        f17224g = sVar4;
        s[] sVarArr = {sVar, sVar2, sVar3, sVar4};
        f17225h = sVarArr;
        wh5.b.a(sVarArr);
    }

    public s(String str, int i16) {
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f17225h.clone();
    }
}
