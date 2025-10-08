package u81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371392d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(c1 c1Var) {
        super(1);
        this.f371392d = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.VideoCast.VideoCastController", "reconnect: isSuccess = " + zBooleanValue, null);
        if (zBooleanValue) {
            c1 c1Var = this.f371392d;
            c1Var.c(c1Var.f371324i, 5);
        }
        return oh5.f0.f319900a;
    }
}
