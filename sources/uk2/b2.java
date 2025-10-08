package uk2;

import android.content.Context;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.ui.nk;
import java.util.HashMap;
import md2.j4;
import org.json.JSONObject;
import qb2.ge;
import wq4.cu2;
import wq4.la0;
import wq4.vi2;
import x52.nl;
import zd2.c6;

/* loaded from: classes3.dex */
public final class b2 {

    /* renamed from: a */
    public static final b2 f373613a = new b2();

    public final String a(String url, long j16) {
        kotlin.jvm.internal.o.g(url, "url");
        if (wk5.n0.y(url, "?", false)) {
            return url + "&objectId=" + ah0.v.t(j16);
        }
        if (!(url.length() > 0)) {
            return url;
        }
        return url + "?objectId=" + ah0.v.t(j16);
    }

    public final HalfScreenConfig.ShareActionConfig b(tb2.e liveData, qd2.m0 data, la0 la0Var) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(data, "data");
        String str = ((zd2.v0) liveData.a(zd2.v0.class)).f444185n;
        long j16 = ((zd2.x0) liveData.a(zd2.x0.class)).f444313m;
        String str2 = ((zd2.x0) liveData.a(zd2.x0.class)).f444321u;
        cu2 cu2Var = data.f335606v;
        md2.w wVar = md2.w.f304256a;
        vi2 vi2VarE = wVar.e(str, j16, str2, cu2Var, ah0.v.t(((zd2.x0) liveData.a(zd2.x0.class)).f444317q.getLong(0)), la0Var);
        vi2VarE.set(17, ((zd2.v0) liveData.a(zd2.v0.class)).S2);
        String strH = wVar.h(vi2VarE);
        wVar.i(vi2VarE, "commodity_item", md2.w.d(wVar, vi2VarE, null, null, null, null, 30, null));
        return new HalfScreenConfig.ShareActionConfig(true, strH);
    }

    public final j11.w0 c(cu2 data, int i16, byte[] bArr, String setSceneNote, tb2.e eVar, boolean z16) {
        String string;
        String string2;
        String string3;
        HashMap map;
        HashMap map2;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(setSceneNote, "setSceneNote");
        la0 la0Var = z16 ? (la0) data.getCustom(9) : (la0) data.getCustom(8);
        if (la0Var != null && (string3 = la0Var.getString(0)) != null) {
            if (eVar != null && (map2 = ((c6) eVar.a(c6.class)).R) != null) {
                String string4 = la0Var.getString(2);
                if (string4 == null) {
                    string4 = "";
                }
                map2.put(string3, string4);
            }
            if (eVar != null && (map = ((c6) eVar.a(c6.class)).S) != null) {
                String string5 = la0Var.getString(3);
                if (string5 == null) {
                    string5 = "";
                }
                map.put(string3, string5);
            }
        }
        boolean z17 = la0Var != null && la0Var.getInteger(5) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLive.MiniProgramPayloadHelper", "showNavigationBar:" + z17, null);
        j11.w0 w0Var = new j11.w0();
        ge geVar = new ge();
        String string6 = data.getString(13);
        if (string6 == null) {
            string6 = "";
        }
        geVar.f334399d = string6;
        geVar.f334400e = data.getLong(0);
        geVar.f334403h = "";
        geVar.f334402g = FlattProperty.PROC_PUSH;
        geVar.f334408p = -1;
        geVar.f334409q = bArr;
        geVar.f334411s = z16;
        geVar.f334412t = !z16;
        w0Var.f275965i = geVar;
        if (la0Var == null || (string = la0Var.getString(0)) == null) {
            string = "";
        }
        w0Var.f275952b = string;
        if (la0Var == null || (string2 = la0Var.getString(1)) == null) {
            string2 = "";
        }
        w0Var.f275960f = string2;
        w0Var.f275967k = i16;
        w0Var.f275968l = setSceneNote;
        w0Var.G = new HalfScreenConfig(true, f373613a.e(), h21.z1.f258424d, false, null, false, null, z17 ? h21.a2.f258101e : h21.a2.f258102f, z16, z17, null, h21.f2.f258169d, !z17, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, j4.f304079a.h(la0Var), (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.d1), false, null, z16, 0, false, false, false, false, null, null, null, false, null, null, false, -1275075464, 2047, null);
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        JSONObject jSONObject = new JSONObject();
        String string7 = data.getString(27);
        if (string7 == null) {
            string7 = "";
        }
        jSONObject.put("cookies", string7);
        appBrandLaunchReferrer.f72894d = 1;
        appBrandLaunchReferrer.f72897g = jSONObject.toString();
        w0Var.f275975s = appBrandLaunchReferrer;
        return w0Var;
    }

    public final j11.w0 d(Context context, la0 page, int i16, byte[] locClickId, String setSceneNote, tb2.e eVar) {
        HashMap map;
        HashMap map2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(page, "page");
        kotlin.jvm.internal.o.g(locClickId, "locClickId");
        kotlin.jvm.internal.o.g(setSceneNote, "setSceneNote");
        String string = page.getString(0);
        if (string != null) {
            if (eVar != null && (map2 = ((c6) eVar.a(c6.class)).R) != null) {
                String string2 = page.getString(2);
                if (string2 == null) {
                    string2 = "";
                }
                map2.put(string, string2);
            }
            if (eVar != null && (map = ((c6) eVar.a(c6.class)).S) != null) {
                String string3 = page.getString(3);
                if (string3 == null) {
                    string3 = "";
                }
                map.put(string, string3);
            }
        }
        boolean z16 = page.getInteger(5) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLive.MiniProgramPayloadHelper", "getBundleFromPage showNavigationBar:" + z16, null);
        j11.w0 w0Var = new j11.w0();
        ge geVar = new ge();
        geVar.f334403h = "";
        geVar.f334402g = FlattProperty.PROC_PUSH;
        geVar.f334408p = -1;
        geVar.f334409q = locClickId;
        geVar.f334411s = false;
        geVar.f334412t = true;
        w0Var.f275965i = geVar;
        boolean z17 = geVar.f334411s;
        boolean z18 = geVar.f334412t;
        String string4 = page.getString(0);
        if (string4 == null) {
            string4 = "";
        }
        w0Var.f275952b = string4;
        String string5 = page.getString(1);
        w0Var.f275960f = string5 != null ? string5 : "";
        w0Var.f275967k = i16;
        w0Var.f275968l = setSceneNote;
        int iE = f373613a.e();
        h21.z1 z1Var = h21.z1.f258424d;
        w0Var.G = new HalfScreenConfig(true, iE, z1Var, true, new HalfScreenConfig.BackgroundShapeConfig(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.z_), true, true, false, false, 24, null), true, new HalfScreenConfig.CloseWhenClickEmptyAreaConfig(context.getClass().getName(), z1Var), z16 ? h21.a2.f258101e : h21.a2.f258102f, z17, z16, null, h21.f2.f258169d, !z16, z18, null, false, 0, null, 0, 0, 0, false, false, false, null, false, j4.f304079a.h(page), (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.d1), z17 && !z18, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -469777408, 2047, null);
        return w0Var;
    }

    public final int e() {
        float f16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y;
        if (com.tencent.mm.sdk.platformtools.a3.f181964e.getConfiguration().orientation == 2) {
            f16 = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
        }
        return (int) ((nl.f420402a.n() / 100.0f) * f16);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x032e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x032f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(android.content.Context r64, tb2.e r65, qd2.m0 r66, byte[] r67, boolean r68, kotlin.coroutines.Continuation r69) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 817
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.b2.f(android.content.Context, tb2.e, qd2.m0, byte[], boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x024c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(android.content.Context r69, tb2.e r70, qd2.m0 r71, kotlin.coroutines.Continuation r72) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.b2.g(android.content.Context, tb2.e, qd2.m0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(android.content.Context r76, tb2.e r77, qd2.m0 r78, kotlin.coroutines.Continuation r79) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1014
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.b2.h(android.content.Context, tb2.e, qd2.m0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(android.content.Context r16, tb2.e r17, qd2.m0 r18, boolean r19, kotlin.coroutines.Continuation r20) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.b2.i(android.content.Context, tb2.e, qd2.m0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(android.content.Context r62, tb2.e r63, qd2.m0 r64, byte[] r65, boolean r66, kotlin.coroutines.Continuation r67) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 712
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.b2.j(android.content.Context, tb2.e, qd2.m0, byte[], boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void k(j11.w0 bundle) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLive.MiniProgramPayloadHelper", "[appId:" + bundle.f275952b + ",path:" + bundle.f275960f + ",halfScreen:" + bundle.G.c() + ",scene:" + bundle.f275967k + ",sceneNote:" + bundle.f275968l + ",extraData:" + bundle.f275965i + ']', null);
    }
}
