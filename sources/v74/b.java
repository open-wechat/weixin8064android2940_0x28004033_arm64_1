package v74;

import android.content.Context;
import b94.b1;
import b94.c1;
import b94.v0;
import urgen.ur_0025.UR_B0D8;

/* loaded from: classes12.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f380035d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f380036e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f380037f;

    public b(z zVar, Context context, di5.l lVar) {
        this.f380035d = zVar;
        this.f380036e = context;
        this.f380037f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f380036e;
        di5.l lVar = this.f380037f;
        z zVar = this.f380035d;
        b1 b1Var = (b1) ((oh5.n) zVar.f380090a).getValue();
        if (b1Var != null) {
            c cVar = new c(false, true, zVar, context, lVar);
            v0 v0Var = new v0();
            v0Var.f13522i = cVar;
            UR_B0D8.UR_2A8C(((c1) b1Var).getCppPointer(), true, v0Var);
        }
    }
}
