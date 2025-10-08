package qm;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f338048e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f338049f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f338050g;

    /* renamed from: d, reason: collision with root package name */
    public final int f338051d;

    static {
        b bVar = new b("Default", 0, 0);
        b bVar2 = new b("Profile", 1, 1);
        f338048e = bVar2;
        b bVar3 = new b("Conv", 2, 2);
        f338049f = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f338050g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
        this.f338051d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f338050g.clone();
    }
}
