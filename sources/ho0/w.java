package ho0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class w {

    /* renamed from: d, reason: collision with root package name */
    public static final v f263607d;

    /* renamed from: e, reason: collision with root package name */
    public static final w f263608e;

    /* renamed from: f, reason: collision with root package name */
    public static final w f263609f;

    /* renamed from: g, reason: collision with root package name */
    public static final w f263610g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ w[] f263611h;

    static {
        w wVar = new w("CHANGING", 0);
        f263608e = wVar;
        w wVar2 = new w("IDLE", 1);
        f263609f = wVar2;
        w wVar3 = new w("FAILED", 2);
        f263610g = wVar3;
        w[] wVarArr = {wVar, wVar2, wVar3};
        f263611h = wVarArr;
        wh5.b.a(wVarArr);
        f263607d = new v(null);
    }

    public w(String str, int i16) {
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f263611h.clone();
    }
}
