package ra0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class q {

    /* renamed from: d, reason: collision with root package name */
    public static final q f343709d;

    /* renamed from: e, reason: collision with root package name */
    public static final q f343710e;

    /* renamed from: f, reason: collision with root package name */
    public static final q f343711f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ q[] f343712g;

    static {
        q qVar = new q("Idle", 0);
        f343709d = qVar;
        q qVar2 = new q("Recording", 1);
        f343710e = qVar2;
        q qVar3 = new q("Finished", 2);
        f343711f = qVar3;
        q[] qVarArr = {qVar, qVar2, qVar3};
        f343712g = qVarArr;
        wh5.b.a(qVarArr);
    }

    public q(String str, int i16) {
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f343712g.clone();
    }
}
