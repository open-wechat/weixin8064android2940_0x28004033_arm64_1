package jr0;

/* loaded from: classes6.dex */
public final class n7 extends th5.a implements kotlinx.coroutines.q0 {
    public n7(kotlinx.coroutines.p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        System.out.println((Object) ("CoroutineExceptionHandler got " + th6));
    }
}
