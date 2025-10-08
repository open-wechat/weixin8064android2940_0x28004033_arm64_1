package u81;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class x0 implements tn5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f371438e;

    public x0(c1 c1Var, x xVar) {
        this.f371437d = c1Var;
        this.f371438e = xVar;
    }

    @Override // tn5.a
    public final void call() throws JSONException {
        String str;
        t81.u uVar;
        String str2;
        int i16;
        int iIntValue;
        boolean z16;
        c1 c1Var = this.f371437d;
        c1Var.getClass();
        StringBuilder sb6 = new StringBuilder("handleBroadcast: ");
        x xVar = this.f371438e;
        sb6.append(xVar.f371435a.name());
        m2.j("MicroMsg.VideoCast.VideoCastController", sb6.toString(), null);
        int iOrdinal = xVar.f371435a.ordinal();
        t21.j jVar = t21.j.Stopped;
        e4 e4Var = c1Var.f371329n;
        e4 e4Var2 = c1Var.f371326k;
        e4 e4Var3 = c1Var.f371331p;
        t81.u uVar2 = c1Var.f371318c;
        g gVar = c1Var.f371322g;
        kf.a aVar = c1Var.f371317b;
        k1 k1Var = c1Var.f371320e;
        switch (iOrdinal) {
            case 5:
                t21.h hVarB = k1Var.b();
                t21.j jVar2 = t21.j.Playing;
                hVarB.f360321e.f360333a = jVar2;
                if (e4Var3.e()) {
                    c1Var.f371330o = false;
                    str = "";
                    uVar = uVar2;
                    e4Var3.c(5000L, 5000L);
                } else {
                    str = "";
                    uVar = uVar2;
                }
                k1Var.b().f360321e.f360333a = jVar2;
                e4Var2.d();
                c1Var.f371325j = true;
                t81.g gVar2 = (t81.g) aVar;
                gVar2.getClass();
                try {
                    gVar2.f362295a = 0;
                    JSONObject jSONObjectB = gVar2.b();
                    jSONObjectB.put("timeStamp", System.currentTimeMillis());
                    jSONObjectB.put("type", "DLNA");
                    gVar2.a(new t81.c(), jSONObjectB);
                } catch (JSONException e16) {
                    m2.e("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "OnXWebVideoPlay fail", e16);
                }
                e4Var.c(1000L, 1000L);
                uVar.c(true);
                gVar2.e(true);
                Iterator it = k1Var.f371372d.iterator();
                while (it.hasNext()) {
                    i iVar = (i) it.next();
                    t21.c cVar = iVar.f371349a.f360317a;
                    String str3 = cVar != null ? cVar.f360311i : null;
                    t21.c cVar2 = k1Var.b().f360317a;
                    if (kotlin.jvm.internal.o.b(str3, cVar2 != null ? cVar2.f360311i : null)) {
                        iVar.f371352d = false;
                        iVar.f371351c = true;
                        iVar.f371350b = true;
                    }
                }
                Iterator it5 = k1Var.f371373e.iterator();
                while (it5.hasNext()) {
                    i iVar2 = (i) it5.next();
                    t21.c cVar3 = iVar2.f371349a.f360317a;
                    String str4 = cVar3 != null ? cVar3.f360311i : null;
                    t21.c cVar4 = k1Var.b().f360317a;
                    if (kotlin.jvm.internal.o.b(str4, cVar4 != null ? cVar4.f360311i : null)) {
                        iVar2.f371352d = false;
                        iVar2.f371351c = true;
                        iVar2.f371350b = true;
                    }
                }
                di5.a aVar2 = k1Var.f371374f;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
                di5.a aVar3 = c1Var.f371327l;
                if (aVar3 != null) {
                    ((k0) aVar3).invoke();
                    str2 = null;
                    c1Var.f371327l = null;
                } else {
                    str2 = null;
                }
                int i17 = c1Var.f371319d;
                if (i17 == 3) {
                    if (gVar != null) {
                        t21.c cVar5 = k1Var.b().f360317a;
                        t21.c cVar6 = k1Var.b().f360317a;
                        String str5 = cVar6 != null ? cVar6.f360310h : str2;
                        if (str5 == null) {
                            str5 = str;
                        }
                        ((com.tencent.mm.plugin.appbrand.report.g1) gVar).fa(true, str, str5, c1Var.f371319d);
                    }
                } else if (i17 == 5 || i17 == 8) {
                    if (gVar != null) {
                        g.x1(gVar, true, null, null, i17, 6, null);
                    }
                } else if (i17 == 8 && gVar != null) {
                    g.x1(gVar, true, null, null, i17, 6, null);
                }
                c1Var.f371319d = -1;
                break;
            case 6:
                t21.h hVarB2 = k1Var.b();
                t21.j jVar3 = t21.j.Paused;
                hVarB2.f360321e.f360333a = jVar3;
                k1Var.b().f360321e.f360333a = jVar3;
                t81.g gVar3 = (t81.g) aVar;
                gVar3.getClass();
                m2.j("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "onVideoPause: ", null);
                try {
                    JSONObject jSONObjectB2 = gVar3.b();
                    jSONObjectB2.put("type", "DLNA");
                    gVar3.a(new t81.b(), jSONObjectB2);
                } catch (JSONException e17) {
                    m2.e("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "OnXWebVideoPause fail", e17);
                }
                uVar2.c(true);
                break;
            case 7:
                k1Var.b().f360321e.f360333a = jVar;
                k1Var.b().f360321e.f360333a = jVar;
                t81.g gVar4 = (t81.g) aVar;
                gVar4.getClass();
                m2.j("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "onVideoEnded: ", null);
                try {
                    JSONObject jSONObjectB3 = gVar4.b();
                    jSONObjectB3.put("type", "DLNA");
                    gVar4.a(new t81.a(), jSONObjectB3);
                } catch (JSONException e18) {
                    m2.e("MicroMsg.SameLayer.AppBrandVideoCastEventHandler", "OnXWebVideoEnded fail", e18);
                }
                uVar2.c(false);
                break;
            case 8:
                Object obj = xVar.f371436b;
                if (obj != null && (obj instanceof Integer)) {
                    m2.j("MicroMsg.VideoCast.VideoCastController", "Receive Action : Volume = " + ((Integer) obj).intValue(), null);
                    break;
                }
                break;
            case 9:
                Object obj2 = xVar.f371436b;
                if (obj2 != null && (obj2 instanceof Boolean)) {
                    m2.j("MicroMsg.VideoCast.VideoCastController", "Receive Action : Mute = " + ((Boolean) obj2).booleanValue(), null);
                    break;
                }
                break;
            case 11:
                if (k1Var.b().f360321e.f360333a != jVar) {
                    ((t81.g) aVar).e(false);
                    k1Var.b().f360321e.f360333a = jVar;
                    Iterator it6 = k1Var.f371372d.iterator();
                    while (it6.hasNext()) {
                        i iVar3 = (i) it6.next();
                        t21.c cVar7 = iVar3.f371349a.f360317a;
                        String str6 = cVar7 != null ? cVar7.f360311i : null;
                        t21.c cVar8 = k1Var.b().f360317a;
                        if (kotlin.jvm.internal.o.b(str6, cVar8 != null ? cVar8.f360311i : null)) {
                            iVar3.f371352d = false;
                            iVar3.f371351c = false;
                            iVar3.f371350b = true;
                        }
                    }
                    Iterator it7 = k1Var.f371373e.iterator();
                    while (it7.hasNext()) {
                        i iVar4 = (i) it7.next();
                        t21.c cVar9 = iVar4.f371349a.f360317a;
                        String str7 = cVar9 != null ? cVar9.f360311i : null;
                        t21.c cVar10 = k1Var.b().f360317a;
                        if (kotlin.jvm.internal.o.b(str7, cVar10 != null ? cVar10.f360311i : null)) {
                            iVar4.f371352d = false;
                            iVar4.f371351c = false;
                            iVar4.f371350b = true;
                        }
                    }
                    di5.a aVar4 = k1Var.f371374f;
                    if (aVar4 != null) {
                        aVar4.invoke();
                    }
                    Object obj3 = xVar.f371436b;
                    if (obj3 == null || !(obj3 instanceof Integer)) {
                        i16 = 3;
                        iIntValue = -1;
                    } else {
                        iIntValue = ((Integer) obj3).intValue();
                        i16 = 3;
                    }
                    if (iIntValue == i16) {
                        if (gVar != null) {
                            t21.c cVar11 = k1Var.b().f360317a;
                            t21.c cVar12 = k1Var.b().f360317a;
                            String str8 = cVar12 != null ? cVar12.f360310h : null;
                            if (str8 == null) {
                                str8 = "";
                            }
                            z16 = false;
                            ((com.tencent.mm.plugin.appbrand.report.g1) gVar).fa(false, "", str8, iIntValue);
                        }
                        k1Var.b().h();
                        k1Var.b().i();
                        k1Var.b().f360324h = null;
                        uVar2.c(z16);
                        e4Var.d();
                        e4Var3.d();
                        e4Var2.d();
                        break;
                    } else if ((iIntValue == 5 || iIntValue == 8) && gVar != null) {
                        g.x1(gVar, false, null, null, iIntValue, 6, null);
                    }
                    z16 = false;
                    k1Var.b().h();
                    k1Var.b().i();
                    k1Var.b().f360324h = null;
                    uVar2.c(z16);
                    e4Var.d();
                    e4Var3.d();
                    e4Var2.d();
                }
                break;
        }
    }
}
