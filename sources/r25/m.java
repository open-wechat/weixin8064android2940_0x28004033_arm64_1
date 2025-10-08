package r25;

import androidx.appcompat.app.AppCompatActivity;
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
import nt0.b2;
import ph5.b0;
import ph5.c0;
import wk5.n0;

/* loaded from: classes.dex */
public final class m extends qb3.a {

    /* renamed from: d */
    public final AppCompatActivity f341712d;

    /* renamed from: e */
    public final oh5.g f341713e;

    /* renamed from: f */
    public final ArrayList f341714f;

    /* renamed from: g */
    public HashSet f341715g;

    public m(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f341712d = activity;
        this.f341713e = oh5.h.a(j.f341707d);
        this.f341714f = new ArrayList();
        this.f341715g = new HashSet();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        s25.j jVarA;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        ArrayList arrayList = this.f341714f;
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
            Map mapD = zs4.b.d(zu4.e.f447591a.f(arrayList2), l.f341711d);
            int i17 = 0;
            for (Object obj : listC) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                p3 p3Var = (p3) obj;
                d3 d3Var = (d3) ((LinkedHashMap) mapD).get(p3Var.l1());
                if (d3Var == null) {
                    d3Var = new d3(p3Var.l1());
                }
                d3 d3Var2 = d3Var;
                w25.e eVar = new w25.e(p3Var.F0(), p3Var.O0(), null, null, 0, 0, false, 124, null);
                s25.h hVar = s25.j.G;
                int i19 = s25.j.V;
                String strH1 = d3Var2.h1();
                kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                String id6 = hVar.a(strH1, i19, 0);
                Set set = b2.f314095a;
                boolean z16 = set != null && ((HashSet) set).contains(p3Var.l1());
                w25.d dVar2 = w25.e.f388676h;
                if (z16) {
                    int i26 = (32 & 32) != 0 ? i19 : 0;
                    AppCompatActivity activity = this.f341712d;
                    kotlin.jvm.internal.o.g(activity, "activity");
                    kotlin.jvm.internal.o.g(id6, "id");
                    jVarA = dVar2.a(activity, id6, d3Var2, i19, eVar, i26);
                    jVarA.f351547z = true;
                    jVarA.A = true;
                } else {
                    jVarA = dVar2.a(this.f341712d, id6, d3Var2, i19, eVar, (32 & 32) != 0 ? i19 : 0);
                }
                dVar.f335204c.add(jVarA);
                i17 = i18;
            }
        }
        us4.i.d(scope, null, new k(h2VarB, dVar, null), 1, null);
        return h2VarB;
    }

    @Override // qb3.f
    public int getPriority() {
        return 0;
    }

    @Override // qb3.f
    public void onCreate() throws Throwable {
        ArrayList arrayList = this.f341714f;
        arrayList.clear();
        d0 d0VarG = f2.K.g(b0.c(f2.L));
        lt4.a aVar = f2.Q;
        d0VarG.f300465d = aVar.m().b(aVar.j("message_fold"));
        d0VarG.f300467f = b0.c(new zu4.f());
        List listL = d0VarG.a().l(((ug0.l) ((oh5.n) this.f341713e).getValue()).L2());
        Iterator it = ((ArrayList) listL).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (n0.A(str, "@", false, 2, null)) {
                if (d3.d4(str)) {
                    arrayList.add(str);
                }
                it.remove();
            }
        }
        for (String str2 : zu4.e.f447591a.b(listL)) {
            if (!this.f341715g.contains(str2) && !n0.A(str2, ",", false, 2, null)) {
                arrayList.add(str2);
            }
        }
        m2.j("MicroMsg.RecentContactConversationDataSource", "onCreate blockList=" + this.f341715g + " contactListSize=" + arrayList.size(), null);
    }
}
