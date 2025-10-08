package r90;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f343445d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f343446e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f343447f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f343448g;

    static {
        a aVar = new a("PANORAMA", 0);
        f343445d = aVar;
        a aVar2 = new a("FORM_VIEW", 1);
        f343446e = aVar2;
        a aVar3 = new a("COMMON_WEB_VIEW", 2);
        f343447f = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f343448g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f343448g.clone();
    }
}
