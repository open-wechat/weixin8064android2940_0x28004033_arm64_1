package com.tencent.mm.plugin.appbrand.backgroundfetch;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.launching.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import nt0.kc;
import wq4.ac;
import wq4.bc;
import wq4.ez4;
import wq4.y07;
import wq4.z07;

/* loaded from: classes8.dex */
public class f implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72405a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f72406b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f72407c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f72408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y07 f72409e;

    public f(int i16, o0 o0Var, long j16, u1 u1Var, y07 y07Var) {
        this.f72405a = i16;
        this.f72406b = o0Var;
        this.f72407c = j16;
        this.f72408d = u1Var;
        this.f72409e = y07Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(final int i16, final int i17, final String str, final com.tencent.mm.modelbase.o oVar) {
        int i18;
        String str2;
        x2 x2VarJ;
        o0 o0Var;
        if (Thread.currentThread().getId() == rg0.j1.e().c()) {
            ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.backgroundfetch.f$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f72410d.a(i16, i17, str, oVar);
                }
            });
            return;
        }
        int i19 = (i16 == 0 && i17 == 0 && oVar != null && (oVar.f66621b.f66604a instanceof z07)) ? 1 : 0;
        if (this.f72405a != 0 || (o0Var = this.f72406b) == null) {
            i18 = i19;
        } else {
            o0Var.f72463p = System.currentTimeMillis() - this.f72407c;
            this.f72406b.f72466s = System.currentTimeMillis();
            o0 o0Var2 = this.f72406b;
            o0Var2.f72467t = i19;
            if (i19 != 0) {
                LinkedList linkedList = ((z07) oVar.f66621b.f66604a).f415675d;
                o0Var2.f72468u = linkedList != null ? linkedList.size() : 0;
            }
            o0 o0Var3 = this.f72406b;
            if (o0Var3.f72462o == 0) {
                o0Var3.f72462o = o0Var3.f72459l + o0Var3.f72460m + o0Var3.f72461n;
            }
            if (o0Var3.f72464q == 0) {
                o0Var3.f72464q = o0Var3.f72462o + o0Var3.f72463p;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            i18 = i19;
            g0Var.kvStat(35253, g0Var.w(o0Var3.f72448a, o0Var3.f72449b, o0Var3.f72450c, Integer.valueOf(o0Var3.f72451d), Integer.valueOf(o0Var3.f72452e), Integer.valueOf(o0Var3.f72453f), Integer.valueOf(o0Var3.f72454g), o0Var3.f72455h, Integer.valueOf(o0Var3.f72456i), Integer.valueOf(o0Var3.f72457j), Integer.valueOf(o0Var3.f72458k), Long.valueOf(o0Var3.f72459l), Long.valueOf(o0Var3.f72460m), Long.valueOf(o0Var3.f72461n), Long.valueOf(o0Var3.f72462o), Long.valueOf(o0Var3.f72463p), Long.valueOf(o0Var3.f72464q), Long.valueOf(o0Var3.f72465r), Long.valueOf(o0Var3.f72466s), Integer.valueOf(o0Var3.f72467t), Integer.valueOf(o0Var3.f72468u)));
        }
        ac acVar = null;
        if (i18 == 0) {
            m2.e("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "batchFetchDataInternal, batch fetch data fail:request fail", null);
            u1 u1Var = this.f72408d;
            int i26 = this.f72405a;
            ((t0) u1Var).getClass();
            m2.e("MicroMsg.AppBrand.DefaultBackgroundFetchDataCallback", "cgi fail, type(%d)", Integer.valueOf(i26));
            return;
        }
        z07 z07Var = (z07) oVar.f66621b.f66604a;
        LinkedList linkedList2 = z07Var.f415675d;
        if (linkedList2 == null || linkedList2.isEmpty()) {
            m2.e("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "batchFetchDataInternal, batch fetch data fail:data is null", null);
            u1 u1Var2 = this.f72408d;
            int i27 = this.f72405a;
            ((t0) u1Var2).getClass();
            m2.e("MicroMsg.AppBrand.DefaultBackgroundFetchDataCallback", "cgi fail, type(%d)", Integer.valueOf(i27));
            return;
        }
        m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "batchFetchDataInternal, batch fetch data success", null);
        u1 u1Var3 = this.f72408d;
        LinkedList<bc> linkedList3 = z07Var.f415675d;
        LinkedList<ac> linkedList4 = this.f72409e.f414822d;
        t0 t0Var = (t0) u1Var3;
        t0Var.getClass();
        if (linkedList3 == null || linkedList3.isEmpty()) {
            return;
        }
        for (bc bcVar : linkedList3) {
            if (bcVar == null || x8.K0(bcVar.f395444d) || linkedList4 == null || linkedList4.isEmpty()) {
                acVar = acVar;
            } else {
                for (ac acVar2 : linkedList4) {
                    if (bcVar.f395444d.equalsIgnoreCase(acVar2.f394613d)) {
                        break;
                    }
                }
                acVar2 = acVar;
            }
            if (bcVar.f395446f != 0 || acVar2 == null) {
                m2.s("MicroMsg.AppBrand.DefaultBackgroundFetchDataCallback", "cgi success, but app(%s) failed to fetch data", bcVar.f395444d);
                acVar = null;
            } else if (x8.K0(bcVar.f395444d) || x8.K0(bcVar.f395445e)) {
                acVar = null;
                m2.s("MicroMsg.AppBrand.DefaultBackgroundFetchDataCallback", "handleBackgroundFetchData fail, no username or data in response", null);
            } else {
                long jC = kc.c();
                String str3 = bcVar.f395444d;
                String str4 = bcVar.f395445e;
                int i28 = acVar2.f394614e;
                ez4 ez4Var = acVar2.f394615f;
                Object string = (ez4Var == null || !ez4Var.hasSet(0)) ? acVar : acVar2.f394615f.getString(0);
                ez4 ez4Var2 = acVar2.f394615f;
                Object string2 = (ez4Var2 == null || !ez4Var2.hasSet(1)) ? acVar : acVar2.f394615f.getString(1);
                ez4 ez4Var3 = acVar2.f394615f;
                int integer = (ez4Var3 == null || !ez4Var3.hasSet(2)) ? 1000 : acVar2.f394615f.getInteger(2);
                int i29 = bcVar.f395447g;
                String str5 = string2;
                String str6 = string;
                if (((s1) bv4.n0.c(s1.class)).g3(str3, i28, str4, str6, str5, integer, jC, i29)) {
                    if (!x8.K0(acVar2.f394617h)) {
                        AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel = new AppBrandBackgroundFetchDataParcel();
                        appBrandBackgroundFetchDataParcel.f72360d = str3;
                        appBrandBackgroundFetchDataParcel.f72361e = i28;
                        appBrandBackgroundFetchDataParcel.f72364h = str4;
                        appBrandBackgroundFetchDataParcel.f72362f = str6;
                        appBrandBackgroundFetchDataParcel.f72363g = str5;
                        appBrandBackgroundFetchDataParcel.f72365i = integer;
                        appBrandBackgroundFetchDataParcel.f72366m = jC;
                        appBrandBackgroundFetchDataParcel.f72367n = i29;
                        m2.j("MicroMsg.AppBrand.DefaultBackgroundFetchDataCallback", "handleBackgroundFetchData success, send data event to app(%s), appId:%s, updateTime:%d", acVar2.f394613d, acVar2.f394617h, Long.valueOf(jC));
                        if (!TextUtils.isEmpty(t0Var.f72477a) && (x2VarJ = x2.j((str2 = t0Var.f72477a))) != null) {
                            x2VarJ.f80471v1 = appBrandBackgroundFetchDataParcel;
                            m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "stashBackFetchDataResponseForInstanceId, instanceId:%s, appId:%s, updateTime:%d", str2, x2VarJ.f80462r, Long.valueOf(appBrandBackgroundFetchDataParcel.f72366m));
                        }
                        com.tencent.mm.plugin.appbrand.ipc.j0.b(acVar2.f394617h, appBrandBackgroundFetchDataParcel);
                    }
                    acVar = null;
                } else {
                    acVar = null;
                    m2.e("MicroMsg.AppBrand.DefaultBackgroundFetchDataCallback", "handleBackgroundFetchData fail, save data fail", null);
                }
            }
        }
    }
}
