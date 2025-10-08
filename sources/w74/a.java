package w74;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f389588d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f389589e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f389590f;

    static {
        a aVar = new a("GreenSolidWhiteText", 0);
        f389588d = aVar;
        a aVar2 = new a("WhiteSolid", 1);
        f389589e = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f389590f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f389590f.clone();
    }
}
