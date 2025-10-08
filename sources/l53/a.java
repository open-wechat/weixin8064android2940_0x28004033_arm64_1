package l53;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f296026d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f296027e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f296028f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f296029g;

    static {
        a aVar = new a("VIDEO", 0);
        f296026d = aVar;
        a aVar2 = new a("AUDIO", 1);
        a aVar3 = new a("IMAGE", 2);
        f296027e = aVar3;
        a aVar4 = new a("THUMB", 3);
        f296028f = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
        f296029g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f296029g.clone();
    }
}
