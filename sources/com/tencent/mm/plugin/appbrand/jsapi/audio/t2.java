package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gl.d4;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t2 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 33;
    public static final String NAME = "playVoice";

    /* renamed from: h */
    public static String f74821h;

    /* renamed from: g */
    public JsApiStartPlayVoice$StartPlayVoice f74822g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        String strOptString = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, null);
        String strOptString2 = jSONObject.optString(d4.COL_LOCALID);
        boolean z16 = x8.f182599a;
        if (strOptString == null) {
            strOptString = strOptString2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiStartPlayVoice", "doPlayVoice, appId : %s, localId : %s", t8Var.getAppId(), strOptString);
        if (x8.K0(strOptString)) {
            t8Var.a(i16, o("fail_missing arguments"));
            return;
        }
        r6 absoluteFile = t8Var.getFileSystem().getAbsoluteFile(strOptString);
        p5 p5VarL0 = t8Var.l0();
        if (absoluteFile == null || !absoluteFile.m() || p5VarL0 == null) {
            t8Var.a(i16, o("fail"));
            return;
        }
        nt0.i2 i2VarC = nt0.k2.d().c("JsApi@" + p5VarL0.hashCode(), true);
        com.tencent.mm.plugin.appbrand.jsapi.v n2Var = (com.tencent.mm.plugin.appbrand.jsapi.v) i2VarC.c("onBackgroundListener", null);
        if (n2Var == null) {
            n2Var = new n2(this, p5VarL0);
            i2VarC.i("onBackgroundListener", n2Var);
        }
        p5VarL0.x(n2Var);
        if (((com.tencent.mm.plugin.appbrand.jsapi.w) i2VarC.c("onDestroyListener", null)) == null) {
            o2 o2Var = new o2(this, p5VarL0);
            i2VarC.i("onDestroyListener", o2Var);
            p5VarL0.f(o2Var);
        }
        if (this.f74822g == null) {
            this.f74822g = new JsApiStartPlayVoice$StartPlayVoice(this, t8Var, i16);
        }
        if (f74821h != null) {
            HashMap map = new HashMap();
            map.put(d4.COL_LOCALID, this.f74822g.f74655i);
            t8Var.a(this.f74822g.f74654h, r("fail", map));
            return;
        }
        JsApiStartPlayVoice$StartPlayVoice jsApiStartPlayVoice$StartPlayVoice = this.f74822g;
        jsApiStartPlayVoice$StartPlayVoice.f74652f = this;
        jsApiStartPlayVoice$StartPlayVoice.f74653g = t8Var;
        jsApiStartPlayVoice$StartPlayVoice.f74654h = i16;
        jsApiStartPlayVoice$StartPlayVoice.f74655i = strOptString;
        jsApiStartPlayVoice$StartPlayVoice.f74656m = absoluteFile.o();
        this.f74822g.d();
        f74821h = strOptString;
    }
}
