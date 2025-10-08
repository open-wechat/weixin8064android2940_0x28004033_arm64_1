package x94;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mh4.o1;
import wq4.de5;
import wq4.ja6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class a1 {

    /* renamed from: b */
    public b f421614b;

    /* renamed from: c */
    public int f421615c;

    /* renamed from: e */
    public ma6 f421617e;

    /* renamed from: f */
    public j94.d f421618f;

    /* renamed from: d */
    public int f421616d = 2;

    /* renamed from: g */
    public final List f421619g = new ArrayList();

    /* renamed from: a */
    public final Map f421613a = new HashMap();

    public void a() {
        if (this.f421618f == null || this.f421617e == null) {
            return;
        }
        ((ArrayList) this.f421619g).add(this.f421617e.f404806h + "#" + (this.f421618f.f278703d / 1000));
    }

    public void b() {
        int i16 = this.f421615c - 1;
        this.f421615c = i16;
        m2.j("MicroMSsg.TopStory.TopStoryVideoReportMgr", "onUIDestroy %d", Integer.valueOf(i16));
        if (this.f421615c <= 0) {
            c();
            this.f421614b = null;
        }
    }

    public void c() {
        HashSet hashSet;
        HashSet hashSet2 = new HashSet();
        for (j94.e eVar : ((HashMap) this.f421613a).values()) {
            if (!eVar.f278726d) {
                hashSet2.add(eVar);
                eVar.f278726d = true;
            }
        }
        if (this.f421614b != null) {
            g94.t tVarDa = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).da();
            ja6 ja6VarV0 = this.f421614b.v0();
            tVarDa.getClass();
            if (hashSet2.size() == 0) {
                return;
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) tVarDa.f236898b;
            g94.s sVar = (g94.s) concurrentHashMap.get(Long.valueOf(ja6VarV0.f402223h));
            q3 q3Var = tVarDa.f236897a;
            if (sVar != null && q3Var.hasMessages(0)) {
                HashSet hashSet3 = sVar.f236894d;
                m2.j("MicroMsg.TopStory.TopStoryReporterImpl", "reportExposeVideoInfo hit cached task %d add %d", Integer.valueOf(hashSet3.size()), Integer.valueOf(hashSet2.size()));
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    hashSet3.add((j94.e) it.next());
                }
                return;
            }
            if (sVar != null) {
                m2.j("MicroMsg.TopStory.TopStoryReporterImpl", "reportExposeVideoInfo not report task: %s size: %d", sVar, Integer.valueOf(sVar.f236894d.size()));
            }
            g94.s sVar2 = new g94.s(tVarDa, null);
            m2.j("MicroMsg.TopStory.TopStoryReporterImpl", "reportExposeVideoInfo new task %d %s", Integer.valueOf(hashSet2.size()), sVar2);
            System.currentTimeMillis();
            Iterator it5 = hashSet2.iterator();
            while (true) {
                boolean zHasNext = it5.hasNext();
                hashSet = sVar2.f236894d;
                if (!zHasNext) {
                    break;
                } else {
                    hashSet.add((j94.e) it5.next());
                }
            }
            sVar2.f236895e = ja6VarV0;
            if (hashSet.size() > 0) {
                q3Var.removeMessages(0);
                q3Var.sendMessageDelayed(q3Var.obtainMessage(0, sVar2), 5000L);
                concurrentHashMap.put(Long.valueOf(ja6VarV0.f402223h), sVar2);
            }
        }
    }

    public void d(ma6 ma6Var) {
        e(ma6Var);
        ((j94.e) ((HashMap) this.f421613a).get(ma6Var.f404806h)).f278724b = true;
    }

    public void e(ma6 ma6Var) {
        if (ma6Var == null) {
            m2.j("MicroMSsg.TopStory.TopStoryVideoReportMgr", "setVideoInfoExpose null", null);
        }
        j94.e eVar = new j94.e(ma6Var);
        Map map = this.f421613a;
        if (((HashMap) map).containsKey(eVar.f278723a.f404806h)) {
            ((j94.e) ((HashMap) map).get(eVar.f278723a.f404806h)).f278723a = ma6Var;
        } else {
            ((HashMap) map).put(eVar.f278723a.f404806h, eVar);
            m2.j("MicroMSsg.TopStory.TopStoryVideoReportMgr", "setVideoInfoExpose %s", ma6Var);
        }
    }

    public void f(ma6 ma6Var, int i16, String str) {
        this.f421617e = ma6Var;
        j94.d dVar = new j94.d();
        this.f421618f = dVar;
        dVar.f278700a = System.currentTimeMillis();
        j94.d dVar2 = this.f421618f;
        dVar2.f278708i = 2L;
        dVar2.f278707h = this.f421616d;
        dVar2.f278720u = i16 + 1;
        ja6 ja6VarV0 = this.f421614b.v0();
        this.f421618f.f278719t = ja6VarV0.f402224i + "_" + ja6VarV0.f402225m + "_" + ja6VarV0.f402223h;
        if (this.f421614b.m1()) {
            this.f421618f.f278706g = 1L;
        }
        this.f421616d = 2;
        m2.j("MicroMSsg.TopStory.TopStoryVideoReportMgr", "startVideoPlay %s %s %s reportInfo: %d %d", str, ma6Var.f404806h, ma6Var.f404802d, Long.valueOf(this.f421618f.f278707h), Long.valueOf(this.f421618f.f278708i));
    }

    public void g(ja6 ja6Var) {
        a();
        g94.t tVarDa = ((g94.m) bv4.n0.c(g94.m.class)).da();
        ma6 ma6Var = this.f421617e;
        j94.d dVar = this.f421618f;
        tVarDa.getClass();
        m2.j("MicroMsg.TopStory.TopStoryReporterImpl", "stopVideoPlay: %s %s", ma6Var, dVar);
        if (ma6Var != null && dVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            dVar.f278701b = jCurrentTimeMillis;
            dVar.f278702c = jCurrentTimeMillis - dVar.f278700a;
            StringBuilder sb6 = new StringBuilder("ismediaplay=1&searchid=");
            sb6.append(ja6Var.f402225m);
            sb6.append("&scene=");
            sb6.append(ja6Var.f402224i);
            sb6.append("&businesstype=3&mediatype=2&rec_category=");
            sb6.append(ja6Var.f402223h);
            sb6.append("&docid=");
            sb6.append(ma6Var.G);
            sb6.append("&cdnsourcetype=");
            sb6.append(ma6Var.Q);
            try {
                sb6.append("&expand1=");
                sb6.append(eo.r0.b(ma6Var.f404820x, ProtocolPackage.ServerEncoding));
            } catch (Exception unused) {
            }
            sb6.append("&query=");
            try {
                sb6.append(eo.r0.b(ja6Var.f402226n, ProtocolPackage.ServerEncoding));
            } catch (Exception unused2) {
            }
            sb6.append("&title=");
            try {
                sb6.append(eo.r0.b(ma6Var.f404802d, ProtocolPackage.ServerEncoding));
            } catch (Exception unused3) {
            }
            sb6.append("&duration=");
            sb6.append(ma6Var.f404805g * 1000);
            sb6.append("&mediaid=");
            sb6.append(ma6Var.f404806h);
            sb6.append("&startplaytime=");
            sb6.append(dVar.f278700a);
            sb6.append("&endplaytime=");
            sb6.append(dVar.f278701b);
            sb6.append("&playtime=");
            sb6.append(dVar.f278702c);
            sb6.append("&lastplayms=");
            sb6.append(dVar.f278703d);
            sb6.append("&autoplay=");
            sb6.append(dVar.f278707h);
            sb6.append("&hasplayended=");
            sb6.append(dVar.f278704e);
            sb6.append("&hasquickplay=");
            sb6.append(dVar.f278705f);
            sb6.append("&hasfullscreen=");
            sb6.append(dVar.f278706g);
            sb6.append("&hitpreload=");
            sb6.append(dVar.f278708i);
            sb6.append("&firstloadtime=");
            sb6.append(dVar.f278711l);
            sb6.append("&downloadfinishtime=");
            sb6.append(dVar.f278712m);
            sb6.append("&firstmoovreadytime=");
            sb6.append(dVar.f278713n);
            sb6.append("&firstdataavailabletime=");
            sb6.append(dVar.f278716q);
            sb6.append("&filesize=");
            sb6.append(dVar.f278722w);
            if (dVar.f278721v != null) {
                sb6.append("&bitrate=");
                sb6.append(dVar.f278721v.f152631b);
                sb6.append("&audiobitrate=");
                sb6.append(dVar.f278721v.f152636g);
            }
            String string = sb6.toString();
            if (!x8.K0(string)) {
                de5 de5Var = new de5();
                de5Var.f397325t = string;
                m2.j("MicroMsg.TopStory.TopStoryReporterImpl", "build14436VideoPlayReportString %s", string);
                rg0.j1.d().g(new o1(de5Var));
            }
            com.tencent.mm.plugin.sight.base.b bVar = dVar.f278721v;
            String str = String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", Integer.valueOf(ja6Var.f402224i), ma6Var.f404806h, Long.valueOf(ma6Var.f404801J), "mp4", Integer.valueOf(ma6Var.f404805g), Integer.valueOf(bVar != null ? bVar.f152631b : 0), Long.valueOf(dVar.f278700a), Long.valueOf(dVar.f278701b), Long.valueOf(dVar.f278703d), Long.valueOf(dVar.f278702c), Long.valueOf(dVar.f278705f), Long.valueOf(dVar.f278706g), Long.valueOf(dVar.f278707h), Long.valueOf(dVar.f278708i), Long.valueOf(dVar.f278711l), Long.valueOf(dVar.f278712m), Long.valueOf(dVar.f278704e), Long.valueOf(dVar.f278713n), Long.valueOf(dVar.f278714o), Long.valueOf(dVar.f278716q), Long.valueOf(dVar.f278717r), dVar.f278719t, Long.valueOf(dVar.f278720u), com.tencent.mm.plugin.websearch.o1.b(), Long.valueOf(dVar.f278715p), Long.valueOf(dVar.f278718s), Long.valueOf(dVar.f278709j), Long.valueOf(dVar.f278710k), ja6Var.f402230r);
            m2.j("MicroMsg.TopStory.TopStoryReporterImpl", "stopVideoPlay 15414 %s", str);
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.kvStat(15414, str);
            if (dVar.f278711l > 0) {
                ArrayList arrayList = new ArrayList();
                IDKey iDKey = new IDKey();
                iDKey.SetID(845);
                iDKey.SetKey(0);
                iDKey.SetValue(dVar.f278711l);
                arrayList.add(iDKey);
                IDKey iDKey2 = new IDKey();
                iDKey2.SetID(845);
                iDKey2.SetKey(1);
                iDKey2.SetValue(1L);
                arrayList.add(iDKey2);
                fVar.b(arrayList, false);
            }
            if (dVar.f278702c > 0) {
                ArrayList arrayList2 = new ArrayList();
                IDKey iDKey3 = new IDKey();
                iDKey3.SetID(845);
                iDKey3.SetKey(2);
                iDKey3.SetValue(dVar.f278702c);
                arrayList2.add(iDKey3);
                IDKey iDKey4 = new IDKey();
                iDKey4.SetID(845);
                iDKey4.SetKey(3);
                iDKey4.SetValue(1L);
                arrayList2.add(iDKey4);
                fVar.b(arrayList2, false);
            }
            if (dVar.f278712m > 0) {
                ArrayList arrayList3 = new ArrayList();
                IDKey iDKey5 = new IDKey();
                iDKey5.SetID(845);
                iDKey5.SetKey(4);
                iDKey5.SetValue(dVar.f278712m);
                arrayList3.add(iDKey5);
                IDKey iDKey6 = new IDKey();
                iDKey6.SetID(845);
                iDKey6.SetKey(5);
                iDKey6.SetValue(1L);
                arrayList3.add(iDKey6);
                fVar.b(arrayList3, false);
            }
        }
        this.f421617e = null;
        this.f421618f = null;
    }
}
