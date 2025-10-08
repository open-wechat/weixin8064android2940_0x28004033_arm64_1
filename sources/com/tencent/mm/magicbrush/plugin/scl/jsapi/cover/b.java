package com.tencent.mm.magicbrush.plugin.scl.jsapi.cover;

import android.graphics.Bitmap;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import j23.e0;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nk0.t;
import nk0.x;
import nk0.z;
import oh5.f0;
import oh5.n;
import org.json.JSONObject;
import p23.r0;
import pe0.h;
import pe0.k;
import pk0.c0;
import qk0.d;
import qy2.g;
import s65.a1;
import tk0.d0;
import tk0.s;
import wk0.i;
import wk0.m;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/magicbrush/plugin/scl/jsapi/cover/b;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/magicbrush/plugin/scl/jsapi/cover/MBJsApiOperateCanvasFirstSnapshot$IPCData;", "Loh5/f0;", "<init>", "()V", "mb-plugin-scl-impl_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
final class b implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        wk0.j jVar;
        String str;
        d dVar;
        f0 f0Var;
        MBJsApiOperateCanvasFirstSnapshot$IPCData mBJsApiOperateCanvasFirstSnapshot$IPCData = (MBJsApiOperateCanvasFirstSnapshot$IPCData) obj;
        if (mBJsApiOperateCanvasFirstSnapshot$IPCData == null) {
            m2.e("MicroMsg.MBJsApiOperateCanvasFirstSnapshot", "null data", null);
            return;
        }
        JSONObject jSONObject = new JSONObject(mBJsApiOperateCanvasFirstSnapshot$IPCData.f64656e);
        String strOptString = jSONObject.optString("frameSetId");
        String str2 = mBJsApiOperateCanvasFirstSnapshot$IPCData.f64655d;
        if (o.b(str2, "removeCoverView")) {
            ok0.r rVar2 = (ok0.r) n0.c(ok0.r.class);
            o.d(strOptString);
            x xVarDa = ((z) rVar2).da(strOptString);
            if (xVarDa != null) {
                a1.f(new t(xVarDa));
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.MBJsApiOperateCanvasFirstSnapshot", "cannot find frameset for ".concat(strOptString), null);
                return;
            }
            return;
        }
        if (!o.b(str2, "finishSnapshot")) {
            m2.e("MicroMsg.MBJsApiOperateCanvasFirstSnapshot", "unknown action " + str2, null);
            return;
        }
        String strOptString2 = jSONObject.optString("bizName");
        i iVar = (i) n0.c(i.class);
        String strOptString3 = jSONObject.optString("bizName");
        o.f(strOptString3, "optString(...)");
        o.d(strOptString);
        String strAa = ((m) iVar).aa(strOptString3, strOptString);
        r6 r6Var = new r6(z7.a(strAa));
        if (r6Var.m()) {
            r6Var.l();
            k kVar = new k(oj.g(), oj.f());
            kVar.f326718h = Bitmap.Config.ARGB_8888;
            String strGa = ((g) ((pe0.n0) n0.c(pe0.n0.class))).ga(new h(strAa), kVar);
            bv4.m mVarC = n0.c(pe0.n0.class);
            o.f(mVarC, "getService(...)");
            ct4.z zVar = new ct4.z();
            zVar.l("Common_ImageKey", strGa);
            zVar.l("Common_TempFolder", ((g) ((pe0.n0) mVarC)).Ba());
            zVar.l("Common_ImageViewRef", new zs4.c(null));
            zVar.l("Common_TargetPath", "");
            zVar.l("Common_BitmapOptions", kVar);
            oh5.g gVar = g.f340921d;
            zVar.l("Common_ImageViewRefMap", (HashMap) ((n) g.f340921d).getValue());
            zVar.l("Common_ForceRefresh", Boolean.TRUE);
            zVar.l("Common_StartTimestamp", Long.valueOf(SystemClock.elapsedRealtime()));
            zVar.l("Common_TargetPath", strAa);
            pe0.j.b(((g) ((pe0.n0) n0.c(pe0.n0.class))).sa(), zVar, null, 2, null);
            m2.j("MicroMsg.MBJsApiOperateCanvasFirstSnapshot", "force refresh local cover: ".concat(strAa), null);
        }
        String str3 = mBJsApiOperateCanvasFirstSnapshot$IPCData.f64658g;
        m2.j("MicroMsg.MBJsApiOperateCanvasFirstSnapshot", "rename ret: " + w6.y(str3, strAa, true) + ", src: " + str3 + ", dst: " + strAa, null);
        i iVar2 = (i) n0.c(i.class);
        o.d(strOptString2);
        m mVar = (m) iVar2;
        mVar.getClass();
        m2.j("MagicSclStartupCoverService", "finishCover instanceName:" + strOptString2 + " frameSetId:" + strOptString, null);
        ConcurrentHashMap concurrentHashMap = mVar.f392729f;
        if (concurrentHashMap == null || (jVar = (wk0.j) concurrentHashMap.get(strOptString2)) == null) {
            return;
        }
        c0 c0Var = (c0) jVar;
        StringBuilder sb6 = new StringBuilder("onStartUpCoverReady frameSetId:");
        sb6.append(strOptString);
        sb6.append(", preloadingMap.count:");
        ConcurrentHashMap concurrentHashMap2 = c0Var.E;
        sb6.append(concurrentHashMap2.size());
        String string = sb6.toString();
        String str4 = c0Var.f327863y;
        m2.j(str4, string, null);
        e0 e0Var = c0Var.f327887g;
        o.d(e0Var);
        String str5 = bl0.b.c(((r0) e0Var).f323881b) + '-' + strOptString;
        s sVar = (s) n0.c(s.class);
        String str6 = c0Var.f327862x.f337747a;
        pk0.k kVar2 = (pk0.k) concurrentHashMap2.get(str5);
        if (kVar2 == null || (dVar = kVar2.f327900a) == null || (str = dVar.f337756a) == null) {
            str = "";
        }
        ((d0) sVar).aa("preloadCover", "endFromScl", strOptString, str6, str, bl0.a.b(strOptString), "");
        concurrentHashMap2.remove(str5);
        if (concurrentHashMap2.isEmpty() && c0Var.H && !c0Var.f327897t) {
            m2.j(str4, "preload cover all finish, auto destroy biz and biz not active", null);
            c0Var.I();
        }
    }
}
