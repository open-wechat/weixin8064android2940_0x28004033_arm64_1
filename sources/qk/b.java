package qk;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import lk.j;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: a */
    public g f337702a;

    /* renamed from: b */
    public final rk.h f337703b;

    /* renamed from: h */
    public Thread f337709h;

    /* renamed from: c */
    public final AtomicBoolean f337704c = new AtomicBoolean(false);

    /* renamed from: d */
    public final AtomicBoolean f337705d = new AtomicBoolean(false);

    /* renamed from: e */
    public final AtomicBoolean f337706e = new AtomicBoolean(false);

    /* renamed from: f */
    public volatile HashMap f337707f = new HashMap();

    /* renamed from: g */
    public final Object f337708g = new Object();

    /* renamed from: i */
    public volatile LinkedList f337710i = new LinkedList();

    /* renamed from: j */
    public volatile HashMap f337711j = new HashMap();

    /* renamed from: k */
    public volatile HashMap f337712k = new HashMap();

    /* renamed from: l */
    public volatile HashMap f337713l = new HashMap();

    /* renamed from: m */
    public volatile HashMap f337714m = new HashMap();

    /* renamed from: n */
    public final Object f337715n = new Object();

    /* renamed from: o */
    public final List f337716o = new ArrayList();

    /* renamed from: p */
    public volatile HashMap f337717p = new HashMap();

    /* renamed from: q */
    public volatile HashMap f337718q = new HashMap();

    /* renamed from: r */
    public volatile HashMap f337719r = new HashMap();

    /* renamed from: s */
    public volatile HashMap f337720s = new HashMap();

    /* renamed from: t */
    public volatile LinkedList f337721t = new LinkedList();

    /* renamed from: u */
    public long f337722u = 0;

    /* renamed from: v */
    public int f337723v = 0;

    /* renamed from: w */
    public long f337724w = 0;

    /* renamed from: x */
    public final Runnable f337725x = new a(this);

    public b(rk.h hVar) {
        this.f337703b = hVar;
    }

    public final ok.d a(String str) {
        WeakReference weakReference;
        if (!this.f337714m.containsKey(str) || (weakReference = (WeakReference) this.f337714m.get(str)) == null || weakReference.get() == null) {
            return null;
        }
        return (ok.d) weakReference.get();
    }

    public long b(String str) {
        synchronized (this.f337715n) {
            if (!this.f337720s.containsKey(str)) {
                return -1L;
            }
            Long l16 = (Long) this.f337720s.get(str);
            if (l16 == null) {
                return -1L;
            }
            return l16.longValue();
        }
    }

    public boolean c(String str) {
        if (!this.f337710i.contains(str)) {
            return true;
        }
        List list = (List) this.f337712k.get(str);
        if (list != null && list.size() != 0) {
            return false;
        }
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixController", "queue size is 0", null);
        return true;
    }

    public boolean d(String str) {
        synchronized (this.f337715n) {
            if (!this.f337713l.containsKey(str)) {
                return false;
            }
            return ((Boolean) this.f337713l.get(str)).booleanValue();
        }
    }

    public boolean e() {
        return this.f337704c.get();
    }

    public void f() {
        try {
            this.f337715n.notifyAll();
        } catch (Exception e16) {
            int i16 = uk.b.f373543a;
            m2.n("MicroMsg.Mix.AudioMixController", e16, "notifySyncPcmData", new Object[0]);
        }
    }

    public void g(String str) {
        synchronized (this.f337715n) {
            if (this.f337713l.containsKey(str)) {
                this.f337713l.put(str, Boolean.TRUE);
            } else {
                int i16 = uk.b.f373543a;
                m2.e("MicroMsg.Mix.AudioMixController", "The audio of the id is remove", null);
            }
        }
    }

    public List h() {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f337715n) {
            arrayList.addAll(this.f337710i);
        }
        int i16 = 0;
        while (true) {
            kk.e eVar = null;
            if (i16 >= arrayList.size()) {
                break;
            }
            String str = (String) arrayList.get(i16);
            if (!d(str)) {
                List list = (List) this.f337712k.get(str);
                if (list == null || list.size() == 0) {
                    synchronized (this.f337715n) {
                        z16 = this.f337717p.containsKey(str) && ((Boolean) this.f337717p.get(str)).booleanValue();
                    }
                    if (z16) {
                        synchronized (this.f337715n) {
                            this.f337717p.put(str, Boolean.FALSE);
                        }
                        rk.h hVar = this.f337703b;
                        hVar.l(5, str);
                        yt0.b bVarC = hVar.c(str);
                        if (bVarC != null) {
                            bVarC.f439318f = (int) b(str);
                        }
                        j(str);
                    } else {
                        continue;
                    }
                } else {
                    ok.d dVarA = a(str);
                    if (dVarA != null) {
                        dVarA.x(list.size());
                    }
                    Object obj = this.f337711j.get(str);
                    if (obj == null) {
                        continue;
                    } else {
                        synchronized (obj) {
                            int size = list.size();
                            if (size > 0) {
                                while (size > 0) {
                                    size--;
                                    eVar = (kk.e) list.remove(size);
                                    if (!this.f337719r.containsKey(str) || ((Integer) this.f337719r.get(str)).intValue() <= eVar.f290824e) {
                                        break;
                                    }
                                    if (eVar.f290826g) {
                                        lk.h.a().c(eVar);
                                    }
                                }
                                if (eVar != null) {
                                    this.f337720s.put(str, Long.valueOf(eVar.f290824e));
                                    yt0.b bVarC2 = this.f337703b.c(str);
                                    if (bVarC2 != null && bVarC2.f439324l == 0.0d && !eVar.f290826g) {
                                        kk.e eVarB = lk.h.a().b();
                                        if (eVarB != null) {
                                            if (eVarB.f290825f == null) {
                                                eVarB.f290825f = new byte[3536];
                                            }
                                            eVarB.a();
                                            ((ArrayList) this.f337716o).add(eVarB);
                                        } else {
                                            ((ArrayList) this.f337716o).add(eVar);
                                        }
                                    } else if (bVarC2 != null && bVarC2.f439324l == 0.0d && eVar.f290826g) {
                                        eVar.a();
                                        ((ArrayList) this.f337716o).add(eVar);
                                    } else {
                                        ((ArrayList) this.f337716o).add(eVar);
                                    }
                                    this.f337721t.add(str);
                                } else if (dVarA != null) {
                                    dVarA.x(list.size());
                                }
                            }
                        }
                    }
                }
            }
            i16++;
        }
        synchronized (this.f337715n) {
            if (((ArrayList) this.f337716o).size() == 0 && !e()) {
                try {
                    int i17 = uk.b.f373543a;
                    m2.j("MicroMsg.Mix.AudioMixController", "wait read data", null);
                    this.f337715n.wait();
                } catch (Exception e16) {
                    int i18 = uk.b.f373543a;
                    m2.n("MicroMsg.Mix.AudioMixController", e16, "readMixDataFromPcmTrack", new Object[0]);
                }
            }
        }
        return this.f337716o;
    }

    public final void i(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kk.e eVar = (kk.e) it.next();
            if (eVar != null && eVar.f290826g) {
                lk.h.a().c(eVar);
            }
        }
    }

    public void j(String str) {
        synchronized (this.f337715n) {
            if (this.f337710i.contains(str)) {
                this.f337710i.remove(str);
                Object obj = this.f337711j.get(str);
                List list = (List) this.f337712k.remove(str);
                if (obj != null) {
                    synchronized (obj) {
                        i(list);
                        list.clear();
                    }
                } else {
                    i(list);
                    list.clear();
                }
                this.f337711j.remove(str);
                this.f337713l.remove(str);
                this.f337717p.remove(str);
                this.f337718q.remove(str);
                if (this.f337705d.get()) {
                    f();
                }
                this.f337719r.remove(str);
                this.f337720s.remove(str);
            } else {
                int i16 = uk.b.f373543a;
                m2.e("MicroMsg.Mix.AudioMixController", "The audio of the id is remove", null);
            }
        }
    }

    public boolean k(String str, int i16, boolean z16) {
        kk.e eVar;
        if (!this.f337710i.contains(str)) {
            return false;
        }
        if (i16 < 0) {
            this.f337719r.remove(str);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i16 == 0) {
            this.f337719r.remove(str);
        } else {
            this.f337719r.put(str, Integer.valueOf(i16));
        }
        List list = (List) this.f337712k.get(str);
        if (list == null || list.size() == 0) {
            this.f337719r.remove(str);
            return false;
        }
        yt0.b bVarC = this.f337703b.c(str);
        if (bVarC == null) {
            this.f337719r.remove(str);
            return false;
        }
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixController", "seekTo begin", null);
        boolean zD = d(str);
        if (!zD) {
            g(str);
        }
        int size = list.size();
        kk.d dVarB = j.a().b(bVarC.f439315c);
        int iK = dVarB.k();
        int i18 = i16 / 20;
        int iB = (int) (b(str) / 20);
        Object obj = this.f337711j.get(str);
        if (obj == null) {
            this.f337719r.remove(str);
            return false;
        }
        ok.d dVarA = a(str);
        if (i18 > iB && i18 <= iK) {
            m2.e("MicroMsg.Mix.AudioMixController", "seekTo seekToPos > currentPos", null);
            int i19 = i18 - iB;
            synchronized (obj) {
                for (int i26 = 0; i26 < i19 && i26 < size; i26++) {
                    int size2 = list.size() - 1;
                    if (size2 >= 0 && (eVar = (kk.e) list.remove(size2)) != null && eVar.f290826g) {
                        lk.h.a().c(eVar);
                    }
                }
            }
            if (dVarA != null) {
                dVarA.x(list.size());
            }
        } else if (i18 < iB && iB <= iK && !z16) {
            m2.e("MicroMsg.Mix.AudioMixController", "seekTo seekToPos < currentPos, can't write queue", null);
            synchronized (obj) {
                i(list);
                list.clear();
            }
            if (dVarA != null) {
                dVarA.x(list.size());
            }
        } else if (i18 < iB && iB <= iK) {
            m2.e("MicroMsg.Mix.AudioMixController", "seekTo seekToPos < currentPos, can write queue", null);
            synchronized (obj) {
                while (iB > i18) {
                    kk.e eVarE = dVarB.e(iB);
                    if (eVarE != null) {
                        list.add(list.size(), eVarE);
                    }
                    iB--;
                }
            }
        }
        if (!zD) {
            m2.j("MicroMsg.Mix.AudioMixController", "is not Pause", null);
            synchronized (this.f337715n) {
                if (this.f337713l.containsKey(str)) {
                    this.f337713l.put(str, Boolean.FALSE);
                } else {
                    int i27 = uk.b.f373543a;
                    m2.e("MicroMsg.Mix.AudioMixController", "The audio of the id is remove", null);
                }
            }
            synchronized (this.f337715n) {
                f();
            }
        }
        m2.j("MicroMsg.Mix.AudioMixController", "seekTo end, time:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return true;
    }

    public void l(String str) {
        if (this.f337722u > 0) {
            this.f337722u = 0L;
        }
        synchronized (this.f337715n) {
            this.f337706e.set(false);
            HashMap map = this.f337707f;
            Boolean bool = Boolean.FALSE;
            map.put(str, bool);
            if (this.f337710i.contains(str)) {
                int i16 = uk.b.f373543a;
                m2.e("MicroMsg.Mix.AudioMixController", "The audio of the Id is mixing", null);
            } else {
                this.f337710i.add(str);
                this.f337712k.put(str, new ArrayList());
                this.f337711j.put(str, new Object());
                this.f337717p.put(str, bool);
            }
            this.f337713l.put(str, bool);
            this.f337718q.put(str, bool);
            if (this.f337705d.get()) {
                this.f337705d.set(false);
            } else {
                ((ArrayList) this.f337716o).size();
            }
            synchronized (this.f337708g) {
                try {
                    this.f337708g.notify();
                } catch (Exception e16) {
                    int i17 = uk.b.f373543a;
                    m2.n("MicroMsg.Mix.AudioMixController", e16, "notifyMix", new Object[0]);
                }
            }
            f();
        }
    }
}
