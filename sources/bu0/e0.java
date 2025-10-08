package bu0;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import wq4.jz6;
import wq4.qt3;
import wq4.st3;

/* loaded from: classes7.dex */
public class e0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final Object f17812d = new Object();

    /* renamed from: e */
    public final c0 f17813e = new c0(null);

    /* renamed from: f */
    public boolean f17814f = false;

    /* renamed from: g */
    public final Set f17815g = new HashSet();

    /* renamed from: h */
    public final LinkedList f17816h = new LinkedList();

    public void a(d0 d0Var) {
        synchronized (this.f17812d) {
            if (!this.f17816h.contains(d0Var)) {
                Iterator it = this.f17816h.iterator();
                while (it.hasNext()) {
                    d0 d0Var2 = (d0) it.next();
                    if (d0Var != null && d0Var2 != null) {
                        String strD = d0Var.d();
                        boolean z16 = x8.f182599a;
                        if (strD == null) {
                            strD = "";
                        }
                        String strD2 = d0Var2.d();
                        if (strD2 == null) {
                            strD2 = "";
                        }
                        if (strD.equals(strD2)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFService", "the same callbacker %s, return", d0Var.d());
                            return;
                        }
                    }
                }
                this.f17816h.add(d0Var);
            }
        }
    }

    public final void b(LinkedList linkedList) {
        synchronized (this.f17812d) {
            ArrayList arrayList = new ArrayList(this.f17816h);
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                d0 d0Var = (d0) arrayList.get(i16);
                if (d0Var != null) {
                    d0Var.a(linkedList);
                }
            }
        }
    }

    public void c(String str, String str2, int i16) {
        if (x8.K0(str) || x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizKFService", "doKFGetDefaultList error args, %s, %s", str, str2);
            return;
        }
        Set set = this.f17815g;
        if (((HashSet) set).contains(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFService", "doKFGetInfoList: same is running, %s", str2);
            return;
        }
        ((HashSet) set).add(str2);
        LinkedList linkedList = new LinkedList();
        linkedList.add(str2);
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(Integer.valueOf(i16));
        t2 t2Var = new t2(str, linkedList, linkedList2);
        t2Var.f17948g = str2;
        rg0.j1.n().f345592b.g(t2Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFService", "doKFGetInfoList %s, %s, %d, kfType: %d", str, str2, Integer.valueOf(this.f17816h.size()), Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        int i18;
        LinkedList linkedList;
        int i19;
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.protobuf.f fVar2;
        int i26;
        com.tencent.mm.protobuf.f fVar3;
        com.tencent.mm.protobuf.f fVar4;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFService", "onSceneEnd errType = %s, errCode = %s, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        Object[] objArr = null;
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizKFService", "scene == null", null);
            b(null);
            return;
        }
        Set set = this.f17815g;
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizKFService", "scene.getType() = %s", Integer.valueOf(n1Var.getType()));
            b(null);
            if (n1Var.getType() == 675) {
                ((HashSet) set).remove(((t2) n1Var).f17948g);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFService", "scene.getType() = %s", Integer.valueOf(n1Var.getType()));
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.r0 r0VarMa = com.tencent.mm.modelavatar.b1.ma();
        LinkedList linkedList2 = new LinkedList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (n1Var.getType() == 672) {
            s.e.a(n1Var);
            throw null;
        }
        int i27 = 0;
        if (n1Var.getType() == 675) {
            t2 t2Var = (t2) n1Var;
            ((HashSet) set).remove(t2Var.f17948g);
            com.tencent.mm.modelbase.o oVar = t2Var.f17946e;
            if (((oVar == null || (fVar4 = oVar.f66621b.f66604a) == null) ? null : (st3) fVar4) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizKFService", "KFGetInfoList resp is null, type = %s", Integer.valueOf(n1Var.getType()));
                b(null);
                return;
            }
            linkedList = ((oVar == null || (fVar3 = oVar.f66621b.f66604a) == null) ? null : (st3) fVar3).f410152d;
            if (linkedList == null || linkedList.size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizKFService", "empty workers", null);
                b(null);
                return;
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                jz6 jz6Var = (jz6) it.next();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFService", "onScenEnd: workers=%s, tag=%s, kfType: %d, headUrl: %s", jz6Var.f402779d, t2Var.f17948g, Integer.valueOf(jz6Var.f402782g), jz6Var.f402780e);
                LinkedList linkedList3 = linkedList;
                t2 t2Var2 = t2Var;
                int i28 = i27;
                linkedList2.add(new a0(jz6Var.f402779d, t2Var.f17947f, jz6Var.f402780e, jz6Var.f402781f, jz6Var.f402782g, jCurrentTimeMillis));
                if (r0VarMa != null) {
                    com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
                    q0Var.f66410a = jz6Var.f402779d;
                    q0Var.f66413d = jz6Var.f402780e;
                    q0Var.f66415f = i28;
                    q0Var.f66411b = 3;
                    r0VarMa.x0(q0Var);
                    ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                    com.tencent.mm.modelavatar.b1.aa().b(jz6Var.f402779d);
                }
                i27 = i28;
                linkedList = linkedList3;
                objArr = null;
                t2Var = t2Var2;
            }
            i18 = i27;
        } else {
            int i29 = 0;
            int i36 = 3;
            if (n1Var.getType() == 674) {
                s2 s2Var = (s2) n1Var;
                com.tencent.mm.modelbase.o oVar2 = s2Var.f17939e;
                if (((oVar2 == null || (fVar2 = oVar2.f66621b.f66604a) == null) ? null : (qt3) fVar2) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizKFService", "resp is null, type = %s", Integer.valueOf(n1Var.getType()));
                    b(null);
                    return;
                }
                linkedList = ((oVar2 == null || (fVar = oVar2.f66621b.f66604a) == null) ? null : (qt3) fVar).f408486d;
                if (linkedList == null || linkedList.size() <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizKFService", "empty workers", null);
                    b(null);
                    return;
                }
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    jz6 jz6Var2 = (jz6) it5.next();
                    s2 s2Var2 = s2Var;
                    LinkedList linkedList4 = linkedList;
                    int i37 = i36;
                    linkedList2.add(new a0(jz6Var2.f402779d, s2Var.f17940f, jz6Var2.f402780e, jz6Var2.f402781f, jz6Var2.f402782g, jCurrentTimeMillis));
                    if (r0VarMa != null) {
                        com.tencent.mm.modelavatar.q0 q0Var2 = new com.tencent.mm.modelavatar.q0();
                        q0Var2.f66410a = jz6Var2.f402779d;
                        q0Var2.f66413d = jz6Var2.f402780e;
                        i19 = 0;
                        q0Var2.f66415f = 0;
                        q0Var2.f66411b = i37;
                        r0VarMa.x0(q0Var2);
                        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                        com.tencent.mm.modelavatar.b1.aa().b(jz6Var2.f402779d);
                    } else {
                        i19 = 0;
                    }
                    s2Var = s2Var2;
                    i36 = i37;
                    i29 = i19;
                    linkedList = linkedList4;
                }
                i18 = i29;
                objArr = null;
            } else {
                i18 = 0;
                objArr = null;
                linkedList = null;
            }
        }
        f0 f0VarNa = x2.Na();
        f0VarNa.getClass();
        if (linkedList2.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizKFStorage", "null kfs", objArr);
            i26 = i18;
        } else {
            ht4.i0 i0Var = f0VarNa.f17823d;
            boolean z16 = i0Var instanceof xu4.a0;
            long jB = z16 ? ((xu4.a0) i0Var).b(Thread.currentThread().getId()) : 0L;
            Iterator it6 = linkedList2.iterator();
            i26 = i18;
            while (it6.hasNext()) {
                a0 a0Var = (a0) it6.next();
                if (a0Var != null && f0VarNa.replace(a0Var)) {
                    i26++;
                }
            }
            if (z16) {
                rg0.j1.u().f345459f.h(jB);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFStorage", "insertOrUpdateBizKFs %d", Integer.valueOf(i26));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFService", "insertOrUpdateBizKFs %d", Integer.valueOf(i26));
        b(linkedList);
    }
}
