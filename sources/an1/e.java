package an1;

import android.os.HandlerThread;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.y6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import iw1.d0;
import iw1.e0;
import vn.v1;
import wk.w;

/* loaded from: classes13.dex */
public final class e implements u {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f4608a;

    /* renamed from: b, reason: collision with root package name */
    public final q3 f4609b;

    /* renamed from: c, reason: collision with root package name */
    public final HandlerThread f4610c;

    /* renamed from: d, reason: collision with root package name */
    public y6 f4611d;

    /* renamed from: e, reason: collision with root package name */
    public final w f4612e;

    public e(ym1.a audioConfig, di5.l callback) {
        boolean zNa;
        kotlin.jvm.internal.o.g(audioConfig, "audioConfig");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f4608a = callback;
        HandlerThread handlerThread = new HandlerThread("MicroMsg.ScreenCastAudioEncoder" + hashCode());
        this.f4610c = handlerThread;
        handlerThread.start();
        this.f4609b = new q3(handlerThread.getLooper());
        int i16 = v1.f384945m.f384876v;
        if (i16 != -1) {
            zNa = i16 != 1 ? i16 != 2 ? ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_screec_cast_pc_debug, false) : false : true;
        } else {
            String str = z.f182616a;
            zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_screec_cast_pc_debug, false);
        }
        if (zNa) {
            z7 z7VarA = z7.a("/sdcard/ScreenCastDebug");
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = a3.f199467a;
            z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
                z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            StringBuilder sb6 = new StringBuilder("/sdcard/ScreenCastDebug/audio_");
            boolean z16 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime());
            sb6.append(".pcm");
            this.f4611d = new y6(sb6.toString());
        }
        w wVar = new w(audioConfig.f437779b, audioConfig.f437780c, 9);
        this.f4612e = wVar;
        wVar.e(1);
        wVar.f392685m = -19;
        wVar.f392697y = new a(this);
    }

    @Override // an1.u
    public void a() {
        c cVar = new c(this);
        if (this.f4610c.isAlive()) {
            this.f4609b.post(new b(cVar));
        }
    }

    @Override // an1.u
    public void stopRecord() {
        d dVar = new d(this);
        if (this.f4610c.isAlive()) {
            this.f4609b.post(new b(dVar));
        }
    }
}
