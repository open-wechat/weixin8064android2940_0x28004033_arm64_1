package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import com.tencent.mm.autogen.events.DoFavoriteEvent;

/* loaded from: classes3.dex */
class s1 implements com.tencent.mm.ipcinvoker.j {
    private s1() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        vz1.d4 d4Var = (vz1.d4) bv4.n0.c(vz1.d4.class);
        String string = bundle.getString("image_path", "");
        ((com.tencent.mm.pluginsdk.model.y1) d4Var).getClass();
        com.tencent.mm.pluginsdk.model.x1.g(doFavoriteEvent, 1, string);
        doFavoriteEvent.e();
        bundle.putInt("fav_simple_img_result", doFavoriteEvent.f51438h.f212683a);
        rVar.a(bundle);
    }
}
