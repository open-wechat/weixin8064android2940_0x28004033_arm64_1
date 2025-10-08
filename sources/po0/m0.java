package po0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ m0[] f329159d;

    static {
        m0[] m0VarArr = {new m0("MAIN", 0, 0), new m0("ADJUST_VOLUME", 1, 1), new m0("CLIP", 2, 2)};
        f329159d = m0VarArr;
        wh5.b.a(m0VarArr);
    }

    public m0(String str, int i16, int i17) {
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) f329159d.clone();
    }
}
