package bi2;

import com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.f1;
import yc2.u1;

/* loaded from: classes9.dex */
public final class n extends c75.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f16325a;

    public n(x xVar) {
        this.f16325a = xVar;
    }

    @Override // c75.p
    public void b(Set recordsSet) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        x xVar = this.f16325a;
        m2.j(xVar.f16357g, "onExposeTimeRecorded: size = " + recordsSet.size(), null);
        Iterator it = recordsSet.iterator();
        while (it.hasNext()) {
            c75.j jVar = (c75.j) it.next();
            MMActivity activity = xVar.f16351a;
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            if (((qh2.w) zVar.a(activity).a(qh2.w.class)) != null) {
                c75.c cVar = jVar.f20381a;
                if (cVar instanceof vg2.b) {
                    JSONObject jSONObjectG = bh2.l.f15935a.g(cVar, xVar.f16354d, jVar.f20385e);
                    vg2.b bVar = cVar instanceof vg2.b ? (vg2.b) cVar : null;
                    if (bVar != null) {
                        yc2.d dVar = xVar.f16371u;
                        int i16 = jVar.f20385e;
                        u1 u1Var = u1.f434586f;
                        MMFinderFragment fragment = xVar.f16353c;
                        kotlin.jvm.internal.o.g(fragment, "fragment");
                        jz jzVar = (jz) zVar.b(fragment).a(jz.class);
                        if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
                            string = "";
                        }
                        String string2 = jSONObjectG.toString();
                        kotlin.jvm.internal.o.f(string2, "toString(...)");
                        dVar.g(bVar, i16, u1Var, string, "", string2);
                    }
                } else {
                    m2.s(xVar.f16357g, "handleExposeReport unknown feed:" + cVar, null);
                }
            }
        }
        rg2.i.f345709a.c(xVar.f16351a, recordsSet, Integer.valueOf(xVar.b()));
    }

    @Override // c75.p
    public void c(c75.j item) throws JSONException {
        kotlin.jvm.internal.o.g(item, "item");
        bh2.l lVar = bh2.l.f15935a;
        x xVar = this.f16325a;
        di2.a aVar = xVar.f16354d;
        int i16 = item.f20385e;
        c75.c cVar = item.f20381a;
        JSONObject jSONObjectG = lVar.g(cVar, aVar, i16);
        f1 f1Var = cVar instanceof f1 ? (f1) cVar : null;
        if (f1Var != null) {
            f1Var.f355337e = jSONObjectG;
        }
        rg2.i.f345709a.d(xVar.f16351a, item, jSONObjectG, Integer.valueOf(xVar.b()));
    }
}
