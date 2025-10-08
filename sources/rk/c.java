package rk;

import android.text.TextUtils;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import ok.m;
import ok.p;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a */
    public final h f346676a;

    /* renamed from: b */
    public final ok.b f346677b;

    /* renamed from: d */
    public final nk.h f346679d;

    /* renamed from: e */
    public final mk.c f346680e;

    /* renamed from: f */
    public String f346681f;

    /* renamed from: c */
    public final HashMap f346678c = new HashMap();

    /* renamed from: g */
    public volatile boolean f346682g = false;

    public c(boolean z16) {
        h hVar = new h(z16);
        this.f346676a = hVar;
        ok.b bVar = new ok.b(hVar);
        this.f346677b = bVar;
        hVar.f346708t = bVar;
        this.f346679d = new nk.h(null);
        this.f346680e = new mk.c();
    }

    public void a(String str) {
        String str2 = this.f346681f;
        this.f346680e.getClass();
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioPcmDataTrackTaskController", "cacheToFile appId:%s, filePath:%s", str2, str);
        mk.d dVar = new mk.d(new mk.a(str2, str), "AudioPcmDataTrackCacheToFileTask", 5);
        m.a();
        m.b(dVar);
    }

    public final void b(yt0.b bVar) {
        bVar.f439338z = true;
        int iD = this.f346676a.d(bVar.f439313a);
        int iE = this.f346676a.e();
        if (!this.f346682g) {
            if (iD <= 2000) {
                bVar.f439338z = false;
            }
            if (iD < 5000 && iE <= 5) {
                bVar.f439338z = false;
            } else {
                bVar.f439338z = true;
            }
            if (bVar.f439315c.contains("scale_intro")) {
                bVar.f439338z = false;
            }
        }
        if (iE > 5) {
            h hVar = this.f346676a;
            hVar.f346707s.clear();
            hVar.f346714z.clear();
            synchronized (hVar.f346695g) {
                hVar.f346714z.addAll(hVar.f346704p.keySet());
                Iterator it = hVar.f346714z.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    i iVar = (i) hVar.f346704p.get(str);
                    if (iVar != null && iVar.a(2)) {
                        hVar.f346707s.add(str);
                    }
                }
            }
            ArrayList arrayList = hVar.f346707s;
            if (arrayList.contains(bVar.f439313a)) {
                arrayList.remove(bVar.f439313a);
            }
            if (arrayList.size() > 2) {
                Object[] objArr = {Integer.valueOf(arrayList.size())};
                int i16 = uk.b.f373543a;
                m2.j("MicroMsg.Mix.AudioMixPlayer", "do stop paused audio size:%d", objArr);
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    r((String) it5.next());
                }
            }
        }
        Object[] objArr2 = {Integer.valueOf(iE), Integer.valueOf(iD), Boolean.valueOf(bVar.f439338z)};
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixPlayer", "playingCount:%d, duration:%d, supportMixPlay:%b", objArr2);
    }

    public long c() {
        long jC;
        lk.j jVarA = lk.j.a();
        synchronized (jVarA.f298526c) {
            Iterator it = jVarA.f298524a.iterator();
            jC = 0;
            while (it.hasNext()) {
                kk.d dVar = (kk.d) jVarA.f298525b.get((String) it.next());
                if (dVar != null && dVar.f290806b && !dVar.f290813i) {
                    jC += dVar.c();
                }
            }
        }
        return jC;
    }

    public boolean d(String str) {
        yt0.b bVarC = this.f346676a.c(str);
        if (bVarC == null) {
            return false;
        }
        HashMap map = this.f346678c;
        if (map.containsKey(bVarC.f439315c)) {
            return ((Boolean) map.get(bVarC.f439315c)).booleanValue();
        }
        boolean zD = lk.j.a().d(bVarC.f439315c);
        if (zD) {
            map.put(bVarC.f439315c, Boolean.valueOf(zD));
        }
        return zD;
    }

    public boolean e(String str) {
        HashMap map = this.f346678c;
        if (map.containsKey(str)) {
            return ((Boolean) map.get(str)).booleanValue();
        }
        boolean zD = lk.j.a().d(str);
        if (zD) {
            map.put(str, Boolean.valueOf(zD));
        }
        return zD;
    }

    public boolean f(String str) {
        return this.f346676a.f346701m.containsKey(str);
    }

    public boolean g(String str) {
        i iVar;
        h hVar = this.f346676a;
        return hVar.f346704p.containsKey(str) && (iVar = (i) hVar.f346704p.get(str)) != null && iVar.a(2);
    }

    public boolean h(String str) {
        return this.f346676a.j(str);
    }

    public boolean i(String str) {
        i iVar;
        h hVar = this.f346676a;
        return hVar.f346704p.containsKey(str) && (iVar = (i) hVar.f346704p.get(str)) != null && iVar.a(7);
    }

    public boolean j(String str) {
        i iVar;
        h hVar = this.f346676a;
        return hVar.f346704p.containsKey(str) && (iVar = (i) hVar.f346704p.get(str)) != null && iVar.a(9);
    }

    public boolean k(String str) {
        h hVar = this.f346676a;
        if (hVar.f346703o.containsKey(str)) {
            return ((Boolean) hVar.f346703o.get(str)).booleanValue();
        }
        return false;
    }

    public void l() {
        ok.b bVar = this.f346677b;
        bVar.getClass();
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecodeMgr", "pauseAllOnBackground", null);
        ArrayList arrayList = new ArrayList();
        synchronized (bVar.f320282f) {
            arrayList.addAll(bVar.f320281e);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ok.c cVar = (ok.c) bVar.f320278b.get((String) it.next());
            if (cVar != null && !cVar.f320284h) {
                p pVar = cVar.f320285i;
                if (!(pVar == null) && pVar != null && !((ok.d) pVar).h()) {
                    pVar.d();
                }
            }
        }
        h hVar = this.f346676a;
        hVar.getClass();
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "pauseAllOnBackground", null);
        qk.b bVar2 = hVar.f346697i;
        bVar2.getClass();
        m2.j("MicroMsg.Mix.AudioMixController", "pauseMix", null);
        bVar2.f337705d.set(true);
        int i18 = bVar2.f337723v;
        if (i18 > 0) {
            long j16 = bVar2.f337724w / i18;
            bVar2.f337722u = j16;
            m2.j("MicroMsg.Mix.AudioMixController", "mixAverageTime:%d", Long.valueOf(j16));
        }
        bVar2.f337723v = 0;
        bVar2.f337724w = 0L;
        hVar.f346690b.set(false);
        hVar.f346692d.set(true);
        hVar.f346691c.set(false);
        hVar.p();
        synchronized (hVar) {
            Thread thread = hVar.f346696h;
            if (thread != null) {
                m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "stop playback thread id:%d", Long.valueOf(thread.getId()));
                hVar.f346696h = null;
            }
        }
        nk.h hVar2 = this.f346679d;
        hVar2.getClass();
        if (nk.h.f312444d == 0) {
            nk.h.f312444d = 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - nk.h.f312444d <= nk.h.f312443c.longValue()) {
            m2.e("MicroMsg.Mix.AudioScanConvertCacheController", "startClean the last clean time is in AUDIO_MIX_NO_SCAN_TIME time", null);
        } else {
            nk.h.f312444d = jCurrentTimeMillis;
            m2.j("MicroMsg.Mix.AudioScanConvertCacheController", "start scan audio mix convert file", null);
            m.b(new nk.g(hVar2, "clean audio mix convert cache", 5));
        }
        lk.j jVarA = lk.j.a();
        synchronized (jVarA.f298526c) {
            Iterator it5 = jVarA.f298524a.iterator();
            while (it5.hasNext()) {
                kk.d dVar = (kk.d) jVarA.f298525b.get((String) it5.next());
                if (dVar != null && dVar.f290806b && dVar.f290813i) {
                    synchronized (dVar) {
                        if (dVar.f290814j != null) {
                            int i19 = uk.b.f373543a;
                            m2.j("MicroMsg.Mix.PcmBufferProvider", "closeCacheFileWithNoDiscard success", null);
                            dVar.f290814j.a();
                            dVar.f290814j = null;
                        }
                    }
                }
            }
        }
        lk.e eVarC = lk.e.c();
        eVarC.getClass();
        int i26 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioCachePathMgr", "saveData", null);
        mk.d dVar2 = new mk.d(new lk.c(eVarC), "saveData", 5);
        m.a();
        m.b(dVar2);
    }

    public void m(yt0.b bVar) {
        mk.e bVar2;
        i iVar;
        this.f346681f = bVar.f439326n;
        Object[] objArr = {bVar.f439313a};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixPlayer", "preparePlay:%s", objArr);
        lk.e eVarC = lk.e.c();
        String str = this.f346681f;
        if (!TextUtils.isEmpty(eVarC.f298505b) && !str.equals(eVarC.f298505b)) {
            m2.j("MicroMsg.Mix.AudioCachePathMgr", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
            String str2 = eVarC.f298505b;
            eVarC.f298505b = str;
            bVar2 = new lk.a(eVarC, str2, str);
        } else if (TextUtils.isEmpty(eVarC.f298505b)) {
            eVarC.f298505b = str;
            m2.j("MicroMsg.Mix.AudioCachePathMgr", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
            bVar2 = new lk.b(eVarC, str);
        } else {
            bVar2 = null;
        }
        if (bVar2 != null) {
            mk.d dVar = new mk.d(bVar2, "init cache path", 5);
            m.a();
            m.b(dVar);
        }
        if (e(bVar.f439315c) && bVar.f439319g) {
            b(bVar);
        }
        h hVar = this.f346676a;
        hVar.getClass();
        m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "preparePlay", null);
        boolean z16 = bVar.A;
        if (z16 || !bVar.f439319g) {
            if (z16) {
                synchronized (hVar.f346695g) {
                    if (hVar.f346704p.containsKey(bVar.f439313a) && (iVar = (i) hVar.f346704p.get(bVar.f439313a)) != null && iVar.a(4)) {
                        hVar.f346704p.remove(bVar.f439313a);
                    }
                }
            }
        } else if (hVar.f346690b.get()) {
            hVar.n();
        } else {
            hVar.i();
        }
        hVar.f346701m.put(bVar.f439313a, bVar);
        synchronized (hVar.f346695g) {
            hVar.f346706r.put(bVar.f439313a, Boolean.FALSE);
        }
        hVar.f346697i.l(bVar.f439313a);
        qk.b bVar3 = hVar.f346697i;
        bVar3.getClass();
        m2.j("MicroMsg.Mix.AudioMixController", "prepareMix", null);
        bVar3.f337704c.set(false);
        bVar3.f337705d.set(false);
        if (bVar3.f337709h == null) {
            Thread thread = new Thread(bVar3.f337725x, "audio_mix_controller");
            bVar3.f337709h = thread;
            thread.start();
        }
        synchronized (bVar3.f337708g) {
            try {
                bVar3.f337708g.notify();
            } catch (Exception e16) {
                int i17 = uk.b.f373543a;
                m2.n("MicroMsg.Mix.AudioMixController", e16, "notifyMix", new Object[0]);
            }
        }
        this.f346677b.d(bVar);
    }

    public void n(String str) {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixPlayer", "remove audioId:%s", str);
        h hVar = this.f346676a;
        hVar.f346701m.remove(str);
        hVar.f346702n.remove(str);
        hVar.f346703o.remove(str);
        synchronized (hVar.f346695g) {
            hVar.f346704p.remove(str);
            hVar.f346706r.remove(str);
        }
        hVar.f346705q.remove(str);
        ok.b bVar = this.f346677b;
        if (bVar.f320278b.containsKey(str) && bVar.f320281e.contains(str)) {
            bVar.g(str);
        }
        bVar.f320279c.remove(str);
        synchronized (bVar.f320282f) {
            bVar.f320281e.remove(str);
        }
    }

    public void o(String str) {
        Object[] objArr = {str, Integer.valueOf(this.f346676a.h(str))};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixPlayer", "resume audioId:%s, audio state:%d", objArr);
        b(this.f346676a.c(str));
        h hVar = this.f346676a;
        hVar.f346692d.set(false);
        hVar.f346691c.set(false);
        hVar.p();
        hVar.n();
        synchronized (hVar.f346695g) {
            hVar.f346706r.put(str, Boolean.FALSE);
        }
        hVar.f346697i.l(str);
        hVar.f346702n.remove(str);
        hVar.f346703o.put(str, Boolean.TRUE);
        if (hVar.f346708t.c(str) && hVar.f346708t.b(str)) {
            hVar.l(1, str);
        }
        ok.b bVar = this.f346677b;
        bVar.getClass();
        m2.j("MicroMsg.Mix.AudioDecodeMgr", "startDecode audioId:%s", str);
        bVar.a(str, false, false);
    }

    public void p(yt0.b bVar) {
        h hVar = this.f346676a;
        hVar.f346701m.put(bVar.f439313a, bVar);
        if (hVar.g() == 1) {
            String str = bVar.f439313a;
            if ((hVar.f346701m.containsKey(str) ? ((yt0.b) hVar.f346701m.get(str)).f439338z : false) && hVar.j(bVar.f439313a)) {
                float f16 = (float) bVar.f439324l;
                hVar.o(f16, f16);
                Object[] objArr = {Double.valueOf(bVar.f439324l)};
                int i16 = uk.b.f373543a;
                m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "setPlayParam setVolume:%f", objArr);
            }
        }
        this.f346677b.f320279c.put(bVar.f439313a, bVar);
    }

    public void q(boolean z16) {
        ok.b bVar = this.f346677b;
        synchronized (bVar.f320282f) {
            Iterator it = bVar.f320281e.iterator();
            while (it.hasNext()) {
                yt0.b bVar2 = (yt0.b) bVar.f320279c.get((String) it.next());
                if (bVar2 != null) {
                    if (z16) {
                        bVar2.f439338z = z16;
                    } else {
                        h hVar = bVar.f320277a;
                        if (hVar != null) {
                            int iD = hVar.d(bVar2.f439313a);
                            int iE = hVar.e();
                            if (iD <= 2000) {
                                bVar2.f439338z = false;
                            }
                            if (iD < 5000 && iE <= 5) {
                                bVar2.f439338z = false;
                            } else {
                                bVar2.f439338z = true;
                            }
                            if (bVar2.f439315c.contains("scale_intro")) {
                                bVar2.f439338z = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public void r(String str) {
        Object[] objArr = {str, Integer.valueOf(this.f346676a.h(str))};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixPlayer", "stop audioId:%s, audio state:%d", objArr);
        h hVar = this.f346676a;
        qk.b bVar = hVar.f346697i;
        bVar.f337707f.put(str, Boolean.TRUE);
        bVar.j(str);
        if (bVar.f337710i.isEmpty()) {
            m2.j("MicroMsg.Mix.AudioMixController", "stopMix isMute", null);
            bVar.f337706e.set(true);
            bVar.f337703b.o(0.0f, 0.0f);
        } else {
            bVar.f337706e.set(false);
        }
        synchronized (hVar.f346695g) {
            hVar.f346706r.remove(str);
        }
        hVar.f346702n.remove(str);
        hVar.f346703o.put(str, Boolean.FALSE);
        if (hVar.f346708t.c(str)) {
            hVar.l(3, str);
        }
        this.f346677b.g(str);
    }

    public void s(yt0.b bVar) {
        ok.c cVar;
        p pVar;
        h hVar = this.f346676a;
        if (hVar.f346701m.containsKey(bVar.f439313a)) {
            hVar.f346701m.put(bVar.f439313a, bVar);
            if (hVar.g() == 1) {
                String str = bVar.f439313a;
                if ((hVar.f346701m.containsKey(str) ? ((yt0.b) hVar.f346701m.get(str)).f439338z : false) && hVar.j(bVar.f439313a)) {
                    float f16 = (float) bVar.f439324l;
                    hVar.o(f16, f16);
                    Object[] objArr = {Double.valueOf(bVar.f439324l)};
                    int i16 = uk.b.f373543a;
                    m2.j("MicroMsg.Mix.AudioMixPlayerImpl", "update setVolume:%f", objArr);
                }
            }
        }
        ok.b bVar2 = this.f346677b;
        HashMap map = bVar2.f320279c;
        if (map.containsKey(bVar.f439313a)) {
            map.put(bVar.f439313a, bVar);
            if (bVar2.c(bVar.f439313a) || (cVar = (ok.c) bVar2.f320278b.get(bVar.f439313a)) == null || (pVar = cVar.f320285i) == null) {
                return;
            }
            AtomicInteger atomicInteger = ((ok.d) pVar).f320294i;
            if (atomicInteger.get() == 8 || atomicInteger.get() == 7) {
                return;
            }
            float f17 = (float) bVar.f439324l;
            pVar.c(f17, f17);
        }
    }
}
