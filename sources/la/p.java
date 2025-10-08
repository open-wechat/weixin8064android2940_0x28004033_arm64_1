package la;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes14.dex */
public abstract class p {

    /* renamed from: d, reason: collision with root package name */
    public static final p f296953d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ p[] f296954e;

    /* JADX INFO: Fake field, exist only in values array */
    p EF0;

    static {
        final String str = "STRONG";
        final int i16 = 0;
        p pVar = new p(str, i16) { // from class: la.n
            @Override // la.p
            public ka.c h() {
                return ka.a.f287897d;
            }
        };
        final String str2 = "WEAK";
        final int i17 = 1;
        p pVar2 = new p(str2, i17) { // from class: la.o
            @Override // la.p
            public ka.c h() {
                return ka.b.f287898d;
            }
        };
        f296953d = pVar2;
        f296954e = new p[]{pVar, pVar2};
    }

    public p(String str, int i16, c cVar) {
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f296954e.clone();
    }

    public abstract ka.c h();
}
