package t81;

import android.graphics.Bitmap;
import c71.q1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.math.BigInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class z implements kf.b {

    /* renamed from: a */
    public final nb1.c f362350a;

    /* renamed from: b */
    public p003if.f f362351b;

    /* renamed from: c */
    public final w81.a f362352c;

    /* renamed from: d */
    public String f362353d;

    /* renamed from: e */
    public final r11.f f362354e = new y(this);

    public z() {
        u81.g gVar = (u81.g) bv4.n0.c(u81.g.class);
        if (gVar != null) {
            this.f362350a = new com.tencent.mm.plugin.appbrand.report.f1((com.tencent.mm.plugin.appbrand.report.g1) gVar);
        }
        this.f362352c = a();
    }

    public w81.a a() {
        return new w81.a();
    }

    public final kf.f b() {
        p003if.f fVar = this.f362351b;
        if (fVar != null) {
            return fVar.f269651o;
        }
        return null;
    }

    public boolean c(m71.e eVar) {
        return true;
    }

    public void d(ze.f fVar, m71.e eVar, String str) throws JSONException {
        p003if.f fVar2;
        kf.e eVar2;
        q1 q1Var;
        boolean zC = c(eVar);
        long jI0 = (!zC || (q1Var = (q1) bv4.n0.c(q1.class)) == null) ? 0L : q1Var.i0(str, 0L, Database.DictDefaultMatchValue);
        if (jI0 < 0) {
            jI0 = 0;
        }
        m2.j("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "onVideoPathChanged, videoPath:%s, cachedSize:%s, isSupportGetCachedBytes: %b", str, Long.valueOf(jI0), Boolean.valueOf(zC));
        if (zC && (fVar2 = this.f362351b) != null && (eVar2 = fVar2.f269647i) != null) {
            b0 b0Var = (b0) eVar2;
            b0Var.getClass();
            try {
                JSONObject jSONObjectB = b0Var.b();
                jSONObjectB.put("preloadSize", jI0);
                b0Var.a(new k0(null), jSONObjectB);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandVideoEventHandler", "onXWebVideoPreloadedMetaData fail", e16);
            }
        }
        kf.f fVarB = b();
        w81.a aVar = this.f362352c;
        aVar.getClass();
        if (eVar == null || fVarB == null || x8.K0(str)) {
            return;
        }
        q0 q0Var = (q0) fVarB;
        q0Var.a(1234L, 10L, 1L, false);
        if (jI0 > 0) {
            q0Var.a(1234L, 11L, 1L, false);
            q0Var.a(1234L, 13L, BigInteger.valueOf(jI0).divide(w81.a.f389791b).longValue(), false);
        }
        w81.c cVar = aVar.f389792a;
        cVar.getClass();
        if (x8.K0(str)) {
            cVar.f389794a = "";
        } else {
            cVar.f389794a = str.length() > 512 ? str.substring(0, 512) : str;
        }
        cVar.f389797d = jI0;
    }

    public final void e(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        m2.j("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "bitmap recycle " + bitmap.toString(), null);
        bitmap.recycle();
    }

    public void f(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
    }

    public void g(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
    }
}
