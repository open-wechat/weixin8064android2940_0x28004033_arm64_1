package p003if;

import c71.b2;
import c71.x1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kf.b;
import m71.e;
import t81.b0;
import t81.q0;
import t81.z;
import w81.a;
import w81.c;
import ze.f;

/* loaded from: classes8.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f269697d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f269698e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f269699f;

    public j(f fVar, int i16, int i17) {
        this.f269699f = fVar;
        this.f269697d = i16;
        this.f269698e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar;
        f fVar2 = this.f269699f;
        int i16 = this.f269697d;
        int i17 = this.f269698e;
        if (!fVar2.B) {
            m2.j(fVar2.B(), "onMediaPlayerInfo, mp released", null);
            return;
        }
        m2.j(fVar2.B(), "onInfo, what:%d, extra:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 701) {
            fVar2.f269665v = fVar2.f269646h.isPlaying();
            m2.j(fVar2.B(), "onInfo, buffering start, isPlayingBeforeBuffering:%b", Boolean.valueOf(fVar2.f269665v));
            if (fVar2.U()) {
                ((b0) fVar2.f269647i).i();
            }
            b bVar = fVar2.f269655q;
            if (bVar != null) {
                e eVar = fVar2.f269646h;
                z zVar = (z) bVar;
                kf.f fVarB = zVar.b();
                a aVar = zVar.f362352c;
                aVar.getClass();
                if (eVar == null || fVarB == null) {
                    return;
                }
                c cVar = aVar.f389792a;
                if (cVar.f389804k <= 0) {
                    cVar.f389802i++;
                    boolean z16 = x8.f182599a;
                    cVar.f389804k = System.currentTimeMillis();
                    q0 q0Var = (q0) fVarB;
                    q0Var.a(1234L, 50L, 1L, false);
                    if (x1.c(eVar)) {
                        q0Var.a(1234L, 98L, 1L, false);
                        return;
                    } else {
                        if (aVar.b(eVar)) {
                            q0Var.a(1234L, 103L, 1L, false);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i16 != 702) {
            if (i16 == 3) {
                if (!fVar2.B) {
                    m2.j(fVar2.B(), "onMediaPlayerVideoFirstFrame, mp released", null);
                    return;
                }
                m2.j(fVar2.B(), "onMediaPlayerVideoFirstFrame", null);
                if (fVar2.f269655q == null || (fVar = fVar2.f269659s) == null) {
                    return;
                }
                b2.a(fVar.getAppId());
                return;
            }
            return;
        }
        boolean zIsPlaying = fVar2.f269646h.isPlaying();
        m2.j(fVar2.B(), "onInfo, buffering end, isPlayingBeforeBuffering:%b, isCurrentPlaying:%b", Boolean.valueOf(fVar2.f269665v), Boolean.valueOf(zIsPlaying));
        if (fVar2.f269665v) {
            fVar2.f269665v = false;
            if (zIsPlaying && fVar2.U()) {
                m2.j(fVar2.B(), "onInfo, buffering end, notify video play", null);
                ((b0) fVar2.f269647i).g(false);
            }
        } else if (!zIsPlaying && fVar2.U()) {
            m2.j(fVar2.B(), "onInfo, buffering end, notify video pause", null);
            ((b0) fVar2.f269647i).f(false);
        }
        b bVar2 = fVar2.f269655q;
        if (bVar2 != null) {
            e eVar2 = fVar2.f269646h;
            z zVar2 = (z) bVar2;
            kf.f fVarB2 = zVar2.b();
            a aVar2 = zVar2.f362352c;
            aVar2.getClass();
            if (eVar2 == null || fVarB2 == null) {
                return;
            }
            c cVar2 = aVar2.f389792a;
            if (cVar2.f389804k <= 0) {
                m2.e("MicroMsg.SameLayer.AppBrandVideoProfileReport", "onMediaPlayerVideoBufferEnd, but has not call onMediaPlayerVideoBufferStart, why?", null);
                return;
            }
            if (cVar2.f389805l <= 0) {
                boolean z17 = x8.f182599a;
                cVar2.f389805l = System.currentTimeMillis();
                q0 q0Var2 = (q0) fVarB2;
                q0Var2.a(1234L, 51L, 1L, false);
                long j16 = cVar2.f389805l - cVar2.f389804k;
                cVar2.f389803j += j16;
                q0Var2.a(1234L, 53L, j16, false);
                m2.j("MicroMsg.SameLayer.AppBrandVideoProfileReport", "onMediaPlayerVideoBufferEnd, bufferTime:%s", Long.valueOf(j16));
                if (x1.c(eVar2)) {
                    q0Var2.a(1234L, 99L, 1L, false);
                    q0Var2.a(1234L, 101L, j16, false);
                } else if (aVar2.b(eVar2)) {
                    q0Var2.a(1234L, 104L, 1L, false);
                    q0Var2.a(1234L, 106L, j16, false);
                }
            }
            cVar2.f389804k = 0L;
            cVar2.f389805l = 0L;
        }
    }
}
