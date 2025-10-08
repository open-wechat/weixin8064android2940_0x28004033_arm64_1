package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCString;

@ve0.a
/* loaded from: classes.dex */
public class BaseSearchWebViewUI$$d implements com.tencent.mm.ipcinvoker.i<Bundle, IPCString> {
    private BaseSearchWebViewUI$$d() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        int i16;
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("key_image_path");
        int i17 = bundle.getInt("key_img_source");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "MMOpenCameraTask, chooseFilePath = " + string + ", source = " + i17, null);
        switch (i17) {
            case 18:
            case 20:
                i16 = 6;
                break;
            case 19:
            case 21:
                i16 = 7;
                break;
            default:
                i16 = 0;
                break;
        }
        try {
            if (((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ma(11, 0)) {
                ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).aa(com.tencent.mm.sdk.platformtools.a3.f181960a, 11, i16, string);
            } else {
                mh4.c1 c1Var = new mh4.c1();
                c1Var.f305043b = com.tencent.mm.sdk.platformtools.a3.f181960a;
                c1Var.f305048g = string;
                c1Var.f305050i = 100;
                c1Var.f305045d = i17;
                ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ma(c1Var);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.BaseSearchWebViewUI", "doOpenCamera fail, ex = " + e16, null);
        }
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
