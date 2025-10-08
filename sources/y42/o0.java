package y42;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ o0[] f429658d;

    static {
        o0[] o0VarArr = {new o0("START_TO_SHOW", 0), new o0("CAN_SHOW", 1)};
        f429658d = o0VarArr;
        wh5.b.a(o0VarArr);
    }

    public o0(String str, int i16) {
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f429658d.clone();
    }
}
