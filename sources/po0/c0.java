package po0;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;

/* loaded from: classes10.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f329121a = kotlinx.coroutines.y0.a(p1.f293216c.y(1).plus(r3.a(null, 1, null)));

    /* renamed from: b, reason: collision with root package name */
    public b f329122b;

    /* renamed from: c, reason: collision with root package name */
    public AudioCacheInfo f329123c;

    public static final void a(c0 c0Var, String str, int i16) {
        c0Var.getClass();
        m2.j("MicroMsg.MovieComposingMusicPlayer", "onAllComplete " + str + ' ' + i16, null);
        AudioCacheInfo audioCacheInfo = c0Var.f329123c;
        if (audioCacheInfo == null) {
            return;
        }
        if (i16 == 0) {
            audioCacheInfo.f146501m = true;
            return;
        }
        m2.e("MicroMsg.MovieComposingMusicPlayer", "onAllComplete, ret:" + i16, null);
    }

    public static final void b(c0 c0Var, AudioCacheInfo audioCacheInfo, di5.a aVar) {
        long j16;
        long j17;
        b bVar = c0Var.f329122b;
        if (bVar != null) {
            bVar.stop();
        }
        b bVar2 = c0Var.f329122b;
        if (bVar2 != null) {
            bVar2.recycle();
        }
        c0Var.f329122b = null;
        c0Var.f329123c = audioCacheInfo;
        if (audioCacheInfo == null) {
            return;
        }
        if (audioCacheInfo.d()) {
            j16 = audioCacheInfo.E;
            j17 = audioCacheInfo.F;
        } else {
            j16 = 0;
            j17 = -1;
        }
        String strValueOf = String.valueOf(audioCacheInfo.f146496e);
        String str = audioCacheInfo.f146500i;
        if (str == null) {
            str = "";
        }
        String str2 = audioCacheInfo.f146497f;
        String str3 = str2 == null ? "" : str2;
        r64.a aVar2 = new r64.a(strValueOf, str, str3, 0, 0);
        aVar2.f342869e = audioCacheInfo.f146501m;
        aVar2.f342868d = audioCacheInfo.f146509u;
        m2.j("MicroMsg.MovieComposingMusicPlayer", "prepareAudio " + aVar2 + " range: " + j16 + " - " + j17, null);
        if (str3.length() == 0) {
            if (str.length() == 0) {
                m2.e("MicroMsg.MovieComposingMusicPlayer", "prepareAudio can't find resource, " + audioCacheInfo, null);
                return;
            }
        }
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        b bVar3 = new b(context);
        bVar3.A(true);
        bVar3.H(j16, j17);
        bVar3.B(aVar2);
        bVar3.f329118c0 = new u(aVar);
        bVar3.D(v.f329180d);
        y64.h hVar = bVar3.f432463f;
        if (hVar != null) {
            hVar.f432432m = new w(c0Var);
        }
        bVar3.L();
        c0Var.f329122b = bVar3;
    }

    public static /* synthetic */ q2 d(c0 c0Var, boolean z16, di5.a aVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        return c0Var.c(z16, aVar);
    }

    public final q2 c(boolean z16, di5.a aVar) {
        return kotlinx.coroutines.l.d(this.f329121a, null, null, new t(this, z16, aVar, null), 3, null);
    }

    public final q2 e(AudioCacheInfo audioCacheInfo, di5.p pVar, di5.a aVar) {
        return kotlinx.coroutines.l.d(this.f329121a, null, null, new a0(audioCacheInfo, pVar, this, aVar, null), 3, null);
    }

    public final q2 f() {
        return kotlinx.coroutines.l.d(this.f329121a, null, null, new b0(this, null), 3, null);
    }
}
