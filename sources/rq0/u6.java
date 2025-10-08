package rq0;

/* loaded from: classes6.dex */
public final /* synthetic */ class u6 extends kotlin.jvm.internal.m implements di5.l {
    public u6(Object obj) {
        super(1, obj, w6.class, "changeBgmVolume", "changeBgmVolume(F)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        w6 w6Var = (w6) this.receiver;
        kotlinx.coroutines.l.d(w6Var.getMainScope(), null, null, new b6(w6Var, fFloatValue, null), 3, null);
        return oh5.f0.f319900a;
    }
}
