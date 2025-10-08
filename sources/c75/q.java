package c75;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: d, reason: collision with root package name */
    public static final q f20423d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ q[] f20424e;

    static {
        q qVar = new q("NORMAL", 0);
        f20423d = qVar;
        q[] qVarArr = {qVar, new q("Gradient", 1)};
        f20424e = qVarArr;
        wh5.b.a(qVarArr);
    }

    public q(String str, int i16) {
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f20424e.clone();
    }
}
