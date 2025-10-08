package t15;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes11.dex */
public abstract class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f360263d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f360264e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f360265f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g[] f360266g;

    static {
        final String str = "DISMISS";
        final int i16 = 0;
        g gVar = new g(str, i16) { // from class: t15.d
            @Override // t15.g
            public String h() {
                return "manual-dump-dismiss";
            }

            @Override // t15.g
            public int i() {
                return 1;
            }
        };
        f360263d = gVar;
        final String str2 = "SHARE";
        final int i17 = 1;
        g gVar2 = new g(str2, i17) { // from class: t15.e
            @Override // t15.g
            public String h() {
                return "manual-dump-share";
            }

            @Override // t15.g
            public int i() {
                return 2;
            }
        };
        f360264e = gVar2;
        final String str3 = "MUTE";
        final int i18 = 2;
        g gVar3 = new g(str3, i18) { // from class: t15.f
            @Override // t15.g
            public String h() {
                return "manual-dump-mute";
            }

            @Override // t15.g
            public int i() {
                return 3;
            }
        };
        f360265f = gVar3;
        f360266g = new g[]{gVar, gVar2, gVar3};
    }

    public g(String str, int i16, c cVar) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f360266g.clone();
    }

    public abstract String h();

    public abstract int i();
}
