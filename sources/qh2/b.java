package qh2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f337023e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f337024f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f337025g;

    /* renamed from: d, reason: collision with root package name */
    public final int f337026d;

    static {
        b bVar = new b("USER_VERSION", 0, 8);
        b bVar2 = new b("STATE_REPORT_VERSION", 1, 5);
        b bVar3 = new b("RED_PRELOAD_TICK", 2, 6);
        f337023e = bVar3;
        b bVar4 = new b("RED_PRELOAD_CONSUME_TICK", 3, 7);
        f337024f = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f337025g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
        this.f337026d = i17;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f337025g.clone();
    }
}
