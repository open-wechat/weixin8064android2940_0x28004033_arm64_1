package un5;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 un5.f, still in use, count: 1, list:
  (r0v0 un5.f) from 0x000e: INVOKE (r0v0 un5.f) STATIC call: rn5.l.b(rn5.i):rn5.l A[MD:(rn5.i):rn5.l (m), WRAPPED]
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
public final class f implements rn5.i {
    /* JADX INFO: Fake field, exist only in values array */
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public static final rn5.l f374462d;

    static {
        f374462d = rn5.l.b(fVar);
    }

    public f() {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f374463e.clone();
    }

    @Override // tn5.b
    public void call(Object obj) {
        ((rn5.r) obj).d();
    }
}
