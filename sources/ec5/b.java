package ec5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f220468d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f220469e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f220470f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f220471g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f220472h;

    static {
        b bVar = new b("FIND_NEARBY_INDEPENDENT_LIVE_ROOM", 0);
        f220468d = bVar;
        b bVar2 = new b("FIND_NEARBY_INDEPENDENT_LIVE_SQUARE", 1);
        f220469e = bVar2;
        b bVar3 = new b("FIND_NEARBY_LIVE_ROOM", 2);
        f220470f = bVar3;
        b bVar4 = new b("FIND_NEARBY_LIVE_SQUARE", 3);
        f220471g = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f220472h = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f220472h.clone();
    }
}
