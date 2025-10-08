package lp3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes7.dex */
public final class t {

    /* renamed from: a */
    public static final t f299149a = new t();

    /* renamed from: b */
    public static final oh5.g f299150b = oh5.h.a(s.f299144d);

    /* renamed from: c */
    public static final AtomicBoolean f299151c = new AtomicBoolean(false);

    /* renamed from: d */
    public static final AtomicBoolean f299152d = new AtomicBoolean(false);

    /* renamed from: e */
    public static q2 f299153e;

    public final void a(kotlinx.coroutines.x0 lifecycleScope) {
        kotlin.jvm.internal.o.g(lifecycleScope, "lifecycleScope");
        m2.j("MicroMsg.SettingsHearingAidInitUI", "downloadResource!", null);
        q2 q2Var = f299153e;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        f299153e = kotlinx.coroutines.l.d(lifecycleScope, null, null, new q(null), 3, null);
    }

    public final boolean b() {
        StringBuilder sb6 = new StringBuilder("getIsDownloaded! downloaded state is ");
        AtomicBoolean atomicBoolean = f299151c;
        sb6.append(atomicBoolean);
        sb6.append(",downloading state is ");
        sb6.append(f299152d);
        m2.j("MicroMsg.SettingsHearingAidInitUI", sb6.toString(), null);
        return atomicBoolean.get();
    }

    public final up3.a0 c() {
        return (up3.a0) ((oh5.n) f299150b).getValue();
    }

    public final void d() {
        com.tencent.mm.udr.e0 e0Var = (com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class);
        c().getClass();
        WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) e0Var).ma("ilinkres_902ac54f", "hearing_aid_audio_zip");
        AtomicBoolean atomicBoolean = f299152d;
        AtomicBoolean atomicBoolean2 = f299151c;
        if (wxUdrResourceMa != null) {
            atomicBoolean2.set(true);
        } else if (!atomicBoolean.get()) {
            atomicBoolean2.set(false);
        }
        m2.j("MicroMsg.SettingsHearingAidInitUI", "updateDownloaded! downloaded state is " + atomicBoolean2 + ",downloading state is " + atomicBoolean, null);
    }
}
