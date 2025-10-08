package lv0;

import android.content.ContentValues;
import com.tencent.mm.autogen.events.OplogServiceResultEvent;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.xn;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import s53.f0;
import s53.g0;
import s53.i0;
import wq4.gp4;
import wq4.lq4;
import wq4.nq4;
import wq4.oq4;

/* loaded from: classes7.dex */
public class b0 implements j1, g0 {

    /* renamed from: g */
    public r f300815g;

    /* renamed from: h */
    public final HashMap f300816h;

    /* renamed from: d */
    public boolean f300812d = false;

    /* renamed from: e */
    public final rj.j f300813e = new mn0.i(200);

    /* renamed from: f */
    public final rj.j f300814f = new mn0.i(200);

    /* renamed from: i */
    public long f300817i = 0;

    /* renamed from: m */
    public final e4 f300818m = new e4(rg0.j1.e().a(), (d4) new w(this), false);

    public b0(w wVar) {
        this.f300816h = new HashMap();
        this.f300816h = new HashMap();
    }

    public void b(int i16, f0 f0Var) {
        HashMap map = this.f300816h;
        HashSet hashSet = (HashSet) map.get(Integer.valueOf(i16));
        if (hashSet == null) {
            hashSet = new HashSet();
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null && ((f0) weakReference.get()).equals(f0Var)) {
                return;
            }
        }
        hashSet.add(new WeakReference(f0Var));
        map.put(Integer.valueOf(i16), hashSet);
    }

    public void f(i0 i0Var) {
        if (i0Var != null) {
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(i0Var.b());
            objArr[1] = Integer.valueOf(i0Var.a() == null ? -1 : i0Var.a().length);
            boolean z16 = x8.f182599a;
            objArr[2] = new c4();
            m2.j("MicroMsg.OplogService", "summeroplog dealWith option cmdId= %d, buf len:%d, stack=%s", objArr);
            i0Var.f351960c = System.currentTimeMillis();
            r rVarL = l();
            rVarL.getClass();
            i0Var.f351958a = -1;
            ContentValues contentValues = new ContentValues();
            if ((i0Var.f351958a & 2) != 0) {
                contentValues.put("inserTime", Long.valueOf(i0Var.f351960c));
            }
            if ((i0Var.f351958a & 4) != 0) {
                contentValues.put("cmdId", Integer.valueOf(i0Var.b()));
            }
            if ((i0Var.f351958a & 8) != 0) {
                contentValues.put("buffer", i0Var.a());
            }
            if ((i0Var.f351958a & 16) != 0) {
                contentValues.put("reserved1", Integer.valueOf(i0Var.f351963f));
            }
            if ((i0Var.f351958a & 32) != 0) {
                contentValues.put("reserved2", Long.valueOf(i0Var.f351964g));
            }
            if ((i0Var.f351958a & 64) != 0) {
                contentValues.put("reserved3", i0Var.f351965h);
            }
            if ((i0Var.f351958a & 128) != 0) {
                contentValues.put("reserved4", i0Var.f351966i);
            }
            int iY = (int) rVarL.f300843d.y("oplog2", gl.d4.COL_ID, contentValues, false);
            if (iY > 0) {
                i0Var.f351959b = iY;
            }
        } else {
            m2.j("MicroMsg.OplogService", "summeroplog dealWith option null", null);
        }
        this.f300818m.c(0L, 0L);
    }

    public r l() {
        if (this.f300815g == null && rg0.j1.a()) {
            synchronized (r.class) {
                if (this.f300815g == null) {
                    this.f300815g = new r(rg0.j1.u().f345459f);
                }
            }
        }
        return this.f300815g;
    }

    public final void n(int i16, int i17, String str, String str2) {
        HashSet hashSet = (HashSet) this.f300816h.get(Integer.valueOf(i16));
        if (hashSet == null) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null) {
                linkedList.add((f0) weakReference.get());
            }
        }
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            ((f0) it5.next()).a(i17, str, str2);
        }
        linkedList.clear();
    }

    public void o(int i16, f0 f0Var) {
        HashMap map = this.f300816h;
        HashSet hashSet = (HashSet) map.get(Integer.valueOf(i16));
        if (hashSet == null) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null && ((f0) weakReference.get()).equals(f0Var)) {
                hashSet.remove(weakReference);
                return;
            }
        }
        if (hashSet.size() == 0) {
            map.remove(Integer.valueOf(i16));
        } else {
            map.put(Integer.valueOf(i16), hashSet);
        }
    }

    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j jVar;
        g gVar;
        oq4 oq4Var;
        LinkedList linkedList;
        m2.j("MicroMsg.OplogService", "oplog onsceneEnd errType:%d,errCode:%d,errMsg:%s, sceneType %d", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        if (n1Var.getType() == 806) {
            gp4 gp4Var = (gp4) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
            i0 i0Var = ((ox0.c0) n1Var).f322835g;
            if (i16 == 0 || i17 == 0) {
                if (n1Var instanceof ox0.c0) {
                    int i18 = gp4Var.getBaseResponse() != null ? gp4Var.getBaseResponse().f403044d : 0;
                    OplogServiceResultEvent oplogServiceResultEvent = new OplogServiceResultEvent();
                    oplogServiceResultEvent.f51950g.f214588a = i18;
                    oplogServiceResultEvent.e();
                    n(i0Var.b(), i18, "", "");
                    m2.j("MicroMsg.OplogService", "openim op success, type:%d id %d", Integer.valueOf(i0Var.f351963f), Integer.valueOf(i0Var.b()));
                    l().e0(i0Var);
                    this.f300812d = false;
                    e4 e4Var = this.f300818m;
                    long j16 = ((on0.f) this.f300813e).size() > 0 ? 500L : 0L;
                    e4Var.c(j16, j16);
                    return;
                }
                return;
            }
            String strG = (gp4Var == null || gp4Var.getBaseResponse() == null) ? "" : yy0.j1.g(gp4Var.getBaseResponse().f403045e);
            if (!x8.K0(strG)) {
                str = strG;
            }
            int iB = i0Var.b();
            n(i0Var.b(), -1, "", str);
            this.f300812d = false;
            rj.j jVar2 = this.f300814f;
            Integer num = (Integer) ((on0.f) jVar2).i(Integer.valueOf(iB));
            if (num == null) {
                ((on0.f) jVar2).j(Integer.valueOf(iB), 1);
                return;
            } else if (num.intValue() < 2) {
                ((on0.f) jVar2).j(Integer.valueOf(iB), Integer.valueOf(num.intValue() + 1));
                return;
            } else {
                l().e0(i0Var);
                return;
            }
        }
        if (n1Var.getType() != 681) {
            return;
        }
        if (i16 != 0 || i17 != 0 || (gVar = (jVar = (j) n1Var).f300838e) == null) {
            m2.e("MicroMsg.OplogService", "summeroplog tryStartNetscene onSceneEnd errType:%d, errCode:%d, rr:%s not retry", Integer.valueOf(i16), Integer.valueOf(i17), ((j) n1Var).f300838e.toString());
            this.f300812d = false;
            return;
        }
        nq4 nq4Var = gVar.f300834b.f300836a;
        int i19 = nq4Var.f405926d;
        if (i19 != 0 || (oq4Var = nq4Var.f405927e) == null || (linkedList = oq4Var.f406740e) == null) {
            m2.e("MicroMsg.OplogService", "summeroplog tryStartNetscene onSceneEnd Ret:%d  not ok and no retry.", Integer.valueOf(i19));
            this.f300812d = false;
            return;
        }
        if (oq4Var != null && linkedList.size() != 0) {
            OplogServiceResultEvent oplogServiceResultEvent2 = new OplogServiceResultEvent();
            int iIntValue = ((Integer) nq4Var.f405927e.f406740e.getLast()).intValue();
            xn xnVar = oplogServiceResultEvent2.f51950g;
            xnVar.f214588a = iIntValue;
            LinkedList linkedList2 = nq4Var.f405927e.f406741f;
            xnVar.f214589b = linkedList2.isEmpty() ? "" : ((lq4) linkedList2.getLast()).f404324e;
            xnVar.f214590c = linkedList2.isEmpty() ? "" : ((lq4) linkedList2.getLast()).f404323d;
            if (x8.K0(xnVar.f214589b) && x8.K0(xnVar.f214590c)) {
                for (int size = linkedList2.size() - 1; size >= 0; size--) {
                    xnVar.f214589b = ((lq4) linkedList2.get(size)).f404324e;
                    xnVar.f214590c = ((lq4) linkedList2.get(size)).f404323d;
                    if (!x8.K0(xnVar.f214589b) || !x8.K0(xnVar.f214590c)) {
                        break;
                    }
                }
            }
            oplogServiceResultEvent2.e();
        }
        List list = jVar.f300839f;
        oq4 oq4Var2 = nq4Var.f405927e;
        new z(this, this, list, oq4Var2.f406740e, oq4Var2.f406741f).c(50L, 50L);
    }

    public void p(i0 i0Var) {
        rg0.j1.i();
        long jB = rg0.j1.u().f345459f.b(Thread.currentThread().getId());
        l().e0(i0Var);
        rg0.j1.i();
        rg0.j1.u().f345459f.h(jB);
    }
}
