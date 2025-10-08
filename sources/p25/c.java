package p25;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import gl.b2;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.r;
import lt4.d0;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.b0;
import ug0.l;
import us4.i;
import zk5.k0;

/* loaded from: classes.dex */
public final class c extends qb3.a {

    /* renamed from: d */
    public final AppCompatActivity f323966d;

    /* renamed from: e */
    public final g f323967e;

    /* renamed from: f */
    public final ArrayList f323968f;

    /* renamed from: g */
    public HashSet f323969g;

    public c(AppCompatActivity activity) {
        o.g(activity, "activity");
        this.f323966d = activity;
        this.f323967e = h.a(b.f323965d);
        this.f323968f = new ArrayList();
        this.f323969g = new HashSet();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public j a(i scope, qb3.c request) {
        o.g(scope, "scope");
        o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var = new k0();
        ArrayList arrayList = this.f323968f;
        int size = arrayList.size();
        ArrayList arrayList2 = dVar.f335204c;
        int i16 = request.f335199b;
        if (i16 < size) {
            int size2 = arrayList.size();
            int size3 = request.f335200c + i16;
            if (size2 > size3) {
                dVar.f335203b = true;
            } else {
                size3 = arrayList.size();
            }
            ArrayList arrayList3 = new ArrayList();
            while (i16 < size3) {
                arrayList3.add(arrayList.get(i16));
                i16++;
            }
            for (d3 d3Var : zu4.e.f447591a.f(arrayList3)) {
                if (((int) d3Var.f61774x2) == 0 || d3Var.v2()) {
                    m2.e("MicroMsg.SelectContactDataSource", "contactID:%s, isDeleteContact:%s", Integer.valueOf((int) d3Var.f61774x2), Boolean.valueOf(d3Var.v2()));
                } else {
                    u25.d dVar2 = new u25.d(null, null, 0, 0, 0, 0, null, false, 255, null);
                    s25.h hVar = s25.j.G;
                    int i17 = s25.j.V;
                    String strH1 = d3Var.h1();
                    o.f(strH1, "getUsername(...)");
                    arrayList2.add(u25.d.f369206i.a(this.f323966d, hVar.a(strH1, i17, 0), d3Var, i17, dVar2));
                }
            }
        }
        m2.j("MicroMsg.SelectContactDataSource", "dataList add size:%s", Integer.valueOf(arrayList2.size()));
        k0Var.g(dVar);
        return new r(k0Var);
    }

    @Override // qb3.f
    public int getPriority() {
        return 0;
    }

    @Override // qb3.f
    public void onCreate() {
        ArrayList arrayList = this.f323968f;
        arrayList.clear();
        boolean zA = com.tencent.mm.contact.d.f61766g.a();
        zu4.d dVar = zu4.e.f447591a;
        lt4.i iVarD = dVar.g().d(zA ? b2.R1.l(b0.c("0")) : b2.I1.t("'%@%'"));
        lt4.a aVar = b2.I1;
        lt4.i iVarD2 = iVarD.b(aVar.j("weixin")).d(b2.P1.i(0));
        d0 d0VarG = b2.G1.g(b0.c(aVar));
        d0VarG.f300464c = "MicroMsg.SelectContactDataSource";
        d0VarG.f300465d = iVarD2;
        d0VarG.f300467f = dVar.h();
        for (String str : d0VarG.a().l(((l) ((n) this.f323967e).getValue()).L2())) {
            if (!this.f323969g.contains(str)) {
                arrayList.add(str);
            }
        }
        m2.j("MicroMsg.SelectContactDataSource", "onCreate blockList=" + this.f323969g + " contactListSize=" + arrayList.size(), null);
    }
}
