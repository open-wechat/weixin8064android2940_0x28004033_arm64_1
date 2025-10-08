package aw0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class n3 implements hb0.s0, bv4.m {

    /* renamed from: y */
    public static int f9830y;

    /* renamed from: d */
    public q3 f9831d;

    /* renamed from: e */
    public boolean f9832e;

    /* renamed from: f */
    public final e4 f9833f;

    /* renamed from: g */
    public final List f9834g = new ArrayList();

    /* renamed from: h */
    public final Queue f9835h = new LinkedList();

    /* renamed from: i */
    public final Queue f9836i = new LinkedList();

    /* renamed from: m */
    public final Queue f9837m = new LinkedList();

    /* renamed from: n */
    public final Queue f9838n = new LinkedList();

    /* renamed from: o */
    public final Map f9839o = new HashMap();

    /* renamed from: p */
    public boolean f9840p = false;

    /* renamed from: q */
    public boolean f9841q = false;

    /* renamed from: r */
    public boolean f9842r = false;

    /* renamed from: s */
    public int f9843s = 0;

    /* renamed from: t */
    public long f9844t = 0;

    /* renamed from: u */
    public p0 f9845u = null;

    /* renamed from: v */
    public u0 f9846v = null;

    /* renamed from: w */
    public final eo.j f9847w = new eo.j();

    /* renamed from: x */
    public final ConcurrentHashMap f9848x = new ConcurrentHashMap();

    public n3() {
        this.f9832e = false;
        this.f9833f = null;
        this.f9832e = true;
        ee5.b bVarA = ee5.b.a("VideoService_runThread");
        this.f9831d = new q3(bVarA);
        this.f9833f = new e4(bVarA, (d4) new j3(this), false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoService", "create VideoService, start video send thread", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:274:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x042a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(aw0.n3 r17) {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.n3.b(aw0.n3):void");
    }

    public void f(String str, int i16, hb0.s0 s0Var) {
        this.f9848x.put(str, s0Var);
        rg0.j1.e().j(new m3(this, str, i16));
    }

    @Override // hb0.s0
    public void l(hb0.p0 p0Var) {
        ConcurrentHashMap concurrentHashMap = this.f9848x;
        hb0.s0 s0Var = (hb0.s0) concurrentHashMap.get(p0Var.f260401a);
        if (s0Var != null) {
            s0Var.l(p0Var);
        }
        String str = p0Var.f260401a;
        t2 t2VarG = b3.g(str);
        if (t2VarG != null) {
            int i16 = t2VarG.f9972i;
            if (i16 == 199 || i16 == 198) {
                concurrentHashMap.remove(str);
            }
        }
    }

    public final void n() {
        ((HashMap) this.f9839o).clear();
        ((LinkedList) this.f9835h).clear();
        ((LinkedList) this.f9836i).clear();
        ((LinkedList) this.f9837m).clear();
        ((LinkedList) this.f9838n).clear();
        this.f9841q = false;
        this.f9840p = false;
        this.f9842r = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoService", "Finish service use time(ms):" + this.f9847w.a(), null);
    }

    public boolean o() {
        boolean z16 = false;
        if (this.f9845u != null) {
            rg0.j1.d().d(this.f9845u);
            this.f9842r = false;
            z16 = true;
        }
        ((HashMap) this.f9839o).clear();
        ((LinkedList) this.f9835h).clear();
        ((LinkedList) this.f9836i).clear();
        ((LinkedList) this.f9837m).clear();
        ((LinkedList) this.f9838n).clear();
        return z16;
    }

    public void p() {
        q3 q3Var;
        if (!this.f9832e || (q3Var = this.f9831d) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoService", "run error!, handler or thread is null!", null);
        } else {
            q3Var.post(new l3(this));
        }
    }
}
