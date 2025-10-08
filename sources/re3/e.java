package re3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e[] f344639d;

    static {
        e[] eVarArr = {new e("TYPE_EXPIRED", 0, 1), new e("TYPE_CONTROL", 1, 2), new e("TYPE_REJECT", 2, 3), new e("TYPE_TIMEOUT", 3, 4), new e("TYPE_STATISTICS_COUNT_BLOWOUT", 4, 5), new e("TYPE_STATISTICS_UI_TIME", 5, 6), new e("TYPE_STATISTICS_UI_THREAD_TIME", 6, 7), new e("TYPE_STATISTICS_UI_TIME_RADIO", 7, 8), new e("TYPE_STATISTICS_OTHER_TIME", 8, 9), new e("TYPE_STATISTICS_OTHER_THREAD_TIME", 9, 10), new e("TYPE_STATISTICS_OTHER_TIME_RADIO", 10, 11), new e("TYPE_STATISTICS_THREAD_COUNT", 11, 12), new e("TYPE_STATISTICS_UI_OTHER_AVERAGE", 12, 13), new e("TYPE_STATISTICS_MAX_COUNT_BLOWOUT", 13, 14), new e("TYPE_STATISTICS_TASK_THREAD_TIME", 14, 15), new e("TYPE_LOOPER_PREPARE", 15, 16)};
        f344639d = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16, int i17) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f344639d.clone();
    }
}
