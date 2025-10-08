package r25;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import gl.f2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import lt4.d0;
import lt4.i0;
import nt0.b2;
import ph5.b0;
import ph5.c0;
import r53.i3;
import rg0.j1;
import wk5.n0;
import x25.l0;

/* loaded from: classes.dex */
public final class s extends qb3.a {

    /* renamed from: d */
    public final AppCompatActivity f341723d;

    /* renamed from: e */
    public final oh5.g f341724e;

    /* renamed from: f */
    public final ArrayList f341725f;

    /* renamed from: g */
    public HashSet f341726g;

    /* renamed from: h */
    public final oh5.g f341727h;

    public s(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f341723d = activity;
        this.f341724e = oh5.h.a(n.f341716d);
        this.f341725f = new ArrayList();
        this.f341726g = new HashSet();
        this.f341727h = oh5.h.a(new r(this));
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        w25.e eVar;
        s25.j jVarA;
        ft4.f stateCenter;
        l0 l0Var;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        ArrayList arrayList = this.f341725f;
        int size = arrayList.size();
        int i16 = request.f335199b;
        if (i16 < size) {
            int size2 = arrayList.size();
            int size3 = request.f335200c + i16;
            if (size2 > size3) {
                dVar.f335203b = true;
            } else {
                size3 = arrayList.size();
            }
            ArrayList arrayList2 = new ArrayList();
            while (i16 < size3) {
                arrayList2.add(arrayList.get(i16));
                i16++;
            }
            List listC = zu4.h.f447592a.c(c0.i(f2.L, f2.N, f2.P), arrayList2);
            Map mapD = zs4.b.d(zu4.e.f447591a.f(arrayList2), p.f341720d);
            Iterator it = ((ArrayList) listC).iterator();
            int i17 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                p3 p3Var = (p3) next;
                d3 d3Var = (d3) ((LinkedHashMap) mapD).get(p3Var.l1());
                if (d3Var == null) {
                    d3Var = new d3(p3Var.l1());
                }
                d3 d3Var2 = d3Var;
                boolean zL = ((u1) ((i3) j1.s(i3.class))).ga().L(p3Var);
                String strL1 = p3Var.l1();
                kotlin.jvm.internal.o.f(strL1, "getUsername(...)");
                boolean zB = kotlin.jvm.internal.o.b(strL1, "message_fold");
                AppCompatActivity activity = this.f341723d;
                if (zB) {
                    BaseMvvmActivity baseMvvmActivity = activity instanceof BaseMvvmActivity ? (BaseMvvmActivity) activity : null;
                    eVar = new w25.c(p3Var.F0(), p3Var.O0(), null, null, 0, 0, zL, (baseMvvmActivity == null || (stateCenter = baseMvvmActivity.getStateCenter()) == null || (l0Var = (l0) stateCenter.getState()) == null) ? false : l0Var.f419613r, f(), 60, null);
                } else {
                    eVar = new w25.e(p3Var.F0(), p3Var.O0(), null, null, 0, 0, zL, 60, null);
                }
                w25.e eVar2 = eVar;
                String strL12 = p3Var.l1();
                kotlin.jvm.internal.o.f(strL12, "getUsername(...)");
                int i19 = kotlin.jvm.internal.o.b(strL12, "message_fold") ? s25.j.W : s25.j.V;
                s25.h hVar = s25.j.G;
                int i26 = s25.j.V;
                String strH1 = d3Var2.h1();
                kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                String id6 = hVar.a(strH1, i19, 0);
                Set set = b2.f314095a;
                boolean z16 = set != null && ((HashSet) set).contains(p3Var.l1());
                w25.d dVar2 = w25.e.f388676h;
                if (z16) {
                    kotlin.jvm.internal.o.g(activity, "activity");
                    kotlin.jvm.internal.o.g(id6, "id");
                    jVarA = dVar2.a(activity, id6, d3Var2, i19, eVar2, i26);
                    jVarA.f351547z = true;
                    jVarA.A = true;
                } else {
                    jVarA = dVar2.a(this.f341723d, id6, d3Var2, i19, eVar2, i26);
                }
                dVar.f335204c.add(jVarA);
                i17 = i18;
            }
        }
        us4.i.d(scope, null, new o(h2VarB, dVar, null), 1, null);
        return h2VarB;
    }

    public final List d(List list) {
        List listB = zu4.e.f447591a.b(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listB).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = (String) next;
            boolean z16 = false;
            if (!this.f341726g.contains(str) && !n0.A(str, ",", false, 2, null)) {
                z16 = true;
            }
            if (z16) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final ug0.l e() {
        return (ug0.l) ((oh5.n) this.f341724e).getValue();
    }

    public final int f() {
        ft4.f stateCenter;
        l0 l0Var;
        AppCompatActivity appCompatActivity = this.f341723d;
        BaseMvvmActivity baseMvvmActivity = appCompatActivity instanceof BaseMvvmActivity ? (BaseMvvmActivity) appCompatActivity : null;
        if (baseMvvmActivity == null || (stateCenter = baseMvvmActivity.getStateCenter()) == null || (l0Var = (l0) stateCenter.getState()) == null) {
            return 0;
        }
        return l0Var.f419614s;
    }

    @Override // qb3.f
    public int getPriority() {
        return 0;
    }

    @Override // qb3.f
    public void onCreate() throws Throwable {
        List listT0;
        ft4.f stateCenter;
        ArrayList arrayList = this.f341725f;
        arrayList.clear();
        long jCurrentTimeMillis = System.currentTimeMillis();
        oh5.g gVar = this.f341727h;
        if (((Boolean) ((oh5.n) gVar).getValue()).booleanValue()) {
            i0 i0Var = f2.K;
            lt4.a aVar = f2.L;
            d0 d0VarG = i0Var.g(b0.c(aVar));
            lt4.a aVar2 = f2.Q;
            d0VarG.f300465d = aVar2.m();
            d0VarG.f300467f = b0.c(new zu4.f());
            List listL = d0VarG.a().l(e().L2());
            d0 d0VarG2 = i0Var.g(c0.i(aVar, f2.P));
            d0VarG2.f300465d = aVar2.m().d(f2.M.o(0));
            d0VarG2.f300467f = b0.c(new zu4.f());
            List listK = d0VarG2.a().k(e().L2(), p3.class);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) listK).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((u1) ((i3) j1.s(i3.class))).ga().L((p3) next)) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((p3) it5.next()).l1());
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it6 = ((ArrayList) listL).iterator();
            while (it6.hasNext()) {
                Object next2 = it6.next();
                if (!arrayList3.contains((String) next2)) {
                    arrayList4.add(next2);
                }
            }
            List listA = zu4.h.f447592a.a();
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(listA);
            arrayList5.addAll(arrayList3);
            int size = ((ArrayList) d(arrayList5)).size();
            AppCompatActivity appCompatActivity = this.f341723d;
            BaseMvvmActivity baseMvvmActivity = appCompatActivity instanceof BaseMvvmActivity ? (BaseMvvmActivity) appCompatActivity : null;
            l0 l0Var = (baseMvvmActivity == null || (stateCenter = baseMvvmActivity.getStateCenter()) == null) ? null : (l0) stateCenter.getState();
            if (l0Var != null) {
                l0Var.f419614s = size;
            }
            m2.j("MicroMsg.SelectContactDataSource", "getTotalConversationNames() called initFoldCount:" + f(), null);
            listT0 = ph5.n0.T0(arrayList4);
        } else {
            d0 d0VarG3 = f2.K.g(b0.c(f2.L));
            lt4.a aVar3 = f2.Q;
            d0VarG3.f300465d = aVar3.m().b(aVar3.j("message_fold"));
            d0VarG3.f300467f = b0.c(new zu4.f());
            listT0 = d0VarG3.a().l(e().L2());
        }
        m2.j("MicroMsg.SelectContactDataSource", "getTotalConversationNames() called cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " isPlaceTopFoldStatus:" + ((Boolean) ((oh5.n) gVar).getValue()).booleanValue(), null);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.addAll(d(new ArrayList(listT0)));
        arrayList.add("message_fold");
        arrayList.addAll(arrayList6);
        m2.j("MicroMsg.SelectContactDataSource", "onCreate blockList=" + this.f341726g + " contactListSize=" + arrayList.size() + " isPlaceTopFoldStatus\uff1a" + ((Boolean) ((oh5.n) gVar).getValue()).booleanValue() + " initFoldCount:" + f(), null);
    }
}
