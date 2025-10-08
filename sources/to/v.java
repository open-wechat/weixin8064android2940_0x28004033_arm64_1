package to;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Choreographer;
import com.tencent.mm.danmaku.render.NativeDanmakuView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes14.dex */
public class v implements Handler.Callback {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f366103d;

    public v(j jVar, u uVar) {
        this.f366103d = new WeakReference(jVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        long jUptimeMillis;
        vo.a aVar;
        j jVar = (j) this.f366103d.get();
        if (jVar == null) {
            return false;
        }
        switch (message.what) {
            case 1:
                jVar.f366066e = false;
                jVar.f366078t = true;
                jVar.f366064J.f(true);
                Object obj = message.obj;
                if (obj != null) {
                    jVar.f366077s = ((Long) obj).longValue();
                } else {
                    jVar.f366077s = 0L;
                }
                jVar.f366083y = 0;
                jVar.f366084z = 0;
                jVar.A = 0;
                xo.e eVar = jVar.f366075q;
                eVar.getClass();
                eVar.f425671c = SystemClock.uptimeMillis();
                xo.e eVar2 = jVar.f366075q;
                eVar2.f425669a = 0L;
                eVar2.f425670b = 0L;
                if (m2.g() <= 2) {
                    m2.j(jVar.f366065d, "message start:startTime:" + jVar.f366077s, null);
                }
                jVar.j();
                return false;
            case 2:
                jVar.j();
                return false;
            case 3:
                jVar.i();
                return false;
            case 4:
                jVar.q();
                if (jVar.f366068g && !jVar.f366066e && jVar.f366067f) {
                    if (jVar.M == 0 && jVar.N != null) {
                        Choreographer.getInstance().postFrameCallback(jVar.N);
                    }
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    vo.g gVar = jVar.G.f385232c;
                    if ((gVar == null ? -1L : gVar.a()) < 0) {
                        jUptimeMillis = SystemClock.uptimeMillis() - jVar.f366076r;
                    } else {
                        long jUptimeMillis3 = SystemClock.uptimeMillis();
                        long j16 = jVar.E;
                        if (jUptimeMillis3 - j16 >= 200) {
                            jVar.E = jUptimeMillis3;
                            vo.g gVar2 = jVar.G.f385232c;
                            long jA = gVar2 != null ? gVar2.a() : -1L;
                            jVar.F = jA;
                            jUptimeMillis = jA;
                        } else {
                            jUptimeMillis = (jVar.F + jUptimeMillis3) - j16;
                        }
                    }
                    jVar.f366074p.f425675a = jUptimeMillis;
                    xo.e eVar3 = jVar.f366075q;
                    eVar3.getClass();
                    long jUptimeMillis4 = SystemClock.uptimeMillis() - eVar3.f425671c;
                    eVar3.f425670b = jUptimeMillis4;
                    eVar3.f425669a += jUptimeMillis4;
                    eVar3.f425671c = SystemClock.uptimeMillis();
                    m2.g();
                    if (jVar.f366078t) {
                        jVar.f366064J.a();
                        jVar.f366078t = false;
                    }
                    try {
                        if (m2.g() <= 1) {
                            jVar.f366080v = SystemClock.uptimeMillis();
                        }
                        jVar.s();
                        if (m2.g() <= 1) {
                            jVar.f366081w = SystemClock.uptimeMillis();
                        }
                        jVar.k();
                        if (m2.g() <= 1) {
                            jVar.f366082x = SystemClock.uptimeMillis();
                        }
                        jVar.d();
                        jVar.o();
                    } catch (Throwable th6) {
                        m2.e(jVar.f366065d, th6.toString() + th6, null);
                    }
                    jVar.r((16 + jUptimeMillis2) - SystemClock.uptimeMillis());
                }
                return false;
            case 5:
                StringBuilder sb6 = new StringBuilder("handleSeek() msg.obj is null = ");
                sb6.append(message.obj == null);
                m2.j(jVar.f366065d, sb6.toString(), null);
                Object obj2 = message.obj;
                if (obj2 != null) {
                    jVar.f366077s = ((Long) obj2).longValue();
                    jVar.f366078t = true;
                    jVar.j();
                }
                m2.g();
                return false;
            case 6:
                m2.j(jVar.f366065d, "handleQuit()", null);
                jVar.f366066e = true;
                jVar.o();
                xo.g gVar3 = jVar.G.f385230a;
                synchronized (gVar3) {
                    gVar3.f425673a.trimToSize(0);
                }
                jVar.f366070i.b();
                xo.c cVar = jVar.f366072n.f366054a;
                LinkedList linkedList = cVar.f425662a;
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    xo.b bVar = (xo.b) it.next();
                    if (bVar != null) {
                        bVar.a();
                    }
                }
                linkedList.clear();
                cVar.f425665d = 0;
                cVar.f425666e = 0;
                cVar.f425667f = 0;
                m2.j(jVar.f366065d, "message quit", null);
                return false;
            case 7:
                Object obj3 = message.obj;
                if (obj3 instanceof vo.d) {
                    vo.d dVar = (vo.d) obj3;
                    String str = jVar.f366065d;
                    m2.j(str, "handleConfigChanged with context!", null);
                    jVar.G = dVar;
                    jVar.f366073o.f366101c = dVar;
                    jVar.f366071m.f366090a = dVar;
                    a aVar2 = jVar.f366064J;
                    aVar2.f366050e = dVar;
                    if (!(jVar.f366069h instanceof wo.k) && (aVar = dVar.f385237h) != null) {
                        jVar.L.f366108e = aVar.f385209i;
                    }
                    aVar2.e();
                    jVar.f366070i.d();
                    m2.j(str, "message config changed with context!", null);
                } else {
                    String str2 = jVar.f366065d;
                    m2.j(str2, "handleConfigChanged()", null);
                    jVar.f366064J.e();
                    jVar.f366070i.d();
                    m2.j(str2, "message config changed", null);
                }
                return false;
            case 8:
                m2.j(jVar.f366065d, "handleRelease()", null);
                w wVar = jVar.L;
                if (wVar.f366105b != null && !wVar.f366106c.booleanValue()) {
                    wVar.f366105b.quitSafely();
                }
                wVar.f366105b = null;
                jVar.f366073o.getClass();
                jVar.f366072n.getClass();
                return false;
            case 9:
                m2.j(jVar.f366065d, "handleClear()", null);
                jVar.f366064J.a();
                xo.g gVar4 = jVar.G.f385230a;
                synchronized (gVar4) {
                    gVar4.f425673a.trimToSize(0);
                }
                jVar.f366070i.b();
                return false;
            case 10:
                jVar.h();
                return false;
            case 11:
                m2.j("surface_lock", "handleClearDrawingCache", null);
                jVar.q();
                if (jVar.f366068g) {
                    jVar.c();
                }
                return false;
            case 12:
                jVar.o();
                jVar.r(4L);
                return false;
            case 13:
                jVar.d();
                return false;
            case 14:
                a aVar3 = jVar.f366064J;
                if (aVar3 instanceof x) {
                    x xVar = (x) aVar3;
                    xVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    Iterator it5 = ((ArrayList) xVar.f366114n).iterator();
                    while (it5.hasNext()) {
                        arrayList.addAll((List) it5.next());
                    }
                    m2.j(xVar.f366109i, "getDrawingDanmakuList: size = %d" + arrayList.size(), null);
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        uo.a aVar4 = (uo.a) it6.next();
                        jVar.G.b(aVar4).f(aVar4);
                    }
                }
                return false;
            case 15:
                Object obj4 = message.obj;
                if (obj4 instanceof uo.e) {
                    uo.e eVar4 = (uo.e) obj4;
                    jVar.P = eVar4;
                    wo.i iVar = jVar.f366069h;
                    if (iVar.getView() instanceof NativeDanmakuView) {
                        ((NativeDanmakuView) iVar.getView()).setDrawMask(eVar4);
                    }
                }
                return false;
            default:
                return false;
        }
    }
}
