package o71;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 o71.k0, still in use, count: 1, list:
  (r0v0 o71.k0) from 0x0011: CONSTRUCTOR (r0v0 o71.k0), (0 int), (null java.lang.Object) A[MD:(c8.g, int, java.lang.Object):void (m), WRAPPED] call: c8.h.<init>(c8.g, int, java.lang.Object):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes8.dex */
public final class k0 implements c8.g {
    /* JADX INFO: Fake field, exist only in values array */
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public static final c8.h f317031d;

    static {
        f317031d = new c8.h(k0Var, 0, null);
    }

    public k0() {
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) f317032e.clone();
    }

    @Override // c8.g
    public void b(int i16, Object obj) {
    }
}
