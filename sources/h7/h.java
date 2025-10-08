package h7;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import d7.m;
import java.io.File;

/* loaded from: classes15.dex */
public class h implements f {

    /* renamed from: a */
    public final Context f259529a;

    /* renamed from: b */
    public final Class f259530b;

    /* renamed from: c */
    public Handler f259531c;

    /* renamed from: d */
    public HandlerThread f259532d;

    /* renamed from: e */
    public i7.d f259533e;

    /* renamed from: f */
    public i7.a f259534f;

    /* renamed from: g */
    public final a f259535g = new a();

    public h(Context context) {
        this.f259529a = context;
        try {
            this.f259530b = Class.forName("android.os.RichTapVibrationEffect");
            int iIntValue = ((Integer) this.f259530b.getMethod("checkIfRichTapSupport", new Class[0]).invoke(null, new Object[0])).intValue();
            if (1 == iIntValue) {
                m.f208484c = true;
            } else {
                m.f208482a = (65280 & iIntValue) >> 8;
                m.f208483b = (iIntValue & 255) >> 0;
                m.f208484c = false;
            }
        } catch (Exception unused) {
        }
    }

    @Override // h7.f
    public void a(boolean z16) {
        a aVar = this.f259535g;
        if (z16) {
            aVar.f259500c = Integer.MAX_VALUE;
        } else {
            aVar.f259500c = 0;
        }
    }

    @Override // h7.f
    public void b() {
        this.f259535g.b();
        e();
        d7.c.c(this.f259529a).e();
    }

    @Override // h7.f
    public void c(File file, int i16, int i17, i7.a aVar) {
        a aVar2 = this.f259535g;
        aVar2.b();
        aVar2.f259507j = file;
        aVar2.f259501d = i16;
        aVar2.f259502e = i17;
        aVar2.f259504g = aVar;
    }

    public final void d(String str, int i16, int i17, i7.a aVar) {
        this.f259534f = aVar;
        HandlerThread handlerThread = new HandlerThread("Richtap-Sync");
        this.f259532d = handlerThread;
        handlerThread.start();
        g gVar = new g(this, this.f259532d.getLooper(), i16, i17);
        this.f259531c = gVar;
        a aVar2 = this.f259535g;
        i7.d dVar = new i7.d(gVar, str, aVar2);
        this.f259533e = dVar;
        i7.a aVar3 = aVar2.f259504g;
        if (aVar3 != null) {
            if (aVar3.getCurrentPosition() < 0) {
                this.f259533e.f267651a = aVar2.f259504g.getCurrentPosition();
                this.f259533e.a(aVar2.f259504g.getCurrentPosition(), aVar2.f259505h);
                return;
            } else {
                i7.d dVar2 = this.f259533e;
                long j16 = aVar2.f259505h;
                dVar2.f267651a = j16;
                dVar2.a(j16, j16);
                return;
            }
        }
        if (aVar == null && m.f208482a >= 24) {
            d7.c.c(this.f259529a).a(str, 1, 0, i16, i17);
            this.f259531c.sendEmptyMessageDelayed(102, m.d(str));
        } else if (aVar != null) {
            dVar.f267651a = aVar.getCurrentPosition();
            this.f259533e.a(aVar.getCurrentPosition(), 0L);
        } else {
            synchronized (dVar) {
                dVar.c(0L, 0L);
            }
            dVar.b();
        }
    }

    public final void e() {
        HandlerThread handlerThread = this.f259532d;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f259532d = null;
            this.f259531c = null;
            this.f259533e = null;
        }
    }

    @Override // h7.f
    public int getCurrentPosition() {
        e7.c cVar;
        a aVar = this.f259535g;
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
        a aVar = this.f259535g;
        if (6 != aVar.f259506i) {
            return;
        }
        e();
        d7.c.c(this.f259529a).e();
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
        a aVar = this.f259535g;
        File file = aVar.f259507j;
        if (file != null) {
            aVar.f259498a = m.h(file);
        }
        if (1 == m.i(aVar.f259498a)) {
            aVar.f259498a = m.a(aVar.f259498a);
        }
        if (24 > m.f208482a) {
            aVar.f259498a = m.j(aVar.f259498a);
            aVar.f259498a = m.k(aVar.f259498a);
        }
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
        this.f259535g.b();
        e();
    }

    @Override // h7.f
    public boolean seekTo(int i16) {
        a aVar = this.f259535g;
        if (a.a(aVar.f259503f) && i16 >= 0 && i16 <= aVar.f259503f.getDuration()) {
            e();
            d7.c.c(this.f259529a).e();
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
        a aVar = this.f259535g;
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
