package u81;

import com.tencent.mm.sdk.platformtools.m2;
import java.math.BigDecimal;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class a0 extends y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f371309a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c1 c1Var) {
        super(c1Var);
        this.f371309a = c1Var;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("get position  fail");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : "");
        m2.e("MicroMsg.VideoCast.VideoCastController", sb6.toString(), null);
        x xVar = new x(a.f371307m);
        c1 c1Var = this.f371309a;
        c1Var.f371329n.d();
        c1.a(c1Var, xVar);
    }

    @Override // v21.a
    public void b(w21.e response) throws JSONException {
        String str;
        String str2;
        int i16;
        kotlin.jvm.internal.o.g(response, "response");
        Map map = response.f388636b;
        if (map == null || map.isEmpty() || !map.containsKey("RelTime") || !map.containsKey("TrackDuration")) {
            return;
        }
        String str3 = ((w21.a) ph5.c1.g(map, "RelTime")).f388628a;
        String str4 = ((w21.a) ph5.c1.g(map, "TrackDuration")).f388628a;
        m2.j("MicroMsg.VideoCast.VideoCastController", "getProgressTimeMs: relTime = " + str3 + ", duration =  " + str4, null);
        t81.j jVar = t81.u.f362323l;
        int iB = (int) jVar.b(str3);
        int iB2 = (int) jVar.b(str4);
        c1 c1Var = this.f371309a;
        c1Var.f371324i = iB;
        t81.g gVar = (t81.g) c1Var.f371317b;
        gVar.getClass();
        m2.j("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "onVideoTimeUpdate: currentPosition = " + iB + " duration = " + iB2, null);
        try {
            if (Math.abs(iB - gVar.f362295a) < 250) {
                str = str4;
                str2 = "MicroMsg.VideoCast.VideoCastController";
                i16 = iB2;
            } else {
                gVar.f362295a = iB;
                str = str4;
                str2 = "MicroMsg.VideoCast.VideoCastController";
                double d16 = 1000;
                double d17 = (iB2 * 1.0d) / d16;
                i16 = iB2;
                try {
                    double dDoubleValue = new BigDecimal((iB * 1.0d) / d16).setScale(3, 4).doubleValue();
                    JSONObject jSONObjectB = gVar.b();
                    jSONObjectB.put("type", "DLNA");
                    jSONObjectB.put("position", dDoubleValue);
                    jSONObjectB.put("duration", d17);
                    gVar.a(new t81.e(), jSONObjectB);
                } catch (JSONException e16) {
                    e = e16;
                    m2.e("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "OnXWebVideoTimeUpdate fail", e);
                    int i17 = (int) ((iB / i16) * 100);
                    t81.g gVar2 = (t81.g) c1Var.f371317b;
                    gVar2.getClass();
                    m2.j("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "onVideoProgress: " + i17, null);
                    JSONObject jSONObjectB2 = gVar2.b();
                    jSONObjectB2.put("buffered", i17);
                    jSONObjectB2.put("type", "DLNA");
                    gVar2.a(new t81.d(), jSONObjectB2);
                    StringBuilder sb6 = new StringBuilder("get position success, relTime: ");
                    t81.j jVar2 = t81.u.f362323l;
                    sb6.append((int) jVar2.b(str3));
                    sb6.append(" duration: ");
                    sb6.append((int) jVar2.b(str));
                    m2.j(str2, sb6.toString(), null);
                }
            }
        } catch (JSONException e17) {
            e = e17;
            str = str4;
            str2 = "MicroMsg.VideoCast.VideoCastController";
            i16 = iB2;
        }
        int i172 = (int) ((iB / i16) * 100);
        t81.g gVar22 = (t81.g) c1Var.f371317b;
        gVar22.getClass();
        m2.j("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "onVideoProgress: " + i172, null);
        try {
            JSONObject jSONObjectB22 = gVar22.b();
            jSONObjectB22.put("buffered", i172);
            jSONObjectB22.put("type", "DLNA");
            gVar22.a(new t81.d(), jSONObjectB22);
        } catch (JSONException e18) {
            m2.e("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "OnXWebVideoProgress fail", e18);
        }
        StringBuilder sb62 = new StringBuilder("get position success, relTime: ");
        t81.j jVar22 = t81.u.f362323l;
        sb62.append((int) jVar22.b(str3));
        sb62.append(" duration: ");
        sb62.append((int) jVar22.b(str));
        m2.j(str2, sb62.toString(), null);
    }
}
