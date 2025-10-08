package wm0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f393495d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f393496e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f393497f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f393498g;

    static {
        a aVar = new a("CAMERA_IS_DEFAULT", 0, -1);
        f393495d = aVar;
        a aVar2 = new a("CAMERA_IS_PREVIEWING", 1, 0);
        f393496e = aVar2;
        a aVar3 = new a("CAMERA_IS_CAPTURING", 2, 1);
        f393497f = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f393498g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f393498g.clone();
    }
}
