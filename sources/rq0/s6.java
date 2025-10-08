package rq0;

/* loaded from: classes6.dex */
public final /* synthetic */ class s6 extends kotlin.jvm.internal.m implements di5.l {
    public s6(Object obj) {
        super(1, obj, w6.class, "changeLyricsShowState", "changeLyricsShowState(Z)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        w6 w6Var = (w6) this.receiver;
        kotlinx.coroutines.l.d(w6Var.getMainScope(), null, null, new c6(w6Var, zBooleanValue, false, null), 3, null);
        return oh5.f0.f319900a;
    }
}
