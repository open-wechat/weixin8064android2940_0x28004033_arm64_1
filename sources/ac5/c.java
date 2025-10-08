package ac5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f2441d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f2442e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f2443f;

    static {
        c cVar = new c("TYPE_MEMORY_TREND", 0);
        c cVar2 = new c("TYPE_POWER_TREND", 1);
        f2441d = cVar2;
        c cVar3 = new c("TYPE_MEMORY_START_AND_END", 2);
        c cVar4 = new c("TYPE_AVG_MEMORY", 3);
        c cVar5 = new c("TYPE_AVG_POWER", 4);
        c cVar6 = new c("TYPE_TEMPERATURE", 5);
        f2442e = cVar6;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6};
        f2443f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f2443f.clone();
    }
}
