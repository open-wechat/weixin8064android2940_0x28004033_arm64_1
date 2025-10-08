package xb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class q {

    /* renamed from: d, reason: collision with root package name */
    public static final q f422303d;

    /* renamed from: e, reason: collision with root package name */
    public static final q f422304e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ q[] f422305f;

    static {
        q qVar = new q("FLV", 0, 0);
        f422303d = qVar;
        q qVar2 = new q("LEB", 1, 1);
        f422304e = qVar2;
        q[] qVarArr = {qVar, qVar2};
        f422305f = qVarArr;
        wh5.b.a(qVarArr);
    }

    public q(String str, int i16, int i17) {
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f422305f.clone();
    }
}
