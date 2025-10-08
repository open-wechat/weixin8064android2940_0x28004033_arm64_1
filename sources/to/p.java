package to;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes14.dex */
public class p implements View.OnTouchListener {

    /* renamed from: d */
    public final j f366092d;

    public p(View view, vo.d dVar) {
        this.f366092d = new j(view, dVar);
    }

    public void a(List list, boolean z16) {
        j jVar = this.f366092d;
        jVar.getClass();
        m2.j(jVar.f366065d, "addLastAll: size = " + list.size() + ", needPreMeasure = " + z16, null);
        if (!z16) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jVar.f366070i.a((uo.a) it.next());
            }
            return;
        }
        g gVar = new g(jVar);
        t tVar = jVar.f366073o;
        tVar.getClass();
        if (list.isEmpty()) {
            return;
        }
        if (tVar.f366102d == null) {
            tVar.f366102d = new q3("DanmakuPremeasure");
        }
        tVar.f366102d.post(new r(tVar, list, gVar));
    }

    public void b(uo.a aVar, boolean z16) {
        j jVar = this.f366092d;
        if (z16) {
            aVar.f374528f = jVar.f366074p.f425675a;
        } else {
            jVar.getClass();
        }
        m2.j(jVar.f366065d, "addNow: danmaku time = " + aVar.f374528f + " usePlayTime = " + z16, null);
        f fVar = new f(jVar);
        t tVar = jVar.f366073o;
        if (tVar.f366100b == null) {
            try {
                tVar.f366100b = new Handler(Looper.getMainLooper());
            } catch (Throwable th6) {
                m2.e(tVar.f366099a, th6.toString(), null);
            }
        }
        Handler handler = tVar.f366100b;
        if (handler != null) {
            handler.post(new q(tVar, aVar, fVar));
        }
    }

    public uo.a c(int i16, Object obj) {
        uo.a aVarA;
        m mVar = this.f366092d.f366071m;
        Queue linkedBlockingQueue = (BlockingQueue) mVar.f366091b.get(i16);
        if (linkedBlockingQueue == null) {
            linkedBlockingQueue = new LinkedBlockingQueue();
        }
        uo.a aVar = (uo.a) linkedBlockingQueue.poll();
        if (aVar == null) {
            vo.d dVar = mVar.f366090a;
            if (i16 == -2147483647) {
                dVar.getClass();
                aVarA = new uo.h(dVar);
            } else {
                vo.e eVar = dVar.f385234e;
                aVarA = eVar != null ? eVar.a(dVar, i16) : null;
                if (aVarA == null) {
                    aVarA = new uo.c(dVar);
                }
            }
            aVar = aVarA;
            aVar.toString();
        } else {
            aVar.toString();
        }
        aVar.i();
        if (c.f366056b && obj == null) {
            throw new RuntimeException("Danmaku data should been null");
        }
        aVar.f374547y = obj;
        aVar.f374546x = true;
        return aVar;
    }

    public void d(uo.a aVar, wo.n nVar) {
        a aVar2 = this.f366092d.f366064J;
        aVar2.getClass();
        aVar.f374546x = true;
        aVar.f374545w = true;
        float f16 = aVar.f374531i;
        vo.d dVar = aVar2.f366050e;
        if (!aVar.e() && nVar != null) {
            uo.b bVarC = dVar.b(aVar).c(aVar, nVar);
            aVar.f374531i = bVarC.f374548a + (vo.d.d().f385245e * 2);
            aVar.f374532j = bVarC.f374549b + (vo.d.d().f385244d * 2);
            uo.f fVar = (uo.f) aVar;
            fVar.f374545w = false;
            fVar.D = ((int) (fVar.b() + fVar.f374531i)) / fVar.f374527e.f425674a;
        }
        float fB = (aVar.f374531i + aVar.b()) / (f16 + aVar.b());
        aVar.f374527e.f425674a = (long) (r5.f425674a * fB);
    }

    public void e() {
        j jVar = this.f366092d;
        m2.j(jVar.f366065d, "postInvalidate()", null);
        Handler handler = jVar.L.f366104a;
        if (handler != null) {
            handler.removeMessages(13);
        }
        jVar.L.b(13);
    }

    public boolean f() {
        j jVar = this.f366092d;
        return !jVar.f366066e && jVar.f366067f;
    }

    public void g() {
        j jVar = this.f366092d;
        w wVar = jVar.L;
        jVar.G.getClass();
        wVar.c(0);
        jVar.L.b(7);
    }

    public void h(boolean z16) {
        j jVar = this.f366092d;
        jVar.getClass();
        m2.j(jVar.f366065d, "pause(), isImmediately=" + z16, null);
        if (z16) {
            if (jVar.L.f366108e == 1) {
                jVar.i();
                return;
            }
        }
        jVar.L.b(3);
    }

    public void i() {
        j jVar = this.f366092d;
        if (!jVar.f366066e) {
            jVar.n();
        }
        jVar.L.b(8);
        jVar.K = null;
    }

    public void j(long j16) {
        j jVar = this.f366092d;
        w wVar = jVar.L;
        jVar.G.getClass();
        wVar.c(0);
        w wVar2 = jVar.L;
        Long lValueOf = Long.valueOf(j16);
        wVar2.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = lValueOf;
        if (wVar2.a()) {
            wVar2.f366104a.sendMessage(messageObtain);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/danmaku/core/DanmakuManager", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f366092d.onTouch(view, motionEvent);
        ie0.a.i(false, this, "com/tencent/mm/danmaku/core/DanmakuManager", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
