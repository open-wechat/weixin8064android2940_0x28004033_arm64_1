package h93;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f260154d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f260155e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f260156f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f260157g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f260158h;

    static {
        a aVar = new a("MODE_SHOW_SINGLE_SCENE", 0);
        f260154d = aVar;
        a aVar2 = new a("MODE_SHOW_MULTI_SCENE", 1);
        f260155e = aVar2;
        a aVar3 = new a("MODE_SHOW_SNAPSHOT_SCENE", 2);
        f260156f = aVar3;
        a aVar4 = new a("MODE_NONE", 3);
        f260157g = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
        f260158h = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f260158h.clone();
    }
}
