package ok;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final rk.h f320277a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f320278b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f320279c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final List f320280d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f320281e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final Object f320282f = new Object();

    public b(rk.h hVar) {
        this.f320277a = hVar;
        lk.j jVarA = lk.j.a();
        synchronized (jVarA.f298526c) {
            Iterator it = jVarA.f298524a.iterator();
            while (it.hasNext()) {
                kk.d dVar = (kk.d) jVarA.f298525b.get((String) it.next());
                if (dVar != null) {
                    dVar.h();
                }
            }
            jVarA.f298524a.clear();
            jVarA.f298525b.clear();
        }
    }

    public final boolean a(String str, boolean z16, boolean z17) {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecodeMgr", "doDecodeAudio", null);
        if (this.f320277a == null) {
            m2.e("MicroMsg.Mix.AudioDecodeMgr", "mPlayer is null!", null);
            return false;
        }
        yt0.b bVar = (yt0.b) this.f320279c.get(str);
        if (bVar == null) {
            m2.e("MicroMsg.Mix.AudioDecodeMgr", "param for id %s is not exist!", str);
            return false;
        }
        c cVar = (c) this.f320278b.get(str);
        if (cVar != null) {
            if (cVar.f320284h && !this.f320277a.f346697i.e() && !this.f320277a.f346697i.c(str)) {
                m2.j("MicroMsg.Mix.AudioDecodeMgr", "task is end, but not to play end", null);
                return true;
            }
            if (cVar.f320284h) {
                m2.j("MicroMsg.Mix.AudioDecodeMgr", "task is end, reset source and decoder to run", null);
                cVar.f320284h = false;
                cVar.f320285i = j.a(this.f320277a, new tk.a(bVar), 1, z17);
                cVar.f320325f = System.currentTimeMillis();
                m.b(cVar);
                return true;
            }
            p pVar = cVar.f320285i;
            if (pVar == null || !z16) {
                if (pVar != null) {
                    d dVar = (d) pVar;
                    if (dVar.h() && !dVar.i()) {
                        m2.j("MicroMsg.Mix.AudioDecodeMgr", "resume decoder to run", null);
                        m2.j("MicroMsg.Mix.AudioDecoderBase", "resume", null);
                        dVar.p(4);
                        synchronized (dVar.f320305t) {
                            if (dVar.h()) {
                                dVar.f320295j.set(false);
                                try {
                                    dVar.f320305t.notify();
                                } catch (Exception e16) {
                                    m2.n("MicroMsg.Mix.AudioDecoderBase", e16, "resume", new Object[0]);
                                }
                            }
                        }
                        return true;
                    }
                }
                if (pVar != null && ((d) pVar).i()) {
                    m2.j("MicroMsg.Mix.AudioDecodeMgr", "decoder to stop, reset task run", null);
                    cVar.f320284h = false;
                    cVar.f320285i = j.a(this.f320277a, new tk.a(bVar), 1, z17);
                    cVar.f320325f = System.currentTimeMillis();
                    m.b(cVar);
                    return true;
                }
                if (pVar != null) {
                    m2.j("MicroMsg.Mix.AudioDecodeMgr", "task is run and playing audio", null);
                    return true;
                }
            } else {
                m2.j("MicroMsg.Mix.AudioDecodeMgr", "force decode to stop and create new task to run", null);
                ((d) pVar).w();
            }
        }
        m2.j("MicroMsg.Mix.AudioDecodeMgr", "task is not exist, create new task to run", null);
        p pVarA = j.a(this.f320277a, new tk.a(bVar), 1, z17);
        c cVar2 = new c(new a(this), str, 5);
        cVar2.f320285i = pVarA;
        cVar2.f320325f = System.currentTimeMillis();
        m.b(cVar2);
        this.f320278b.put(str, cVar2);
        synchronized (this.f320282f) {
            if (!this.f320281e.contains(str)) {
                this.f320281e.add(str);
            }
        }
        return true;
    }

    public boolean b(String str) {
        c cVar = (c) this.f320278b.get(str);
        if (cVar == null || !cVar.f320284h) {
            return false;
        }
        rk.h hVar = this.f320277a;
        if (hVar.f346697i.e() || hVar.f346697i.c(str)) {
            return false;
        }
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecodeMgr", "task is end, but not to play end", null);
        return true;
    }

    public boolean c(String str) {
        c cVar = (c) this.f320278b.get(str);
        if (cVar == null || cVar.f320284h) {
            return true;
        }
        return cVar.f320285i == null;
    }

    public void d(yt0.b bVar) {
        boolean z16;
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecodeMgr", "prepareDecode", null);
        if (bVar == null) {
            m2.e("MicroMsg.Mix.AudioDecodeMgr", "param is null", null);
            return;
        }
        if (TextUtils.isEmpty(bVar.f439313a)) {
            m2.j("MicroMsg.Mix.AudioDecodeMgr", "audioId is empty!", null);
            return;
        }
        if (this.f320281e.contains(bVar.f439313a)) {
            if (((yt0.b) this.f320279c.get(bVar.f439313a)).a(bVar)) {
                m2.j("MicroMsg.Mix.AudioDecodeMgr", "is same param", null);
                z16 = false;
            } else {
                m2.j("MicroMsg.Mix.AudioDecodeMgr", "force to decode", null);
                z16 = true;
            }
            this.f320279c.put(bVar.f439313a, bVar);
        } else {
            synchronized (this.f320282f) {
                this.f320281e.add(bVar.f439313a);
            }
            this.f320279c.put(bVar.f439313a, bVar);
            z16 = false;
        }
        m2.j("MicroMsg.Mix.AudioDecodeMgr", "ids:%d, id2ParamMap:%d", Integer.valueOf(this.f320281e.size()), Integer.valueOf(this.f320279c.size()));
        if (bVar.A) {
            boolean zA = a(bVar.f439313a, z16, true);
            synchronized (this.f320282f) {
                if (zA) {
                    if (!((ArrayList) this.f320280d).contains(bVar.f439315c)) {
                        ((ArrayList) this.f320280d).add(bVar.f439315c);
                    }
                }
            }
            return;
        }
        if (bVar.f439319g) {
            a(bVar.f439313a, z16, false);
            return;
        }
        boolean zA2 = a(bVar.f439313a, z16, true);
        synchronized (this.f320282f) {
            if (zA2) {
                if (!((ArrayList) this.f320280d).contains(bVar.f439315c)) {
                    ((ArrayList) this.f320280d).add(bVar.f439315c);
                }
            }
        }
    }

    public boolean e(String str, int i16) {
        yt0.b bVar = (yt0.b) this.f320279c.get(str);
        if (bVar != null) {
            bVar.f439316d = i16;
            return true;
        }
        int i17 = uk.b.f373543a;
        m2.e("MicroMsg.Mix.AudioDecodeMgr", "param for id %s is not exist!", str);
        return false;
    }

    public boolean f(String str, int i16) {
        if (!e(str, i16)) {
            return false;
        }
        e(str, i16);
        c cVar = (c) this.f320278b.get(str);
        if (cVar == null) {
            int i17 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioDecodeMgr", "task is not exist", null);
            return false;
        }
        if (cVar.f320284h) {
            int i18 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioDecodeMgr", "task is execute end!", null);
            return false;
        }
        p pVar = cVar.f320285i;
        if (pVar == null) {
            int i19 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioDecodeMgr", "task is isDetach!", null);
            return false;
        }
        if (pVar != null) {
            pVar.a(i16);
        }
        return true;
    }

    public void g(String str) {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecodeMgr", "stopDecode audioId:%s", str);
        HashMap map = this.f320278b;
        c cVar = (c) map.get(str);
        if (cVar == null) {
            m2.e("MicroMsg.Mix.AudioDecodeMgr", "task is not exist", null);
            return;
        }
        if (cVar.f320284h) {
            m2.e("MicroMsg.Mix.AudioDecodeMgr", "task is execute end!", null);
            return;
        }
        p pVar = cVar.f320285i;
        if (pVar != null) {
            ((d) pVar).w();
            cVar.f320285i = null;
            map.remove(str);
        }
    }
}
