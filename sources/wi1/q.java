package wi1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class q {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ q[] f392200d;

    static {
        q[] qVarArr = {new q("UNDEFINE", 0, 0), new q("WW_PROFILE", 1, 1), new q("WW_KEFU", 2, 2), new q("H5PAGE", 3, 3), new q("MINI_PROGRAM", 4, 4), new q("H5PAGE_NO_LOGIN", 5, 5), new q("MSG_HELPER_PAGE", 6, 6), new q("FINDER_FEED", 7, 7)};
        f392200d = qVarArr;
        wh5.b.a(qVarArr);
    }

    public q(String str, int i16, int i17) {
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f392200d.clone();
    }
}
