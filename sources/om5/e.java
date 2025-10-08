package om5;

/* loaded from: classes11.dex */
public abstract class e extends Enum {

    /* renamed from: d */
    public static final e f321062d;

    /* renamed from: e */
    public static final /* synthetic */ e[] f321063e;

    static {
        c cVar = new c("IN_MEMORY", 0);
        f321062d = cVar;
        final String str = "TEMP_FILE";
        final int i16 = 1;
        f321063e = new e[]{cVar, new e(str, i16) { // from class: om5.d
            @Override // om5.e
            public f h() {
                return new h();
            }
        }};
    }

    public e(String str, int i16, c cVar) {
        super(str, i16);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f321063e.clone();
    }

    public abstract f h();
}
