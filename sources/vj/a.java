package vj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f382938d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f382939e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f382940f;

    static {
        a aVar = new a("Unknown", 0);
        f382938d = aVar;
        a aVar2 = new a("Main", 1);
        f382939e = aVar2;
        a[] aVarArr = {aVar, aVar2, new a("PlayList", 2)};
        f382940f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f382940f.clone();
    }
}
