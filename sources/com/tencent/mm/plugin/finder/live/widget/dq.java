package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a72;
import wq4.qv3;
import wq4.rv3;

/* loaded from: classes3.dex */
public final class dq extends d72.b implements yo4.e, d72.e {

    /* renamed from: m, reason: collision with root package name */
    public b32.j1 f111613m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f111614n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f111615o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public static final boolean N3(dq dqVar, rv3 rv3Var, yo4.e eVar) {
        dqVar.getClass();
        if (!md2.k4.f304092a.A1()) {
            return false;
        }
        ((vb3.f) ((yo4.f) bv4.n0.c(yo4.f.class))).aa(6, rv3Var, false, eVar);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object O3(com.tencent.mm.plugin.finder.live.widget.dq r19, boolean r20, wq4.a72 r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.dq.O3(com.tencent.mm.plugin.finder.live.widget.dq, boolean, wq4.a72, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final a72 P3() {
        a72 a72Var;
        a72 a72Var2 = (a72) ((kotlinx.coroutines.flow.g3) ((zd2.z0) getStore().business(zd2.z0.class)).f444367n).getValue();
        if (a72Var2 != null) {
            return a72Var2;
        }
        d05.u uVar = d05.u.f207372a;
        if (((to2.c0) ((b32.i1) uVar.e(pp2.f5.class).c(b32.i1.class))).A3()) {
            a72Var = new a72();
            oh5.l lVarC3 = ((to2.c0) ((b32.i1) uVar.e(pp2.f5.class).c(b32.i1.class))).C3();
            a72Var.set(1, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
            a72Var.set(0, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        } else {
            a72Var = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostLocationWidget", "getLocation no permission", null);
        }
        return a72Var;
    }

    public final FinderLiveLocSingleTagLayout Q3() {
        FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout = (FinderLiveLocSingleTagLayout) F3(R.id.te9);
        if (finderLiveLocSingleTagLayout == null) {
            return null;
        }
        finderLiveLocSingleTagLayout.U = Boolean.TRUE;
        return finderLiveLocSingleTagLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object R3(boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            kotlinx.coroutines.r r0 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r10 = uh5.f.b(r10)
            r1 = 1
            r0.<init>(r10, r1)
            r0.j()
            d05.u r10 = d05.u.f207372a
            java.lang.Class<pp2.f5> r2 = pp2.f5.class
            d05.v r3 = r10.e(r2)
            java.lang.Class<b32.i1> r4 = b32.i1.class
            d05.c r3 = r3.c(r4)
            b32.i1 r3 = (b32.i1) r3
            to2.c0 r3 = (to2.c0) r3
            boolean r3 = r3.A3()
            java.lang.String r5 = "Finder.FinderLivePostLocationWidget"
            r6 = 0
            if (r3 != 0) goto L36
            java.lang.String r9 = "#requestLocationLikeByUser no permission"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r6)
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r6)
            r0.resumeWith(r9)
            goto Lce
        L36:
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r3 = r8.getStore()
            java.lang.Class<zd2.z0> r7 = zd2.z0.class
            androidx.lifecycle.c1 r3 = r3.business(r7)
            zd2.z0 r3 = (zd2.z0) r3
            kotlinx.coroutines.flow.i2 r3 = r3.f444367n
            kotlinx.coroutines.flow.g3 r3 = (kotlinx.coroutines.flow.g3) r3
            java.lang.Object r3 = r3.getValue()
            wq4.a72 r3 = (wq4.a72) r3
            if (r9 != 0) goto L79
            if (r3 == 0) goto L56
            r9 = 3
            java.lang.String r9 = r3.getString(r9)
            goto L57
        L56:
            r9 = r6
        L57:
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r9 == 0) goto L6c
            if (r3 == 0) goto L65
            r9 = 2
            java.lang.String r9 = r3.getString(r9)
            goto L66
        L65:
            r9 = r6
        L66:
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r9 != 0) goto L79
        L6c:
            java.lang.String r9 = "#requestLocationLikeByUser poi exist"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r6)
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r6)
            r0.resumeWith(r9)
            goto Lce
        L79:
            md2.k4 r9 = md2.k4.f304092a
            boolean r9 = r9.A1()
            if (r9 == 0) goto Lc7
            java.lang.String r9 = "#requestLocationLikeByUser begin"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r6)
            d05.v r9 = r10.e(r2)
            d05.c r9 = r9.c(r4)
            b32.i1 r9 = (b32.i1) r9
            to2.c0 r9 = (to2.c0) r9
            oh5.l r9 = r9.C3()
            wq4.rv3 r10 = new wq4.rv3
            r10.<init>()
            java.lang.Object r2 = r9.f319907d
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r10.f409327d = r2
            java.lang.Object r9 = r9.f319908e
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            r10.f409328e = r9
            r9 = 0
            r10.f409332i = r9
            r10.f409329f = r1
            com.tencent.mm.plugin.finder.live.widget.bq r9 = new com.tencent.mm.plugin.finder.live.widget.bq
            r9.<init>(r8, r0, r10)
            boolean r9 = N3(r8, r10, r9)
            if (r9 != 0) goto Lce
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r6)
            r0.resumeWith(r9)
            goto Lce
        Lc7:
            java.lang.Object r9 = kotlin.Result.m311constructorimpl(r6)
            r0.resumeWith(r9)
        Lce:
            java.lang.Object r9 = r0.i()
            uh5.a r10 = uh5.a.f373049d
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.dq.R3(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // yo4.e
    public void T1(String str, List list) throws JSONException {
        if (this.f111614n || this.f111615o) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostLocationWidget", "#onGetLbsLifes isDestroy=" + this.f111614n + " ignore=" + this.f111615o, null);
            return;
        }
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "get lbsLife fail", null);
            b32.j1 j1Var = this.f111613m;
            if (j1Var != null) {
                ((um2.b) j1Var).e();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "get lbsLife success", null);
        b32.j1 j1Var2 = this.f111613m;
        if (j1Var2 != null) {
            ((um2.b) j1Var2).e();
        }
        b32.j1 j1Var3 = this.f111613m;
        if (j1Var3 != null) {
            qv3 lbsLife = (qv3) ph5.n0.V(list);
            um2.b bVar = (um2.b) j1Var3;
            kotlin.jvm.internal.o.g(lbsLife, "lbsLife");
            oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
            float fFloatValue = ((Number) lVarC3.f319907d).floatValue();
            float fFloatValue2 = ((Number) lVarC3.f319908e).floatValue();
            if (bVar.f374334m) {
                bVar.f374335n = true;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    bVar.a().d();
                    fk2.k2.W(fk2.k2.f230402a, 0, bVar.f374331g, 0, 4, null);
                    return;
                }
                Intent intent = bVar.f374333i;
                if (intent == null) {
                    kotlin.jvm.internal.o.o("intent");
                    throw null;
                }
                intent.putExtra("saveLocation", true);
                Intent intent2 = bVar.f374333i;
                if (intent2 == null) {
                    kotlin.jvm.internal.o.o("intent");
                    throw null;
                }
                intent2.putExtra("get_poi_name", "");
                Intent intent3 = bVar.f374333i;
                if (intent3 == null) {
                    kotlin.jvm.internal.o.o("intent");
                    throw null;
                }
                intent3.putExtra("get_city", str == null ? "" : str);
                Intent intent4 = bVar.f374333i;
                if (intent4 == null) {
                    kotlin.jvm.internal.o.o("intent");
                    throw null;
                }
                intent4.putExtra("get_lat", fFloatValue2);
                Intent intent5 = bVar.f374333i;
                if (intent5 == null) {
                    kotlin.jvm.internal.o.o("intent");
                    throw null;
                }
                intent5.putExtra("get_lng", fFloatValue);
                Intent intent6 = bVar.f374333i;
                if (intent6 == null) {
                    kotlin.jvm.internal.o.o("intent");
                    throw null;
                }
                intent6.putExtra("get_poi_classify_type", lbsLife.f408535p);
                Intent intent7 = bVar.f374333i;
                if (intent7 == null) {
                    kotlin.jvm.internal.o.o("intent");
                    throw null;
                }
                intent7.putExtra("get_poi_classify_id", "");
                bVar.d(false);
                a72 a72Var = bVar.f374331g;
                if (a72Var != null) {
                    Bundle bundle = bVar.f374332h;
                    if (bundle == null) {
                        kotlin.jvm.internal.o.o("postData");
                        throw null;
                    }
                    bundle.putByteArray("post_location", a72Var.toByteArray());
                }
                bVar.a().setSuggestView(str);
                fk2.k2.W(fk2.k2.f230402a, 1, bVar.f374331g, 0, 4, null);
            }
        }
    }

    @Override // d72.e
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        if (i16 == 20000 && intent != null && md2.k4.f304092a.C1(getStore().getLiveRoomData())) {
            a72 a72Var = new a72();
            String stringExtra = intent.getStringExtra("get_poi_name");
            if (stringExtra == null) {
                stringExtra = "";
            }
            a72Var.set(3, stringExtra);
            String stringExtra2 = intent.getStringExtra("get_city");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            a72Var.set(2, stringExtra2);
            a72Var.set(1, Float.valueOf(intent.getFloatExtra("get_lat", 0.0f)));
            a72Var.set(0, Float.valueOf(intent.getFloatExtra("get_lng", 0.0f)));
            String stringExtra3 = intent.getStringExtra("get_poi_address");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            a72Var.set(4, stringExtra3);
            String stringExtra4 = intent.getStringExtra("get_poi_classify_id");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            a72Var.set(5, stringExtra4);
            if (((zd2.v0) getStore().business(zd2.v0.class)).W4()) {
                y62.m mVar = (y62.m) getStore().controller(y62.m.class);
                if (mVar != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(mVar.f431222p, "[onLocPickResult] loc = " + ah0.b0.g(a72Var), null);
                    ld2.u.p(mVar, null, null, new y62.l(mVar, a72Var, null), 3, null);
                    return;
                }
                return;
            }
            ((kotlinx.coroutines.flow.g3) ((zd2.z0) getStore().business(zd2.z0.class)).f444367n).i(a72Var);
            if (com.tencent.mm.sdk.platformtools.x8.K0(a72Var.getString(3)) && com.tencent.mm.sdk.platformtools.x8.K0(a72Var.getString(2))) {
                ((kotlinx.coroutines.flow.g3) ((zd2.z0) getStore().business(zd2.z0.class)).f444367n).i(null);
            }
            JSONObject jSONObject = new JSONObject();
            String stringExtra5 = intent.getStringExtra("get_poi_classify_id");
            if (stringExtra5 == null) {
                stringExtra5 = "";
            }
            jSONObject.put("poiClassifyId", stringExtra5);
            jSONObject.put("longitude", Float.valueOf(intent.getFloatExtra("get_lng", -1000.0f)));
            jSONObject.put("latitude", Float.valueOf(intent.getFloatExtra("get_lat", -85.0f)));
            String stringExtra6 = intent.getStringExtra("get_city");
            if (stringExtra6 == null) {
                stringExtra6 = "";
            }
            jSONObject.put("city", stringExtra6);
            String stringExtra7 = intent.getStringExtra("get_poi_name");
            jSONObject.put("poiname", stringExtra7 != null ? stringExtra7 : "");
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf(qaVar, 9L, jSONObject.toString(), null, 4, null);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("longitude", Float.valueOf(a72Var.getFloat(0)));
            jSONObject2.put("latitude", Float.valueOf(a72Var.getFloat(1)));
            jSONObject2.put("city", a72Var.getString(2));
            jSONObject2.put("poiName", a72Var.getString(3));
            jSONObject2.put("poiAddress", a72Var.getString(4));
            jSONObject2.put("poiClassifyId", a72Var.getString(5));
            jSONObject2.put("poiClassifyType", a72Var.getInteger(6));
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa.wf((pp2.qa) mVarC2, 66L, jSONObject2.toString(), null, 4, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ld2.u.p(this, null, null, new vp(this, null), 3, null);
        View viewF3 = F3(R.id.tea);
        if (viewF3 != null) {
            viewF3.setOnClickListener(new wp(this));
        }
        ld2.u.p(this, null, null, new yp(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f111613m = null;
    }
}
