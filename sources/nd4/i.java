package nd4;

import com.tencent.mm.repairer.config.voip.setting.RepairerConfigVoIPProfileReport;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import org.json.JSONException;
import org.json.JSONObject;
import yg.c1;

/* loaded from: classes11.dex */
public final class i {

    /* renamed from: c */
    public q2 f310420c;

    /* renamed from: d */
    public int f310421d;

    /* renamed from: e */
    public int f310422e;

    /* renamed from: f */
    public int f310423f;

    /* renamed from: g */
    public String f310424g;

    /* renamed from: a */
    public final x0 f310418a = y0.a(p1.f293216c);

    /* renamed from: b */
    public final oh5.g f310419b = oh5.h.b(oh5.i.f319905f, h.f310415d);

    /* renamed from: h */
    public final int f310425h = qy1.d.g().c(new RepairerConfigVoIPProfileReport());

    /* renamed from: i */
    public final oh5.g f310426i = oh5.h.a(new f(this));

    /* renamed from: j */
    public final List f310427j = new ArrayList();

    /* renamed from: k */
    public final List f310428k = new ArrayList();

    /* renamed from: l */
    public final List f310429l = new ArrayList();

    /* renamed from: m */
    public boolean f310430m = true;

    public final c1 a() {
        return (c1) this.f310426i.getValue();
    }

    public final e b() throws JSONException {
        d();
        y0.e(this.f310418a, null, 1, null);
        JSONObject jSONObjectE = e(this.f310427j);
        JSONObject jSONObjectE2 = e(this.f310428k);
        JSONObject jSONObjectE3 = e(this.f310429l);
        String strValueOf = this.f310430m ? String.valueOf(this.f310422e) : "0";
        String strValueOf2 = String.valueOf(this.f310423f);
        String strValueOf3 = String.valueOf(this.f310421d);
        String str = this.f310424g;
        if (str == null) {
            str = "";
        }
        return new e(jSONObjectE, jSONObjectE2, jSONObjectE3, strValueOf, strValueOf2, strValueOf3, str);
    }

    public final void c() {
        m2.j("MicroMsg.ProfilerMonitor", "startMonitor: " + this.f310420c, null);
        q2 q2Var = this.f310420c;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f310420c = kotlinx.coroutines.l.d(this.f310418a, null, null, new g(this, null), 3, null);
        c1 c1VarA = a();
        if (c1VarA != null && c1VarA.E()) {
            c1VarA.a();
            c1VarA.b();
        }
        c1 c1VarA2 = a();
        if (c1VarA2 != null) {
            c1VarA2.I();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nd4.i.d():void");
    }

    public final JSONObject e(List list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb6 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Number) next).intValue() < 30) {
                arrayList.add(next);
            }
        }
        sb6.append(arrayList.size());
        sb6.append("-");
        ArrayList<Number> arrayList2 = new ArrayList();
        for (Object obj : list) {
            int iIntValue = ((Number) obj).intValue();
            if (30 <= iIntValue && iIntValue < 48) {
                arrayList2.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Number number : arrayList2) {
            Integer numValueOf = Integer.valueOf((number.intValue() - 30) / 2);
            Object arrayList3 = linkedHashMap.get(numValueOf);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList3);
            }
            ((List) arrayList3).add(Integer.valueOf(number.intValue()));
        }
        for (int i16 = 0; i16 < 9; i16++) {
            List list2 = (List) linkedHashMap.get(Integer.valueOf(i16));
            sb6.append(list2 != null ? list2.size() : 0);
            sb6.append("-");
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list) {
            if (((Number) obj2).intValue() >= 48) {
                arrayList4.add(obj2);
            }
        }
        sb6.append(arrayList4.size());
        Integer num = (Integer) ph5.n0.k0(list);
        jSONObject.put("max", num != null ? num.intValue() : 0);
        Integer num2 = (Integer) ph5.n0.m0(list);
        jSONObject.put("min", num2 != null ? num2.intValue() : 0);
        jSONObject.put("distributed", sb6.toString());
        return jSONObject;
    }
}
