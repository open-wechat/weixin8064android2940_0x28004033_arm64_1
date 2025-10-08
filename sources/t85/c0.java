package t85;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.voipmp.platform.f0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import jt.q0;
import jt.r0;

/* loaded from: classes13.dex */
public final class c0 implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public int f362395a = -1;

    /* renamed from: b, reason: collision with root package name */
    public final q0 f362396b = new q0(this, 4);

    /* renamed from: c, reason: collision with root package name */
    public boolean f362397c;

    public c0() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        new ld4.b(context);
        this.f362397c = true;
    }

    @Override // f4.a
    public void accept(Object obj) {
        r0 it = (r0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.VoIPMP.VoIPMPAudioRouter", "krxkli - accept: AudioRouteInfo:" + it + " isRingMode:" + this.f362397c, null);
        int i16 = it.f284106c;
        int i17 = it.f284104a;
        if (i16 == 1) {
            de4.e eVar = new de4.e();
            eVar.c(it.f284107d);
            eVar.e(it.a());
            eVar.f(de4.f.a(i17));
            eVar.d(true);
            this.f362395a = i17;
            if (i17 == 4) {
                ((s95.o) n0.c(s95.o.class)).jc();
            }
            f0.f167272b.q(eVar, new z(this, it));
            return;
        }
        if (i16 == 2) {
            de4.e eVar2 = new de4.e();
            eVar2.c(it.f284107d);
            eVar2.e(it.a());
            eVar2.f(de4.f.a(i17));
            eVar2.d(false);
            f0.f167272b.r(eVar2, b0.f362394a);
            return;
        }
        if (i16 != 3) {
            if (i16 == 4 && i17 == 4 && this.f362397c) {
                ((s95.o) n0.c(s95.o.class)).hd();
                return;
            }
            return;
        }
        de4.e eVar3 = new de4.e();
        eVar3.c(it.f284107d);
        eVar3.e(it.a());
        eVar3.f(de4.f.a(i17));
        eVar3.d(false);
        f0.f167272b.p(eVar3, a0.f362393a);
    }
}
