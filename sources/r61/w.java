package r61;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class w {

    /* renamed from: d, reason: collision with root package name */
    public static final w f342801d;

    /* renamed from: e, reason: collision with root package name */
    public static final w f342802e;

    /* renamed from: f, reason: collision with root package name */
    public static final w f342803f;

    /* renamed from: g, reason: collision with root package name */
    public static final w f342804g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ w[] f342805h;

    static {
        w wVar = new w("TIMER_PERIOD", 0);
        f342801d = wVar;
        w wVar2 = new w("REACH_SLICE_LIMIT", 1);
        f342802e = wVar2;
        w wVar3 = new w("RUNTIME_KILLED", 2);
        f342803f = wVar3;
        w wVar4 = new w("IMMEDIATE", 3);
        f342804g = wVar4;
        w[] wVarArr = {wVar, wVar2, wVar3, wVar4};
        f342805h = wVarArr;
        wh5.b.a(wVarArr);
    }

    public w(String str, int i16) {
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f342805h.clone();
    }
}
