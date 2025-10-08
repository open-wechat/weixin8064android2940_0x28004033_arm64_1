package ol2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dh.t0;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import yg.c1;
import yg.o2;

/* loaded from: classes11.dex */
public final class m implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f320498a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f320499b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f320500c;

    public m(o oVar, Map map, c1 c1Var) {
        this.f320498a = oVar;
        this.f320499b = map;
        this.f320500c = c1Var;
    }

    @Override // dh.t0
    public void accept(Object obj) throws JSONException {
        o2 o2Var = (o2) obj;
        o oVar = this.f320498a;
        float fC = oVar.c();
        JSONObject jSONObject = new JSONObject();
        float f16 = o2Var.f436477d / 1000.0f;
        xg.b bVar = this.f320500c.f436320l;
        int i16 = bVar != null ? bVar.f423241e : 0;
        int i17 = bVar != null ? bVar.f423242f : 0;
        String str = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(f16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        jSONObject.put("c_record_seconds", Float.valueOf(Float.parseFloat(str)));
        jSONObject.put("c_charging_rate", i16);
        jSONObject.put("c_un_charging_rate", i17);
        bh.g gVar = (bh.g) o2Var.f436476c;
        String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(gVar.d())}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        jSONObject.put("c_total", Float.valueOf(Float.parseFloat(str2)));
        String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15850t.f436542a}, 1));
        kotlin.jvm.internal.o.f(str3, "format(...)");
        jSONObject.put("c_idle", Float.valueOf(Float.parseFloat(str3)));
        String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15840o.f436542a}, 1));
        kotlin.jvm.internal.o.f(str4, "format(...)");
        jSONObject.put("c_flash_light", Float.valueOf(Float.parseFloat(str4)));
        String str5 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15836m.f436542a}, 1));
        kotlin.jvm.internal.o.f(str5, "format(...)");
        jSONObject.put("c_sensors", Float.valueOf(Float.parseFloat(str5)));
        String str6 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15834l.f436542a}, 1));
        kotlin.jvm.internal.o.f(str6, "format(...)");
        jSONObject.put("c_gps", Float.valueOf(Float.parseFloat(str6)));
        String str7 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15826h.f436542a}, 1));
        kotlin.jvm.internal.o.f(str7, "format(...)");
        jSONObject.put("c_wake_lock", Float.valueOf(Float.parseFloat(str7)));
        String str8 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15832k.f436542a}, 1));
        kotlin.jvm.internal.o.f(str8, "format(...)");
        jSONObject.put("c_blue_tooth", Float.valueOf(Float.parseFloat(str8)));
        String str9 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15846r.f436542a}, 1));
        kotlin.jvm.internal.o.f(str9, "format(...)");
        jSONObject.put("c_screen", Float.valueOf(Float.parseFloat(str9)));
        String str10 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15824g.f436542a}, 1));
        kotlin.jvm.internal.o.f(str10, "format(...)");
        jSONObject.put("c_cpu", Float.valueOf(Float.parseFloat(str10)));
        String str11 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15838n.f436542a}, 1));
        kotlin.jvm.internal.o.f(str11, "format(...)");
        jSONObject.put("c_camera", Float.valueOf(Float.parseFloat(str11)));
        String str12 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15828i.f436542a}, 1));
        kotlin.jvm.internal.o.f(str12, "format(...)");
        jSONObject.put("c_mobile", Float.valueOf(Float.parseFloat(str12)));
        String str13 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15830j.f436542a}, 1));
        kotlin.jvm.internal.o.f(str13, "format(...)");
        jSONObject.put("c_wifi", Float.valueOf(Float.parseFloat(str13)));
        String str14 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15842p.f436542a}, 1));
        kotlin.jvm.internal.o.f(str14, "format(...)");
        jSONObject.put("c_audio", Float.valueOf(Float.parseFloat(str14)));
        String str15 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15844q.f436542a}, 1));
        kotlin.jvm.internal.o.f(str15, "format(...)");
        jSONObject.put("c_video", Float.valueOf(Float.parseFloat(str15)));
        String str16 = String.format("%.2f", Arrays.copyOf(new Object[]{gVar.f15848s.f436542a}, 1));
        kotlin.jvm.internal.o.f(str16, "format(...)");
        jSONObject.put("c_system", Float.valueOf(Float.parseFloat(str16)));
        String str17 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(oVar.f320507e)}, 1));
        kotlin.jvm.internal.o.f(str17, "format(...)");
        jSONObject.put("c_start_battery", Float.valueOf(Float.parseFloat(str17)));
        String str18 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fC)}, 1));
        kotlin.jvm.internal.o.f(str18, "format(...)");
        jSONObject.put("c_end_battery", Float.valueOf(Float.parseFloat(str18)));
        oVar.b(jSONObject, this.f320499b);
        m2.j("PowerConsumptionEasyCollector", "#compositor done. duration=" + gVar.f436353a + ", json=" + jSONObject, null);
        ((ll2.i) ((ac5.n) n0.c(ac5.n.class))).da(oVar.f320503a, jSONObject);
    }
}
