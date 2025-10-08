package ts2;

import com.tencent.mm.sdk.platformtools.m2;
import fs2.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class k {

    /* renamed from: b */
    public long f366829b;

    /* renamed from: c */
    public long f366830c;

    /* renamed from: d */
    public int f366831d;

    /* renamed from: e */
    public int f366832e;

    /* renamed from: f */
    public int f366833f;

    /* renamed from: g */
    public int f366834g;

    /* renamed from: h */
    public int f366835h;

    /* renamed from: i */
    public int f366836i;

    /* renamed from: j */
    public String f366837j;

    /* renamed from: k */
    public int f366838k;

    /* renamed from: l */
    public String f366839l;

    /* renamed from: m */
    public int f366840m;

    /* renamed from: n */
    public int f366841n;

    /* renamed from: o */
    public int f366842o;

    /* renamed from: p */
    public int f366843p;

    /* renamed from: q */
    public int f366844q;

    /* renamed from: r */
    public int f366845r;

    /* renamed from: s */
    public String f366846s;

    /* renamed from: t */
    public int f366847t;

    /* renamed from: u */
    public int f366848u;

    /* renamed from: v */
    public int f366849v;

    /* renamed from: w */
    public int f366850w;

    /* renamed from: x */
    public int f366851x;

    /* renamed from: y */
    public int f366852y;

    /* renamed from: a */
    public String f366828a = "";

    /* renamed from: z */
    public String f366853z = "";
    public long A = 0;
    public boolean B = false;
    public int C = 0;
    public final List D = new ArrayList();
    public String E = "";
    public String F = "";
    public boolean G = true;
    public LinkedList H = null;
    public int I = 0;

    /* renamed from: J */
    public int f366827J = Integer.MAX_VALUE;
    public String K = "";
    public final List L = new ArrayList();
    public final List M = new ArrayList();

    public void a(int i16) {
        ((ArrayList) this.D).add(Integer.valueOf(i16));
        if (i16 == 31) {
            this.E = this.f366839l;
        } else if (i16 == 5) {
            this.E = this.f366837j;
        } else if (i16 == 19) {
            this.E = this.f366846s;
        }
        m2.j("MicroMsg.FTS.FTSSearchStaticsObj", "addClickItemType %s, currentClickUserName %s.", Integer.valueOf(i16), this.E);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(js2.g r17) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ts2.k.b(js2.g):void");
    }

    public final int c(int i16) {
        int i17 = i16 > this.f366827J ? this.I : 0;
        LinkedList linkedList = this.H;
        if (linkedList != null) {
            for (int size = linkedList.size() - 1; size >= 0; size--) {
                if (i16 > ((Integer) this.H.get(size)).intValue()) {
                    return (i16 - size) + i17;
                }
            }
        }
        return i16 + i17;
    }

    public final String d(is2.i iVar) {
        List list = iVar.f272334f;
        if (list == null || list.size() <= 0 || iVar.f272334f.get(0) == null) {
            return null;
        }
        return ((w) iVar.f272334f.get(0)).f233145e;
    }

    public void e() {
        this.f366828a = "";
        this.f366830c = 0L;
        this.f366831d = 0;
        this.f366832e = 0;
        this.f366833f = 0;
        this.f366835h = 0;
        this.f366836i = 0;
        this.f366840m = 0;
        this.f366842o = 0;
        this.f366843p = 0;
        this.f366838k = 0;
        this.f366844q = 0;
        this.f366845r = 0;
        this.A = 0L;
        this.f366847t = 0;
        this.f366848u = 0;
        this.f366849v = 0;
        this.f366850w = 0;
        this.f366834g = 0;
        this.f366851x = 0;
        ((ArrayList) this.M).clear();
        ((ArrayList) this.D).clear();
        this.f366837j = "";
        this.f366839l = "";
        this.f366846s = "";
        this.E = "";
        this.F = "";
        this.H = null;
        this.I = 0;
        this.f366827J = Integer.MAX_VALUE;
        this.K = "";
        this.G = true;
        ((ArrayList) this.L).clear();
    }

    public void f(int i16) {
        this.f366851x = i16;
        List list = this.M;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            fs2.e eVar = (fs2.e) it.next();
            if ("SearchContactBar".equals(eVar.f233052g)) {
                eVar.f233047b = this.f366851x + 1;
            }
        }
        int i17 = this.f366851x;
        Iterator it5 = ((ArrayList) list).iterator();
        while (it5.hasNext()) {
            fs2.e eVar2 = (fs2.e) it5.next();
            if (eVar2.f233052g.startsWith("SOSRelevant:")) {
                eVar2.f233047b = i17;
            }
        }
    }
}
