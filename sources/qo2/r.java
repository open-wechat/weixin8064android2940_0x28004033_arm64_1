package qo2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class r {

    /* renamed from: e, reason: collision with root package name */
    public static final r f338415e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f338416f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f338417g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ r[] f338418h;

    /* renamed from: d, reason: collision with root package name */
    public final int f338419d;

    static {
        r rVar = new r("Cancel", 0, 0);
        f338415e = rVar;
        r rVar2 = new r("Confirm", 1, 1);
        f338416f = rVar2;
        r rVar3 = new r("Close", 2, 2);
        f338417g = rVar3;
        r[] rVarArr = {rVar, rVar2, rVar3};
        f338418h = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16, int i17) {
        this.f338419d = i17;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f338418h.clone();
    }
}
