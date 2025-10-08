package sz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class l1 extends qb3.a {

    /* renamed from: d */
    public final AppCompatActivity f359903d;

    /* renamed from: e */
    public final String f359904e;

    /* renamed from: f */
    public final ArrayList f359905f;

    public l1(AppCompatActivity activity, String labelId) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(labelId, "labelId");
        this.f359903d = activity;
        this.f359904e = labelId;
        new ArrayList();
        this.f359905f = new ArrayList();
        oh5.h.a(k1.f359899d);
        new HashSet();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        zk5.k0 k0Var = new zk5.k0();
        ArrayList arrayList = this.f359905f;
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
            for (d3 d3Var : zu4.e.f447591a.f(arrayList2)) {
                if (d3Var.u2()) {
                    u25.d dVar2 = new u25.d(null, null, 0, 0, 0, 0, null, false, 255, null);
                    s25.h hVar = s25.j.G;
                    String strH1 = d3Var.h1();
                    kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                    int i17 = s25.j.V;
                    dVar.f335204c.add(u25.d.f369206i.a(this.f359903d, hVar.a(strH1, i17, 0), d3Var, i17, dVar2));
                }
            }
        }
        k0Var.g(dVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }

    @Override // qb3.f
    public int getPriority() {
        return 1;
    }

    @Override // qb3.f
    public void onCreate() {
        ArrayList arrayListO2 = kz2.r.aa().o2(this.f359904e);
        if (arrayListO2 != null) {
            ArrayList arrayList = this.f359905f;
            arrayList.clear();
            arrayList.addAll(arrayListO2);
        }
    }
}
