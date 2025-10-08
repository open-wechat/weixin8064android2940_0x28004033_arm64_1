package ei3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class q {

    /* renamed from: d, reason: collision with root package name */
    public static final q f221660d;

    /* renamed from: e, reason: collision with root package name */
    public static final q f221661e;

    /* renamed from: f, reason: collision with root package name */
    public static final q f221662f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ q[] f221663g;

    static {
        q qVar = new q("CameraView_TOP", 0);
        f221660d = qVar;
        q qVar2 = new q("CameraView_Center", 1);
        f221661e = qVar2;
        q qVar3 = new q("CameraView_Bottom", 2);
        f221662f = qVar3;
        q[] qVarArr = {qVar, qVar2, qVar3};
        f221663g = qVarArr;
        wh5.b.a(qVarArr);
    }

    public q(String str, int i16) {
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f221663g.clone();
    }
}
