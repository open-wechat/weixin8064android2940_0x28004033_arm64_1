package h7;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.HapticPlayer;
import android.os.SystemClock;
import d7.m;
import java.io.File;

/* loaded from: classes15.dex */
public class j implements f {

    /* renamed from: a */
    public final Context f259540a;

    /* renamed from: b */
    public HapticPlayer f259541b;

    /* renamed from: c */
    public Handler f259542c;

    /* renamed from: d */
    public HandlerThread f259543d;

    /* renamed from: e */
    public i7.d f259544e;

    /* renamed from: f */
    public i7.a f259545f;

    /* renamed from: g */
    public final a f259546g = new a();

    public j(Context context) {
        this.f259540a = context;
    }

    @Override // h7.f
    public void a(boolean z16) {
        a aVar = this.f259546g;
        if (z16) {
            aVar.f259500c = Integer.MAX_VALUE;
        } else {
            aVar.f259500c = 0;
        }
    }

    @Override // h7.f
    public void b() {
        try {
            this.f259546g.b();
            if (this.f259541b == null) {
                return;
            }
            e();
            this.f259541b.stop();
        } catch (Throwable unused) {
        }
    }

    @Override // h7.f
    public void c(File file, int i16, int i17, i7.a aVar) {
        a aVar2 = this.f259546g;
        aVar2.b();
        aVar2.f259507j = file;
        aVar2.f259501d = i16;
        aVar2.f259502e = i17;
        aVar2.f259504g = aVar;
    }

    public final void d(String str, int i16, int i17, i7.a aVar) {
        this.f259545f = aVar;
        HandlerThread handlerThread = new HandlerThread("Tencent-Sync");
        this.f259543d = handlerThread;
        handlerThread.start();
        i iVar = new i(this, this.f259543d.getLooper(), i16, i17);
        this.f259542c = iVar;
        a aVar2 = this.f259546g;
        i7.d dVar = new i7.d(iVar, str, aVar2);
        this.f259544e = dVar;
        i7.a aVar3 = aVar2.f259504g;
        if (aVar3 == null) {
            if (aVar != null) {
                dVar.f267651a = aVar.getCurrentPosition();
                this.f259544e.a(aVar.getCurrentPosition(), 0L);
                return;
            } else {
                synchronized (dVar) {
                    dVar.c(0L, 0L);
                }
                dVar.b();
                return;
            }
        }
        if (aVar3.getCurrentPosition() < 0) {
            this.f259544e.f267651a = aVar2.f259504g.getCurrentPosition();
            this.f259544e.a(aVar2.f259504g.getCurrentPosition(), aVar2.f259505h);
        } else {
            i7.d dVar2 = this.f259544e;
            long j16 = aVar2.f259505h;
            dVar2.f267651a = j16;
            dVar2.a(j16, j16);
        }
    }

    public final void e() {
        HandlerThread handlerThread = this.f259543d;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f259543d = null;
            this.f259542c = null;
            this.f259544e = null;
        }
    }

    @Override // h7.f
    public int getCurrentPosition() {
        e7.c cVar;
        a aVar = this.f259546g;
        i7.a aVar2 = aVar.f259504g;
        if (aVar2 != null) {
            return aVar2.getCurrentPosition();
        }
        int i16 = aVar.f259506i;
        if (i16 == 6) {
            return (int) ((SystemClock.elapsedRealtime() - aVar.f259499b) + aVar.f259505h);
        }
        if (i16 == 7) {
            return aVar.f259505h;
        }
        if (i16 == 9 && (cVar = aVar.f259503f) != null) {
            return cVar.getDuration();
        }
        return 0;
    }

    @Override // h7.f
    public void pause() {
        a aVar = this.f259546g;
        if (6 != aVar.f259506i) {
            return;
        }
        HapticPlayer hapticPlayer = this.f259541b;
        if (hapticPlayer != null) {
            hapticPlayer.stop();
        }
        e();
        aVar.f259506i = 7;
        if (!a.a(aVar.f259503f)) {
            aVar.f259505h = 0;
            return;
        }
        i7.a aVar2 = aVar.f259504g;
        if (aVar2 != null) {
            aVar.f259505h = aVar2.getCurrentPosition();
            return;
        }
        int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - aVar.f259499b);
        if (iElapsedRealtime < 0) {
            aVar.f259505h = 0;
        } else {
            aVar.f259505h += iElapsedRealtime;
        }
    }

    @Override // h7.f
    public boolean prepare() {
        a aVar = this.f259546g;
        File file = aVar.f259507j;
        if (file != null) {
            aVar.f259498a = m.h(file);
        }
        if (1 == m.i(aVar.f259498a)) {
            aVar.f259498a = m.a(aVar.f259498a);
        }
        aVar.f259498a = m.j(aVar.f259498a);
        aVar.f259498a = m.k(aVar.f259498a);
        e7.c cVarG = m.g(aVar.f259498a);
        if (a.a(cVarG)) {
            aVar.f259503f = cVarG;
            return true;
        }
        aVar.b();
        return false;
    }

    @Override // h7.f
    public void release() {
        this.f259546g.b();
        e();
        HapticPlayer hapticPlayer = this.f259541b;
        if (hapticPlayer != null) {
            hapticPlayer.stop();
        }
        this.f259541b = null;
    }

    @Override // h7.f
    public boolean seekTo(int i16) {
        a aVar = this.f259546g;
        if (a.a(aVar.f259503f) && i16 >= 0 && i16 <= aVar.f259503f.getDuration()) {
            HapticPlayer hapticPlayer = this.f259541b;
            if (hapticPlayer != null) {
                hapticPlayer.stop();
            }
            e();
            aVar.f259505h = i16;
            String strC = m.c(aVar.f259498a, i16);
            if (strC == null || "".equals(strC)) {
                if (aVar.f259500c > 0) {
                    strC = aVar.f259498a;
                    aVar.f259505h = 0;
                } else {
                    aVar.f259506i = 9;
                }
            }
            if (6 != aVar.f259506i) {
                return true;
            }
            aVar.f259499b = SystemClock.elapsedRealtime();
            i7.a aVar2 = aVar.f259504g;
            if (aVar2 != null) {
                d(aVar.f259498a, aVar.f259501d, aVar.f259502e, aVar2);
            } else {
                d(strC, aVar.f259501d, aVar.f259502e, null);
            }
            return true;
        }
        return false;
    }

    @Override // h7.f
    public boolean start() {
        a aVar = this.f259546g;
        if (6 == aVar.f259506i || !a.a(aVar.f259503f) || aVar.f259505h < 0) {
            return false;
        }
        if (9 == aVar.f259506i) {
            aVar.f259505h = 0;
        }
        String strC = m.c(aVar.f259498a, aVar.f259505h);
        if (strC == null || "".equals(strC)) {
            aVar.f259506i = 9;
            return false;
        }
        aVar.f259499b = SystemClock.elapsedRealtime();
        aVar.f259506i = 6;
        i7.a aVar2 = aVar.f259504g;
        if (aVar2 != null) {
            d(aVar.f259498a, aVar.f259501d, aVar.f259502e, aVar2);
            return true;
        }
        d(strC, aVar.f259501d, aVar.f259502e, null);
        return true;
    }
}
