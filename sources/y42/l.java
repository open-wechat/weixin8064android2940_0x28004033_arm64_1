package y42;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f429604d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ l[] f429605e;

    static {
        l lVar = new l("ACTION_INFO", 0, 1L);
        f429604d = lVar;
        l[] lVarArr = {lVar};
        f429605e = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, long j16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f429605e.clone();
    }
}
