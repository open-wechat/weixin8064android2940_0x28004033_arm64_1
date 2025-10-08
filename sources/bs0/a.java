package bs0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f17579d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f17580e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f17581f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f17582g;

    static {
        a aVar = new a("None", 0);
        f17579d = aVar;
        a aVar2 = new a("MusicPanel", 1);
        f17580e = aVar2;
        a aVar3 = new a("MusicSearchPanel", 2);
        f17581f = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f17582g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f17582g.clone();
    }
}
