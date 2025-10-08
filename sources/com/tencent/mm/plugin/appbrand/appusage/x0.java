package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import wq4.ii4;
import wq4.j24;
import wq4.jj3;
import wq4.kj3;
import wq4.l07;
import wq4.v20;
import wq4.w20;

/* loaded from: classes8.dex */
public class x0 extends k3 {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b1 f72220m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ yr.i f72221n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f72222o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f72223p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f72224q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Bundle f72225r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f72226s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f72227t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ c1 f72228u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(c1 c1Var, int i16, int i17, int i18, int i19, int i26, String str, ii4 ii4Var, j24 j24Var, String str2, b1 b1Var, yr.i iVar, int i27, int i28, boolean z16, Bundle bundle, long j16, boolean z17, long j17) {
        super(i16, i17, i18, i19, i26, str, ii4Var, j24Var, str2);
        this.f72228u = c1Var;
        this.f72220m = b1Var;
        this.f72221n = iVar;
        this.f72222o = i27;
        this.f72223p = i28;
        this.f72224q = z16;
        this.f72225r = bundle;
        this.f72226s = j16;
        this.f72227t = z17;
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public void v(final int i16, final int i17, final String str, final kj3 kj3Var, final com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        x0 x0Var;
        boolean z16;
        boolean z17;
        boolean z18;
        LinkedList linkedList;
        LinkedList linkedList2;
        boolean z19;
        Iterator it;
        if (rg0.j1.a()) {
            if (Thread.currentThread().getId() == rg0.j1.e().c()) {
                ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.appusage.x0$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f72229d.v(i16, i17, str, kj3Var, n1Var);
                    }
                });
                return;
            }
            if (kj3Var == null) {
                str2 = "null";
            } else {
                Locale locale = Locale.US;
                Object[] objArr = new Object[3];
                LinkedList linkedList3 = kj3Var.f403181e;
                objArr[0] = Integer.valueOf(linkedList3 == null ? -1 : linkedList3.size());
                LinkedList linkedList4 = kj3Var.f403182f;
                objArr[1] = Integer.valueOf(linkedList4 != null ? linkedList4.size() : -1);
                objArr[2] = Integer.valueOf(kj3Var.f403183g);
                str2 = String.format(locale, "%d %d %d", objArr);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryLogic[collection]", "onCgiBack, errType %d, errCode %d, errMsg %s, resp %s", Integer.valueOf(i16), Integer.valueOf(i17), str, str2);
            if (kj3Var == null) {
                b1 b1Var = this.f72220m;
                if (b1Var != null) {
                    b1Var.a(false, "cgi response is null");
                }
                yr.i iVar = this.f72221n;
                if (iVar != null) {
                    ((com.tencent.mm.plugin.taskbar.ui.y1) iVar).a(false, false);
                }
                x0Var = this;
            } else if (i16 == 0 && i17 == 0) {
                if ((this.f72222o & 4) > 0) {
                    f2[] f2VarArr = f2.f72023d;
                    com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                    com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_HAS_SEEN_NEARBY_SHOWCASE_BOOLEAN_SYNC;
                    if (!r2VarD.o(y2Var, false) && (kj3Var.f403183g & 8) > 0) {
                        rg0.j1.u().d().x(y2Var, Boolean.TRUE);
                    }
                }
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_HISTORY_HAS_MORE_BOOLEAN, Boolean.valueOf((kj3Var.f403183g & 4) > 0));
                int i18 = kj3Var.f403183g;
                int i19 = this.f72223p;
                if (rg0.j1.a()) {
                    com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
                    r0.f((i18 & 2) > 0, i19 != 4, "");
                    r2VarD2.x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_USAGE_RECORD_HAS_FAVORITE_BOOLEAN, Boolean.valueOf((i18 & 1) > 0));
                }
                if (x8.L0(kj3Var.f403182f)) {
                    x0Var = this;
                    b1 b1Var2 = x0Var.f72220m;
                    if (b1Var2 != null) {
                        b1Var2.a(true, "");
                    }
                } else {
                    f3 f3VarNa = h9.Na();
                    LinkedList linkedList5 = kj3Var.f403182f;
                    f3VarNa.getClass();
                    c3 c3Var = new c3();
                    LinkedList linkedList6 = new LinkedList();
                    LinkedList linkedList7 = new LinkedList();
                    long id6 = Thread.currentThread().getId();
                    ht4.i0 i0Var = f3VarNa.f72026e;
                    long jB = i0Var.b(id6);
                    Iterator it5 = linkedList5.iterator();
                    while (it5.hasNext()) {
                        l07 l07Var = (l07) it5.next();
                        if (x8.K0(l07Var.f403640d)) {
                            it = it5;
                        } else {
                            String str3 = l07Var.f403640d;
                            c3Var.field_brandId = str3;
                            it = it5;
                            c3Var.field_versionType = l07Var.f403642f;
                            c3Var.field_scene = 2;
                            String str4 = l07Var.f403647n;
                            c3Var.field_appPath = str4;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUsageStorage", "username:%s, field_appPath:%s", str3, str4);
                            d3 d3Var = f3VarNa.f72025d;
                            if (d3Var.get(c3Var, new String[0])) {
                                c3Var.field_updateTime = Math.max(l07Var.f403641e, c3Var.field_updateTime);
                                c3Var.field_usedInThirdPartyAppRecently = l07Var.f403644h;
                                c3Var.field_thirdPartyAppUsingDesc = l07Var.f403645i;
                                if (d3Var.update(c3Var, new String[0])) {
                                    linkedList7.add(String.valueOf(c3Var.field_recordId));
                                }
                                it5 = it;
                            } else {
                                c3Var.field_updateTime = l07Var.f403641e;
                                c3Var.field_usedInThirdPartyAppRecently = l07Var.f403644h;
                                c3Var.field_thirdPartyAppUsingDesc = l07Var.f403645i;
                                if (f3VarNa.R0(c3Var)) {
                                    linkedList6.add(String.valueOf(c3Var.field_recordId));
                                }
                            }
                        }
                        it5 = it;
                    }
                    i0Var.h(jB);
                    if (!x8.L0(linkedList6)) {
                        f3VarNa.doNotify("batch", 2, linkedList6);
                    }
                    if (!x8.L0(linkedList7)) {
                        f3VarNa.doNotify("batch", 3, linkedList7);
                    }
                    if (x8.L0(kj3Var.f403182f)) {
                        x0Var = this;
                    } else {
                        int iMin = ((l07) kj3Var.f403182f.getFirst()).f403641e;
                        Iterator it6 = kj3Var.f403182f.iterator();
                        while (it6.hasNext()) {
                            iMin = Math.min(iMin, ((l07) it6.next()).f403641e);
                        }
                        x0Var = this;
                        if (!x0Var.f72224q && iMin > 0) {
                            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_HISTORY_LIST_PAGING_LAST_SERVER_MIN_UPDATE_TIME_LONG, Long.valueOf(iMin));
                        }
                    }
                    a3.a(x0Var.f72223p, x0Var.f72225r, kj3Var.f403182f, new y0(x0Var));
                }
                x2.i(x0Var.f72223p, i16, i17, str, (com.tencent.mm.modelbase.o) n1Var.getReqResp(), Long.valueOf(x0Var.f72226s));
                if (x0Var.f72227t) {
                    int i26 = x0Var.f72223p;
                    com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) n1Var.getReqResp();
                    Long lValueOf = Long.valueOf(x0Var.f72226s);
                    yr.i iVar2 = x0Var.f72221n;
                    if (oVar == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandCommonUsedAppLogic", "onResp, NULL CommReqResp", null);
                        if (iVar2 != null) {
                            ((com.tencent.mm.plugin.taskbar.ui.y1) iVar2).a(false, false);
                        }
                    } else if ((((jj3) oVar.f66620a.f66594a).f402434e & 8) == 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandCommonUsedAppLogic", "onResp, condition not fetch handle common used_list", null);
                        if (iVar2 != null) {
                            ((com.tencent.mm.plugin.taskbar.ui.y1) iVar2).a(false, false);
                        }
                    } else {
                        kj3 kj3Var2 = (kj3) oVar.f66621b.f66604a;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "onParseResp, errType %d, errCode %d, errMsg %s, ticket %s", Integer.valueOf(i16), Integer.valueOf(i17), str, lValueOf);
                        j0.f72069h = false;
                        if (i16 != 0 || i17 != 0 || kj3Var2 == null || h9.Ma(l0.class) == null) {
                            z17 = true;
                            z18 = false;
                        } else {
                            v20 v20Var = kj3Var2.f403185i;
                            if (v20Var == null || (linkedList2 = v20Var.f412165d) == null || linkedList2.size() <= 0) {
                                v20 v20Var2 = kj3Var2.f403185i;
                                if (v20Var2 == null || !((linkedList = v20Var2.f412165d) == null || linkedList.size() == 0)) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "fetch common used data fail", null);
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "clean common used data", null);
                                    ((l0) h9.Ma(l0.class)).x0(null, lValueOf, true, i26, null);
                                    j0.a(null);
                                }
                                z17 = true;
                                z18 = false;
                            } else {
                                w20 w20Var = kj3Var2.f403185i.f412166e;
                                if (w20Var != null) {
                                    z19 = w20Var.f413087g;
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "server return refreshImmediately:%b", Boolean.valueOf(z19));
                                } else {
                                    z19 = true;
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "update common used data refreshImmediately:%b\uff0cupdate_loading_wait_ms\uff1a%d", Boolean.valueOf(z19), Integer.valueOf(kj3Var2.f403185i.f412166e.f413090m));
                                if (!z19) {
                                    j0.f72069h = true;
                                }
                                ((l0) h9.Ma(l0.class)).x0(kj3Var2.f403185i.f412165d, lValueOf, z19, i26, new h0(iVar2, z19));
                                j0.a(kj3Var2.f403185i.f412166e);
                                z18 = z19;
                                z17 = false;
                            }
                            j0.f72075n = x8.i1();
                            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_COMMON_USE_LAST_REQUEST_TIME_LONG, Long.valueOf(j0.f72075n));
                        }
                        if (iVar2 != null && z17) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "ljd stopLoading", null);
                            ((com.tencent.mm.plugin.taskbar.ui.y1) iVar2).a(z18, j0.f72069h);
                        }
                    }
                }
            } else {
                x0Var = this;
                b1 b1Var3 = x0Var.f72220m;
                if (b1Var3 != null) {
                    z16 = false;
                    b1Var3.a(false, "cgi errorType:" + i16 + " errorCode:" + i17 + " errMsg:" + str);
                } else {
                    z16 = false;
                }
                yr.i iVar3 = x0Var.f72221n;
                if (iVar3 != null) {
                    ((com.tencent.mm.plugin.taskbar.ui.y1) iVar3).a(z16, z16);
                }
            }
            x0Var.f72228u.doNotify("batch", 3, Long.valueOf(x0Var.f72226s));
        }
    }
}
