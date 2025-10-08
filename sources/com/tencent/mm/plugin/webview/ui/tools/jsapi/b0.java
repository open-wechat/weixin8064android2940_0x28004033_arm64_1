package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.util.Base64;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.wxmm.v2helper;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class b0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f174873d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f174874e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f174875f;

    static {
        b0 b0Var = new b0();
        f174873d = b0Var;
        je.a.a(b0Var);
        f174874e = com.tencent.mm.vfs.q7.b("luckymoney") + '/';
        f174875f = "23000/wxpaylibpag.wasm";
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String str;
        byte[] bArrO;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPackagesResource", "handled, params: " + msg.f247333a, null);
        Object obj = msg.f247333a.get("fromLocale");
        String string = obj != null ? obj.toString() : null;
        Object obj2 = msg.f247333a.get("subtype");
        String string2 = obj2 != null ? obj2.toString() : null;
        Object obj3 = msg.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_FILENAME);
        String string3 = obj3 != null ? obj3.toString() : null;
        boolean z16 = string == null || string.length() == 0;
        String str2 = f174874e;
        gj4.g gVar = env.f247399d;
        if (z16 || !kotlin.jvm.internal.o.b("true", string)) {
            if (!(string2 == null || string2.length() == 0)) {
                if (!(string3 == null || string3.length() == 0)) {
                    str = str2 + string2 + '/' + string3;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPackagesResource", "fail\uff1asubtype.isNullOrEmpty() || filename.isNullOrEmpty()", null);
            gVar.c(msg.f247558c, "getPackagesResource:fail invalid subtype or filename", null);
            return true;
        }
        str = str2 + f174875f;
        long jL = com.tencent.mm.vfs.w6.l(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPackagesResource", "getPagFromFile\uff0cpath\uff1a" + str + " fileLength\uff1a " + jL, null);
        if (jL <= 0 || jL >= 4194304 || (bArrO = com.tencent.mm.vfs.w6.O(str, 0, -1)) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPackagesResource", "fail\uff1ano file", null);
            gVar.c(msg.f247558c, "getPackagesResource:fail no file", null);
            return true;
        }
        HashMap map = new HashMap();
        String strEncodeToString = Base64.encodeToString(bArrO, 0);
        kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        map.put("file", strEncodeToString);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetPackagesResource", "success\uff1aget file", null);
        gVar.c(msg.f247558c, "getPackagesResource:ok", map);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return v2helper.EMethodSetCarplayOff;
    }

    @Override // gj4.q2
    public String c() {
        return "getPackagesResource";
    }
}
