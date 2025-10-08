package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f14897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(o0 o0Var) {
        super(1);
        this.f14897d = o0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.MediaCastController", "reconnect: isSuccess = " + zBooleanValue, null);
        if (zBooleanValue) {
            o0 o0Var = this.f14897d;
            o0Var.c(o0Var.f14953m, a.f14844h);
        }
        return oh5.f0.f319900a;
    }
}
