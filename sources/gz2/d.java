package gz2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f257152e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f257153f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f257154g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f257155h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ d[] f257156i;

    /* renamed from: d, reason: collision with root package name */
    public final int f257157d;

    static {
        d dVar = new d("LOGIN_RESULT_SUCCESS", 0, 1);
        f257152e = dVar;
        d dVar2 = new d("LOGIN_RESULT_TURN_TO_REG", 1, 2);
        f257153f = dVar2;
        d dVar3 = new d("LOGIN_RESULT_CANCEL", 2, 3);
        f257154g = dVar3;
        d dVar4 = new d("LOGIN_RESULT_FAIL", 3, 4);
        f257155h = dVar4;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4};
        f257156i = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16, int i17) {
        this.f257157d = i17;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f257156i.clone();
    }
}
