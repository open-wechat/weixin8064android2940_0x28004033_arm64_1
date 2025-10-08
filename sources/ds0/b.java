package ds0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f215723d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f215724e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f215725f;

    static {
        b bVar = new b("SNS", 0);
        f215723d = bVar;
        b bVar2 = new b("Finder", 1);
        f215724e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f215725f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f215725f.clone();
    }
}
