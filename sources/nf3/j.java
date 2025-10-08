package nf3;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.d85;
import wq4.db0;
import wq4.gi0;
import wq4.ku5;
import wq4.p15;
import wq4.u4;
import wq4.wh5;
import wq4.xt3;
import yy0.w0;

/* loaded from: classes13.dex */
public class j {

    /* renamed from: b */
    public t f310899b;

    /* renamed from: c */
    public List f310900c;

    /* renamed from: d */
    public String f310901d;

    /* renamed from: e */
    public String f310902e;

    /* renamed from: g */
    public String f310904g;

    /* renamed from: h */
    public gi0 f310905h;

    /* renamed from: i */
    public u4 f310906i;

    /* renamed from: j */
    public d85 f310907j;

    /* renamed from: k */
    public String f310908k;

    /* renamed from: l */
    public String f310909l;

    /* renamed from: m */
    public int f310910m;

    /* renamed from: n */
    public Map f310911n;

    /* renamed from: p */
    public LinkedList f310913p;

    /* renamed from: q */
    public LinkedList f310914q;

    /* renamed from: r */
    public l f310915r;

    /* renamed from: s */
    public com.tencent.mm.plugin.product.ui.s f310916s;

    /* renamed from: a */
    public k f310898a = null;

    /* renamed from: f */
    public int f310903f = 1;

    /* renamed from: o */
    public final Map f310912o = new HashMap();

    /* renamed from: t */
    public Map f310917t = null;

    public static String m(Map map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, new i());
        StringBuilder sb6 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb6.append((String) entry.getKey());
            sb6.append(":");
            sb6.append((String) entry.getValue());
            sb6.append(";");
        }
        sb6.deleteCharAt(sb6.lastIndexOf(";"));
        return sb6.toString();
    }

    public boolean a() {
        Map map;
        int i16;
        of3.c cVar;
        int i17 = this.f310903f;
        if (((i17 <= 0 || this.f310899b == null || i17 > g() || (cVar = this.f310899b.f310949e) == null || cVar.f319326t == null) ? false : true) && (map = this.f310912o) != null) {
            int size = ((HashMap) map).size();
            int i18 = this.f310910m;
            if (size == i18) {
                if (i18 > 0) {
                    if (this.f310915r != null && (i16 = this.f310903f) > 0 && i16 <= g()) {
                        return true;
                    }
                } else if (i18 == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean b() {
        if (a() && this.f310906i != null) {
            return ((d().f144541b & 1) > 0) || this.f310905h != null;
        }
        return false;
    }

    public void c() {
        this.f310899b = null;
        List list = this.f310900c;
        if (list != null) {
            list.clear();
            this.f310900c = null;
        }
        this.f310901d = null;
        this.f310902e = null;
        this.f310903f = 1;
        this.f310904g = null;
        this.f310905h = null;
        this.f310907j = null;
        this.f310908k = null;
        this.f310910m = 0;
        this.f310915r = null;
        Map map = this.f310911n;
        if (map != null) {
            map.clear();
            this.f310911n = null;
        }
        Map map2 = this.f310912o;
        if (map2 != null) {
            ((HashMap) map2).clear();
        }
        LinkedList linkedList = this.f310913p;
        if (linkedList != null) {
            linkedList.clear();
            this.f310913p = null;
        }
        Map map3 = this.f310917t;
        if (map3 != null) {
            map3.clear();
            this.f310917t = null;
        }
    }

    public com.tencent.mm.plugin.product.ui.s d() {
        if (this.f310916s == null) {
            this.f310916s = new com.tencent.mm.plugin.product.ui.s(0, 0);
        }
        return this.f310916s;
    }

    public String e() {
        l lVar = this.f310915r;
        return (lVar == null || x8.K0(lVar.f319353f)) ? this.f310908k : this.f310915r.f319353f;
    }

    public int f() {
        Map map = this.f310917t;
        int i16 = 0;
        if (map != null && map.size() > 0) {
            for (LinkedList linkedList : this.f310917t.values()) {
                if (linkedList != null && linkedList.size() > 0) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        i16 += ((db0) it.next()).f397266e;
                    }
                }
            }
        }
        return i16;
    }

    public int g() {
        int i16;
        int i17 = this.f310899b.f310947c;
        l lVar = this.f310915r;
        return (lVar == null || i17 <= (i16 = lVar.f319355h)) ? i17 : i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public wq4.d85 h() {
        /*
            r4 = this;
            wq4.d85 r0 = r4.f310907j
            if (r0 == 0) goto L5
            return r0
        L5:
            nf3.k r0 = r4.f310898a
            if (r0 != 0) goto L13
            mf3.e r0 = mf3.e.aa()
            nf3.k r0 = r0.fa()
            r4.f310898a = r0
        L13:
            nf3.k r0 = r4.f310898a
            java.util.List r0 = r0.f310918a
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L2b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r3 = r0.size()
            if (r3 < r2) goto L2b
            r3 = 0
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            goto L2c
        L2b:
            r0 = r1
        L2c:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r3 != 0) goto L3e
            wq4.d85 r1 = new wq4.d85
            r1.<init>()
            r4.f310907j = r1
            r1.f397221e = r0
            r1.f397220d = r2
            return r1
        L3e:
            wq4.u4 r0 = r4.f310906i
            if (r0 == 0) goto L57
            java.lang.String r3 = r0.f411295h
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 != 0) goto L57
            wq4.d85 r1 = new wq4.d85
            r1.<init>()
            r4.f310907j = r1
            java.lang.String r0 = r0.f411295h
            r1.f397221e = r0
            r1.f397220d = r2
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: nf3.j.h():wq4.d85");
    }

    public LinkedList i() {
        LinkedList linkedList = new LinkedList();
        wh5 wh5Var = new wh5();
        wh5Var.f413390f = this.f310903f;
        t tVar = this.f310899b;
        wh5Var.f413388d = tVar.f310945a;
        wh5Var.f413391g = tVar.f310953i;
        wh5Var.f413389e = this.f310904g;
        linkedList.add(wh5Var);
        return linkedList;
    }

    public String j() {
        of3.n nVar = this.f310899b.f310950f;
        if (nVar != null) {
            return nVar.f319362g;
        }
        return null;
    }

    public String k() {
        if (x8.K0(this.f310899b.a())) {
            return null;
        }
        return com.tencent.mm.plugin.product.ui.o.m(this.f310899b.a());
    }

    public String l() {
        of3.k kVar;
        t tVar = this.f310899b;
        of3.c cVar = tVar.f310949e;
        return (cVar == null || (kVar = cVar.f319330x) == null) ? !x8.K0(tVar.f310953i) ? this.f310899b.f310953i : this.f310902e : kVar.f319350e;
    }

    public ku5 n() {
        ku5 ku5Var = new ku5();
        ku5Var.f403466m = this.f310901d;
        ku5Var.f403460d = 1;
        ku5Var.f403461e = new LinkedList();
        p15 p15Var = new p15();
        p15Var.f406962f = this.f310903f;
        t tVar = this.f310899b;
        p15Var.f406965i = tVar.f310945a;
        of3.c cVar = tVar.f310949e;
        p15Var.f406969p = cVar.f319313d;
        l lVar = this.f310915r;
        if (lVar != null) {
            p15Var.f406963g = lVar.f310919i;
        } else {
            p15Var.f406963g = cVar.f319316g;
        }
        p15Var.f406966m = tVar.f310953i;
        p15Var.f406967n = this.f310904g;
        p15Var.f406968o = tVar.f310946b;
        p15Var.f406960d = this.f310910m;
        p15Var.f406961e = new LinkedList();
        Map map = this.f310912o;
        for (String str : ((HashMap) map).keySet()) {
            String str2 = (String) ((HashMap) map).get(str);
            xt3 xt3Var = new xt3();
            xt3Var.f414631d = str;
            xt3Var.f414632e = str2;
            p15Var.f406961e.add(xt3Var);
        }
        p15Var.f406975v = new LinkedList();
        p15Var.f406974u = 0;
        Map map2 = this.f310917t;
        if (map2 != null && ((HashMap) map2).size() > 0) {
            for (LinkedList linkedList : ((HashMap) this.f310917t).values()) {
                p15Var.f406975v.addAll(linkedList);
                p15Var.f406974u += linkedList.size();
            }
        }
        ku5Var.f403461e.add(p15Var);
        ku5Var.f403464h = new LinkedList();
        ku5Var.f403465i = 1;
        d85 d85VarH = h();
        this.f310907j = d85VarH;
        if (d85VarH != null) {
            ku5Var.f403464h.add(d85VarH);
        } else {
            d85 d85Var = new d85();
            this.f310907j = d85Var;
            d85Var.f397220d = 0;
            ku5Var.f403464h.add(d85Var);
        }
        ku5Var.f403463g = this.f310906i;
        ku5Var.f403462f = this.f310905h;
        return ku5Var;
    }

    public int o() {
        int i16;
        int i17;
        gi0 gi0Var;
        int i18 = 0;
        if (!((d().f144541b & 1) > 0) && (gi0Var = this.f310905h) != null) {
            i18 = 0 + gi0Var.f399943e;
        }
        l lVar = this.f310915r;
        if (lVar != null) {
            i16 = lVar.f310919i;
            i17 = this.f310903f;
        } else {
            i16 = this.f310899b.f310949e.f319316g;
            i17 = this.f310903f;
        }
        return (i18 + (i16 * i17)) - f();
    }

    public String p() {
        rn0.q qVar = new rn0.q();
        qVar.f347423f = this.f310899b.f310949e.f319313d;
        qVar.f347427g = q();
        qVar.f347435i = 13;
        qVar.f347439j = l();
        qVar.f347499y = this.f310899b.a();
        t tVar = this.f310899b;
        qVar.f347432h0 = tVar.f310946b;
        qVar.f347436i0 = r(tVar);
        return rn0.q.t(qVar, null, null);
    }

    public String q() {
        return h.b(r0.f319317h, this.f310899b.f310949e.f319329w);
    }

    public String r(t tVar) {
        StringBuilder sb6 = new StringBuilder("<mallProductInfo><type>");
        sb6.append(tVar.f310946b);
        sb6.append("</type><id>");
        sb6.append(tVar.f310945a);
        sb6.append("</id><version>");
        sb6.append(tVar.f310949e.f319327u);
        sb6.append("</version><name>");
        sb6.append(x8.p(tVar.f310949e.f319313d));
        sb6.append("</name><highPrice>");
        sb6.append(tVar.f310949e.f319316g);
        sb6.append("</highPrice><lowPrice>");
        sb6.append(tVar.f310949e.f319317h);
        sb6.append("</lowPrice><originPrice>");
        sb6.append(tVar.f310949e.f319315f);
        sb6.append("</originPrice><sourceUrl>");
        sb6.append(x8.p(this.f310899b.f310953i));
        sb6.append("</sourceUrl>");
        if (tVar.f310949e.f319318i != null) {
            sb6.append("<imgCount>");
            sb6.append(tVar.f310949e.f319318i.size());
            sb6.append("</imgCount><imgList>");
            Iterator it = tVar.f310949e.f319318i.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                sb6.append("<imgUrl>");
                sb6.append(x8.p(str));
                sb6.append("</imgUrl>");
            }
            sb6.append("</imgList>");
        }
        sb6.append("<shareInfo><shareUrl>");
        sb6.append(x8.p(l()));
        sb6.append("</shareUrl><shareThumbUrl>");
        sb6.append(x8.p(tVar.a()));
        sb6.append("</shareThumbUrl></shareInfo>");
        if (this.f310899b.f310950f != null) {
            sb6.append("<sellerInfo><appID>");
            sb6.append(tVar.f310950f.f319359d);
            sb6.append("</appID><appName>");
            sb6.append(tVar.f310950f.f319360e);
            sb6.append("</appName><usrName>");
            sb6.append(tVar.f310950f.f319362g);
            sb6.append("</usrName></sellerInfo>");
        }
        sb6.append("</mallProductInfo>");
        return sb6.toString();
    }

    public void s(Intent intent) {
        u4 u4Var = new u4();
        String stringExtra = intent.getStringExtra("userName");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        u4Var.f411295h = stringExtra;
        String stringExtra2 = intent.getStringExtra("telNumber");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        u4Var.f411296i = stringExtra2;
        String stringExtra3 = intent.getStringExtra("addressPostalCode");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        u4Var.f411297m = stringExtra3;
        String stringExtra4 = intent.getStringExtra("proviceFirstStageName");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        u4Var.f411292e = stringExtra4;
        String stringExtra5 = intent.getStringExtra("addressCitySecondStageName");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        u4Var.f411293f = stringExtra5;
        String stringExtra6 = intent.getStringExtra("addressCountiesThirdStageName");
        if (stringExtra6 == null) {
            stringExtra6 = "";
        }
        u4Var.f411291d = stringExtra6;
        String stringExtra7 = intent.getStringExtra("addressDetailInfo");
        u4Var.f411294g = stringExtra7 != null ? stringExtra7 : "";
        if (x8.K0(u4Var.f411295h) || x8.K0(u4Var.f411296i)) {
            return;
        }
        this.f310906i = u4Var;
    }

    public void t(int i16) {
        LinkedList linkedList = this.f310913p;
        if (linkedList != null && i16 < linkedList.size() && i16 >= 0) {
            this.f310905h = (gi0) this.f310913p.get(i16);
        }
    }

    public void u(t tVar, List list) {
        of3.j jVar;
        LinkedList linkedList;
        LinkedList linkedList2;
        c();
        this.f310899b = tVar;
        this.f310900c = list;
        if (x8.K0(tVar.f310953i)) {
            this.f310899b.f310953i = this.f310902e;
        }
        LinkedList linkedList3 = this.f310899b.f310951g;
        this.f310911n = new HashMap();
        if (linkedList3 != null && linkedList3.size() > 0) {
            int size = linkedList3.size();
            for (int i16 = 0; i16 < size; i16++) {
                of3.l lVar = (of3.l) linkedList3.get(i16);
                String[] strArrSplit = lVar.f319351d.split(";");
                if (strArrSplit != null && strArrSplit.length > 0) {
                    int length = strArrSplit.length;
                    int i17 = (-1) >>> (32 - length);
                    for (int i18 = 1; i18 <= i17; i18++) {
                        StringBuilder sb6 = new StringBuilder();
                        for (int i19 = 0; i19 < length; i19++) {
                            if (((i18 << (31 - i19)) >> 31) == -1) {
                                sb6.append(strArrSplit[i19]);
                                sb6.append(";");
                            }
                        }
                        sb6.deleteCharAt(sb6.lastIndexOf(";"));
                        l lVar2 = (l) ((HashMap) this.f310911n).get(sb6.toString());
                        if (lVar2 != null) {
                            int i26 = lVar2.f310919i;
                            int i27 = lVar.f319352e;
                            if (i26 < i27) {
                                lVar2.f310919i = i27;
                            }
                            if (lVar2.f310920m > i27) {
                                lVar2.f310920m = i27;
                            }
                            lVar2.f319355h += lVar.f319355h;
                        } else {
                            l lVar3 = new l();
                            int i28 = lVar.f319352e;
                            lVar3.f310919i = i28;
                            lVar3.f310920m = i28;
                            lVar3.f319355h = lVar.f319355h;
                            lVar3.f319354g = lVar.f319354g;
                            lVar3.f319353f = lVar.f319353f;
                            ((HashMap) this.f310911n).put(sb6.toString(), lVar3);
                        }
                    }
                }
            }
            v();
        }
        of3.c cVar = this.f310899b.f310949e;
        if (cVar != null && (linkedList2 = cVar.f319326t) != null) {
            this.f310910m = linkedList2.size();
        }
        of3.c cVar2 = this.f310899b.f310949e;
        if (cVar2 != null && (linkedList = cVar2.f319318i) != null && linkedList.size() > 0) {
            this.f310908k = (String) this.f310899b.f310949e.f319318i.get(0);
        }
        if (!x8.K0(this.f310899b.a())) {
            s20.f fVar = (s20.f) n0.c(s20.f.class);
            com.tencent.mm.plugin.product.ui.o oVar = new com.tencent.mm.plugin.product.ui.o(this.f310899b.a());
            ((r20.e) fVar).getClass();
            w0.d(oVar);
            k();
        }
        t tVar2 = this.f310899b;
        of3.f fVar2 = tVar2.f310952h;
        int i29 = (fVar2 == null || (jVar = fVar2.f319335d) == null) ? 0 : jVar.f319346d;
        of3.n nVar = tVar2.f310950f;
        this.f310916s = new com.tencent.mm.plugin.product.ui.s(i29, nVar != null ? nVar.f319363h : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v() {
        /*
            r11 = this;
            java.util.Map r0 = r11.f310912o
            if (r0 != 0) goto L5
            return
        L5:
            nf3.t r1 = r11.f310899b
            of3.c r1 = r1.f310949e
            java.util.LinkedList r1 = r1.f319326t
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7f
            java.lang.Object r2 = r1.next()
            of3.m r2 = (of3.m) r2
            java.util.LinkedList r3 = r2.f319358f
            java.util.Iterator r3 = r3.iterator()
        L21:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lf
            java.lang.Object r4 = r3.next()
            of3.h r4 = (of3.h) r4
            java.lang.String r5 = r2.f319356d
            java.lang.String r6 = r4.f319341d
            r7 = 0
            if (r0 == 0) goto L7c
            java.util.Map r8 = r11.f310911n
            if (r8 != 0) goto L39
            goto L7c
        L39:
            r8 = r0
            java.util.HashMap r8 = (java.util.HashMap) r8
            boolean r9 = r8.containsKey(r5)
            r10 = 1
            if (r9 == 0) goto L63
            java.lang.Object r9 = r8.get(r5)
            java.lang.String r9 = (java.lang.String) r9
            r8.put(r5, r6)
            java.lang.String r6 = m(r0)
            r8.put(r5, r9)
            java.util.Map r5 = r11.f310911n
            java.lang.Object r5 = r5.get(r6)
            nf3.l r5 = (nf3.l) r5
            if (r5 == 0) goto L7c
            int r5 = r5.f319355h
            if (r5 <= 0) goto L7c
        L61:
            r7 = r10
            goto L7c
        L63:
            r8.put(r5, r6)
            java.lang.String r6 = m(r0)
            r8.remove(r5)
            java.util.Map r5 = r11.f310911n
            java.lang.Object r5 = r5.get(r6)
            nf3.l r5 = (nf3.l) r5
            if (r5 == 0) goto L7c
            int r5 = r5.f319355h
            if (r5 <= 0) goto L7c
            goto L61
        L7c:
            r4.f319343f = r7
            goto L21
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nf3.j.v():void");
    }
}
