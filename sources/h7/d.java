package h7;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.os.Vibrator;
import d7.l;
import d7.m;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class d implements f {

    /* renamed from: a */
    public final Vibrator f259516a;

    /* renamed from: b */
    public final Context f259517b;

    /* renamed from: c */
    public d7.b f259518c;

    /* renamed from: d */
    public Handler f259519d;

    /* renamed from: e */
    public HandlerThread f259520e;

    /* renamed from: f */
    public i7.d f259521f;

    /* renamed from: g */
    public i7.a f259522g;

    /* renamed from: h */
    public final a f259523h = new a();

    /* renamed from: i */
    public l f259524i;

    public d(Context context) {
        this.f259517b = context;
        this.f259516a = (Vibrator) context.getSystemService("vibrator");
        d7.b bVar = new d7.b(context);
        this.f259518c = bVar;
        bVar.start();
    }

    @Override // h7.f
    public void a(boolean z16) {
        a aVar = this.f259523h;
        if (z16) {
            aVar.f259500c = Integer.MAX_VALUE;
        } else {
            aVar.f259500c = 0;
        }
    }

    @Override // h7.f
    public void b() {
        this.f259523h.b();
        f();
        g();
    }

    @Override // h7.f
    public void c(File file, int i16, int i17, i7.a aVar) {
        a aVar2 = this.f259523h;
        aVar2.b();
        aVar2.f259507j = file;
        aVar2.f259501d = i16;
        aVar2.f259502e = i17;
        aVar2.f259504g = aVar;
    }

    public void d(String str, int i16, int i17, int i18, int i19) throws JSONException {
        try {
            int i26 = new JSONObject(str).getJSONObject("Metadata").getInt("Version");
            if (i26 == 1) {
                g();
                this.f259518c.a(new d7.a(str, i16, i17, i18, i19));
                return;
            }
            if (i26 == 2) {
                f();
                String strK = m.k(m.j(str));
                l lVar = new l();
                this.f259524i = lVar;
                synchronized (lVar) {
                    if (i17 >= 0) {
                        try {
                            lVar.f208475a = i17;
                        } finally {
                        }
                    }
                    if (i18 >= 0 && i18 <= 255) {
                        lVar.f208477c = i18;
                    }
                }
                l lVar2 = this.f259524i;
                g7.a aVarF = m.f(strK);
                lVar2.a(i16, i17, aVarF != null ? aVarF.getDuration() : 0, new b(this, strK, i18, i19));
            }
        } catch (Exception unused) {
        }
    }

    public final void e(String str, int i16, int i17, i7.a aVar) {
        this.f259522g = aVar;
        HandlerThread handlerThread = new HandlerThread("Richtap-Sync");
        this.f259520e = handlerThread;
        handlerThread.start();
        c cVar = new c(this, this.f259520e.getLooper(), i16, i17);
        this.f259519d = cVar;
        a aVar2 = this.f259523h;
        i7.d dVar = new i7.d(cVar, str, aVar2);
        this.f259521f = dVar;
        i7.a aVar3 = aVar2.f259504g;
        if (aVar3 == null) {
            if (aVar != null) {
                dVar.f267651a = aVar.getCurrentPosition();
                this.f259521f.a(aVar.getCurrentPosition(), 0L);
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
            this.f259521f.f267651a = aVar2.f259504g.getCurrentPosition();
            this.f259521f.a(aVar2.f259504g.getCurrentPosition(), aVar2.f259505h);
        } else {
            i7.d dVar2 = this.f259521f;
            long j16 = aVar2.f259505h;
            dVar2.f267651a = j16;
            dVar2.a(j16, j16);
        }
    }

    public final void f() {
        HandlerThread handlerThread = this.f259520e;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f259520e = null;
            this.f259519d = null;
            this.f259521f = null;
        }
        l lVar = this.f259524i;
        if (lVar != null) {
            synchronized (lVar) {
                try {
                    HandlerThread handlerThread2 = lVar.f208479e;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                        lVar.f208479e = null;
                    }
                    lVar.f208480f = null;
                } catch (Throwable unused) {
                }
            }
            this.f259524i = null;
        }
    }

    public final void g() {
        d7.b bVar = this.f259518c;
        if (bVar != null) {
            synchronized (bVar.f208451d) {
                try {
                } catch (Exception unused) {
                }
                synchronized (bVar.f208452e) {
                    if (!((ArrayList) bVar.f208455h).isEmpty()) {
                        d7.a aVar = (d7.a) ((ArrayList) bVar.f208455h).get(0);
                        if (aVar.f208448g) {
                            aVar.f208448g = false;
                        }
                        bVar.f208451d.notify();
                    }
                }
            }
        }
        this.f259516a.cancel();
    }

    @Override // h7.f
    public int getCurrentPosition() {
        e7.c cVar;
        a aVar = this.f259523h;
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
        a aVar = this.f259523h;
        if (6 != aVar.f259506i) {
            return;
        }
        f();
        g();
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
        a aVar = this.f259523h;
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
        this.f259523h.b();
        f();
        d7.b bVar = this.f259518c;
        if (bVar != null) {
            bVar.f208454g = true;
            synchronized (bVar.f208451d) {
                try {
                    synchronized (bVar.f208452e) {
                        ((ArrayList) bVar.f208455h).clear();
                        bVar.f208455h = null;
                    }
                    bVar.f208451d.notify();
                } catch (Exception unused) {
                }
            }
            this.f259518c = null;
        }
    }

    @Override // h7.f
    public boolean seekTo(int i16) {
        a aVar = this.f259523h;
        if (a.a(aVar.f259503f) && i16 >= 0 && i16 <= aVar.f259503f.getDuration()) {
            f();
            g();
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
                e(aVar.f259498a, aVar.f259501d, aVar.f259502e, aVar2);
            } else {
                e(strC, aVar.f259501d, aVar.f259502e, null);
            }
            return true;
        }
        return false;
    }

    @Override // h7.f
    public boolean start() {
        a aVar = this.f259523h;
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
            e(aVar.f259498a, aVar.f259501d, aVar.f259502e, aVar2);
            return true;
        }
        e(strC, aVar.f259501d, aVar.f259502e, null);
        return true;
    }
}
