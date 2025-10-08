package f13;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c90.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import d90.g1;
import fs2.q;
import fs2.w;
import gl.f2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.q2;
import lt4.d0;
import mx0.b0;
import nt0.b2;
import nt0.w1;
import oh5.g;
import oh5.h;
import oh5.n;
import ox0.i2;
import ph5.c0;
import qb3.d;
import ug0.l;
import us4.i;
import zu4.e;
import zu4.f;

/* loaded from: classes.dex */
public final class c extends qb3.a {

    /* renamed from: d */
    public final AppCompatActivity f225664d;

    /* renamed from: e */
    public final boolean f225665e;

    /* renamed from: f */
    public final g f225666f;

    /* renamed from: g */
    public final ArrayList f225667g;

    /* renamed from: h */
    public final HashSet f225668h;

    public c(AppCompatActivity activity, boolean z16) {
        o.g(activity, "activity");
        this.f225664d = activity;
        this.f225665e = z16;
        this.f225666f = h.a(a.f225660d);
        this.f225667g = new ArrayList();
        this.f225668h = new HashSet();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.coroutines.Continuation, kotlinx.coroutines.z0] */
    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public j a(i scope, qb3.c request) {
        String strNa;
        c cVar = this;
        o.g(scope, "scope");
        o.g(request, "request");
        d dVar = new d(request);
        int i16 = 0;
        Object obj = null;
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        ArrayList arrayList = cVar.f225667g;
        int size = arrayList.size();
        int i17 = request.f335199b;
        if (i17 < size) {
            int size2 = arrayList.size();
            int size3 = request.f335200c + i17;
            if (size2 > size3) {
                dVar.f335203b = true;
            } else {
                size3 = arrayList.size();
            }
            ArrayList arrayList2 = new ArrayList();
            while (i17 < size3) {
                arrayList2.add(arrayList.get(i17));
                i17++;
            }
            List listC = zu4.h.f447592a.c(c0.i(f2.L, f2.N, f2.P), arrayList2);
            List<d3> listF = e.f447591a.f(arrayList2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (d3 d3Var : listF) {
                String strH1 = d3Var.h1();
                o.f(strH1, "getUsername(...)");
                linkedHashMap.put(strH1, d3Var);
            }
            int i18 = 0;
            for (Object obj2 : listC) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    c0.p();
                    throw null;
                }
                p3 p3Var = (p3) obj2;
                d3 d3Var2 = (d3) linkedHashMap.get(p3Var.l1());
                if (d3Var2 == null) {
                    d3Var2 = new d3();
                    d3Var2.c2(p3Var.l1());
                }
                g13.a aVar = new g13.a(p3Var.F0(), p3Var.O0(), null, null, 0, 0, 60, null);
                s25.h hVar = s25.j.G;
                int i26 = s25.j.V;
                String strH12 = d3Var2.h1();
                o.f(strH12, "getUsername(...)");
                String id6 = hVar.a(strH12, i26, i16);
                AppCompatActivity activity = cVar.f225664d;
                o.g(activity, "activity");
                o.g(id6, "id");
                g1 g1Var = (g1) n0.c(g1.class);
                q qVar = aVar.f235107d;
                w wVar = aVar.f235106c;
                ((v0) g1Var).getClass();
                t25.e eVarB = t25.b.f360362a.b(activity, qVar, d3Var2, wVar, null);
                String strH13 = d3Var2.h1();
                o.f(strH13, "getUsername(...)");
                CharSequence charSequence = eVarB.f360366a;
                s25.j jVar = new s25.j(id6, i26, strH13, charSequence == null ? "" : charSequence, aVar, 0, 32, null);
                jVar.k(eVarB.f360367b);
                b0 b0Var = (b0) n0.c(b0.class);
                if (b0Var == null || (strNa = ((i2) b0Var).Na(d3Var2.V0(), d3Var2.O0())) == null) {
                    strNa = "";
                }
                jVar.f351534m = strNa;
                if (!x8.J0(strNa) && o.b("3552365301", d3Var2.V0())) {
                    jVar.f351534m = "@" + ((Object) jVar.f351534m);
                }
                i16 = 0;
                jVar.f351536o = false;
                jVar.f351537p = "";
                jVar.f351538q = 0;
                dVar.f335204c.add(jVar);
                cVar = this;
                i18 = i19;
                obj = null;
            }
        }
        ?? r06 = obj;
        i.d(scope, r06, new b(h2VarB, dVar, r06), 1, r06);
        return h2VarB;
    }

    @Override // qb3.f
    public int getPriority() {
        return 0;
    }

    @Override // qb3.f
    public void onCreate() throws Throwable {
        ArrayList arrayList = this.f225667g;
        arrayList.clear();
        HashSet hashSet = this.f225668h;
        hashSet.clear();
        hashSet.add(w1.s());
        hashSet.add("weixin");
        hashSet.addAll(b2.g());
        hashSet.addAll(b2.f());
        hashSet.remove("conversationboxservice");
        d0 d0VarG = f2.K.g(ph5.b0.c(f2.L));
        lt4.a aVar = f2.Q;
        d0VarG.f300465d = aVar.m().b(aVar.j("message_fold"));
        d0VarG.f300467f = ph5.b0.c(new f());
        List listL = d0VarG.a().l(((l) ((n) this.f225666f).getValue()).L2());
        ArrayList arrayList2 = (ArrayList) listL;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (wk5.n0.A(str, "@", false, 2, null)) {
                if (this.f225665e) {
                    if (d3.E4(str)) {
                        arrayList.add(str);
                    }
                } else if (d3.E4(str) || d3.d4(str)) {
                    arrayList.add(str);
                }
                it.remove();
            }
        }
        m2.j("MicroMsg.QSRPRecentConversationDataSource", "filter user name contains @, size=" + arrayList2.size(), null);
        for (String str2 : e.f447591a.b(listL)) {
            if (!hashSet.contains(str2)) {
                arrayList.add(str2);
            }
        }
        m2.j("MicroMsg.QSRPRecentConversationDataSource", "onCreate blockList=" + hashSet + " contactListSize=" + arrayList.size() + " conversationList=" + arrayList, null);
    }
}
