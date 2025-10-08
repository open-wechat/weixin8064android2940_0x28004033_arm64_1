package tl2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: e, reason: collision with root package name */
    public static final q f365462e;

    /* renamed from: f, reason: collision with root package name */
    public static final q f365463f;

    /* renamed from: g, reason: collision with root package name */
    public static final q f365464g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ q[] f365465h;

    /* renamed from: d, reason: collision with root package name */
    public final int f365466d;

    static {
        q qVar = new q("Default", 0, 0);
        f365462e = qVar;
        q qVar2 = new q("Click", 1, 1);
        f365463f = qVar2;
        q qVar3 = new q("Scroll", 2, 2);
        f365464g = qVar3;
        q[] qVarArr = {qVar, qVar2, qVar3};
        f365465h = qVarArr;
        wh5.b.a(qVarArr);
    }

    public q(String str, int i16, int i17) {
        this.f365466d = i17;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f365465h.clone();
    }
}
