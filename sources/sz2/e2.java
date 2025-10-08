package sz2;

import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import r53.i3;

/* loaded from: classes.dex */
public final class e2 extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f359850d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f359851e;

    public e2(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359850d = activity;
        new ArrayList();
        this.f359851e = new ArrayList();
        oh5.h.a(d2.f359846d);
        new HashSet();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        ft4.f stateCenter;
        x25.l0 l0Var;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        zk5.k0 k0Var = new zk5.k0();
        ArrayList arrayList = this.f359851e;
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
            ArrayList<h3> arrayList2 = new ArrayList();
            while (i16 < size3) {
                arrayList2.add(arrayList.get(i16));
                i16++;
            }
            for (h3 h3Var : arrayList2) {
                u25.b bVar = new u25.b(null, null, 0, 0, 0, 0, null, false, 255, null);
                s25.h hVar = s25.j.G;
                String strValueOf = String.valueOf(h3Var.field_labelID);
                int i17 = s25.j.V;
                String id6 = hVar.a(strValueOf, i17, 0);
                String labelId = String.valueOf(h3Var.field_labelID);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(h3Var.field_labelName);
                sb6.append('(');
                List listJ = ((kz2.b) lz2.a.a()).j(String.valueOf(h3Var.field_labelID));
                sb6.append(listJ != null ? listJ.size() : 0);
                sb6.append(')');
                String labelName = sb6.toString();
                AppCompatActivity activity = this.f359850d;
                kotlin.jvm.internal.o.g(activity, "activity");
                kotlin.jvm.internal.o.g(id6, "id");
                kotlin.jvm.internal.o.g(labelId, "labelId");
                kotlin.jvm.internal.o.g(labelName, "labelName");
                s25.j jVar = new s25.j(id6, i17, labelId, labelName, bVar, 0, 32, null);
                ArrayList arrayList3 = new ArrayList();
                List listJ2 = ((kz2.b) lz2.a.a()).j(labelId);
                if (listJ2 != null) {
                    if (!(!x8.L0(listJ2))) {
                        listJ2 = null;
                    }
                    if (listJ2 != null) {
                        int i18 = 0;
                        for (Object obj : listJ2) {
                            int i19 = i18 + 1;
                            if (i18 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n((String) obj, true);
                            if (d3VarN != null && !x8.K0(d3VarN.K0())) {
                                String strK0 = d3VarN.K0();
                                kotlin.jvm.internal.o.f(strK0, "getContactLabelIds(...)");
                                if (wk5.n0.y(strK0, labelId, false)) {
                                    if (TextUtils.isEmpty(d3VarN.S0())) {
                                        arrayList3.add(d3VarN.y0());
                                    } else {
                                        arrayList3.add(d3VarN.S0());
                                    }
                                }
                            }
                            i18 = i19;
                        }
                    }
                }
                String strC1 = x8.c1(arrayList3, ",");
                kotlin.jvm.internal.o.f(strC1, "listToString(...)");
                jVar.k(strC1);
                if ((activity instanceof BaseMvvmActivity) && (stateCenter = ((BaseMvvmActivity) activity).getStateCenter()) != null && (l0Var = (x25.l0) stateCenter.getState()) != null) {
                    jVar.f351545x = l0Var.e();
                    String str = jVar.f351530f;
                    jVar.f351544w = l0Var.f(str);
                    jVar.f351543v = l0Var.d(str);
                }
                jVar.D = true;
                jVar.C = true;
                dVar.f335204c.add(jVar);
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
        ArrayList arrayListM1 = kz2.r.aa().m1();
        if (arrayListM1 != null) {
            ArrayList arrayList = this.f359851e;
            arrayList.clear();
            arrayList.addAll(arrayListM1);
        }
    }
}
