package y62;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ok {

    /* renamed from: d, reason: collision with root package name */
    public static final ok f431422d;

    /* renamed from: e, reason: collision with root package name */
    public static final ok f431423e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ok[] f431424f;

    static {
        ok okVar = new ok("LOTTERY_DONE", 0);
        f431422d = okVar;
        ok okVar2 = new ok("CUSTOM_OPEN", 1);
        f431423e = okVar2;
        ok[] okVarArr = {okVar, okVar2};
        f431424f = okVarArr;
        wh5.b.a(okVarArr);
    }

    public ok(String str, int i16) {
    }

    public static ok valueOf(String str) {
        return (ok) Enum.valueOf(ok.class, str);
    }

    public static ok[] values() {
        return (ok[]) f431424f.clone();
    }
}
