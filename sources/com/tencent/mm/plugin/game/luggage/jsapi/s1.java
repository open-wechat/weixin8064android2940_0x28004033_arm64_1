package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public class s1 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "launchGameVideoEditor";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        String strOptString = bVar.f443392b.f380908c.optString("videoUrl");
        String strOptString2 = bVar.f443392b.f380908c.optString("thumbUrl");
        String strOptString3 = bVar.f443392b.f380908c.optString("appId");
        int iOptInt = bVar.f443392b.f380908c.optInt("sourceSceneId");
        if (x8.K0(strOptString)) {
            bVar.c("invalid_videoUrl", null);
            return;
        }
        vt2.v1 v1Var = (vt2.v1) bv4.n0.c(vt2.v1.class);
        Context context = ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).f443406d;
        ((rv2.x3) v1Var).getClass();
        rv2.x3.aa(context, 5, null, strOptString3, null, strOptString, strOptString2, true, null, x41.g.CTRL_INDEX, null, iOptInt);
        ((MMActivity) ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).f443406d).mmSetOnActivityResultCallback(new r1(this, bVar));
    }
}
