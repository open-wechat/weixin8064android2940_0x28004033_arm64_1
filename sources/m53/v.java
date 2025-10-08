package m53;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import n53.p1;
import urgen.ur_54A4.UR_1007;

@cv4.b
/* loaded from: classes2.dex */
public final class v extends bv4.w implements n00.n {

    /* renamed from: e, reason: collision with root package name */
    public boolean f302727e;

    /* renamed from: d, reason: collision with root package name */
    public final String f302726d = "MicroMsg.LongVideoReddotService";

    /* renamed from: f, reason: collision with root package name */
    public final s f302728f = new s();

    public void aa(boolean z16) {
        m2.j(this.f302726d, "LongVideo-Trace, invalid Reddot Observer: " + z16, null);
        this.f302727e = z16;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        m2.j(this.f302726d, "LongVideo-Trace, startReddotObserver", null);
        ah0.v.V(new u(this));
        p1 p1Var = (p1) p1.f308979d.a();
        s listener = this.f302728f;
        kotlin.jvm.internal.o.g(listener, "listener");
        UR_1007.UR_ABD8(p1Var.getCppPointer(), listener);
    }
}
