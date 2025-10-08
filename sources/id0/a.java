package id0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f269273d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f269274e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f269275f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f269276g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f269277h;

    static {
        a aVar = new a("Text", 0);
        f269273d = aVar;
        a aVar2 = new a("Image", 1);
        f269274e = aVar2;
        a aVar3 = new a("Video", 2);
        f269275f = aVar3;
        a aVar4 = new a("Unknown", 3);
        f269276g = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
        f269277h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f269277h.clone();
    }
}
