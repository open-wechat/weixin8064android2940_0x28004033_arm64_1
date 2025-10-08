package vh0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f381640d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f381641e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f381642f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f381643g;

    static {
        a aVar = new a("MMLiveStreamSwitchMode_Fixed", 0);
        f381640d = aVar;
        a aVar2 = new a("MMLiveStreamSwitchMode_Auto", 1);
        f381641e = aVar2;
        a aVar3 = new a("MMLiveStreamSwitchMode_ML", 2);
        f381642f = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f381643g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f381643g.clone();
    }
}
