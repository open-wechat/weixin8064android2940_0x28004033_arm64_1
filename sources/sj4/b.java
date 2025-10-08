package sj4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f356811e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f356812f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f356813g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f356814h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ b[] f356815i;

    /* renamed from: d, reason: collision with root package name */
    public final int f356816d;

    static {
        b bVar = new b("None", 0, 0);
        f356811e = bVar;
        b bVar2 = new b("NothingComplete", 1, 1);
        f356812f = bVar2;
        b bVar3 = new b("CompleteA8keyAsyncOnly", 2, 2);
        f356813g = bVar3;
        b bVar4 = new b("CompletePrefetch", 3, 3);
        f356814h = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f356815i = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
        this.f356816d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f356815i.clone();
    }
}
