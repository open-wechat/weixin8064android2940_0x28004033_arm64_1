package ia0;

import android.content.Context;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import r53.i3;

@cv4.b
/* loaded from: classes7.dex */
public final class k1 extends ug0.o {

    /* renamed from: m, reason: collision with root package name */
    public final s53.z f268634m = new j1();

    @Override // ug0.o
    public void Ba() {
        ((u1) ((i3) rg0.j1.s(i3.class))).Ka().cb(this.f268634m);
    }

    @Override // ug0.o, bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        m2.j("MicroMsg.TextStatus.TextStatusMMFeatureService", "onCreate: ", null);
    }

    @Override // ug0.o
    public void sa(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.TextStatus.TextStatusMMFeatureService", "onAccountInitAfter() called with: context = " + context, null);
        ((u1) ((i3) rg0.j1.s(i3.class))).Ka().s0(this.f268634m, null);
    }
}
