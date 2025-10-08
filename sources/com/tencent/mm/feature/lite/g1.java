package com.tencent.mm.feature.lite;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;

/* loaded from: classes6.dex */
final class g1 implements com.tencent.mm.ipcinvoker.j {
    private g1() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException, UnsupportedEncodingException {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("url", "");
        String string2 = bundle.getString("extInfo", "");
        m2.j("MicroMsg.LiteAppFeatureService", "OpenGameLiteAppTask, url: " + string + ", extInfo: " + string2, null);
        vt2.l1 l1Var = (vt2.l1) bv4.n0.c(vt2.l1.class);
        Context context = a3.f181960a;
        f1 f1Var = new f1(this, rVar);
        ((com.tencent.mm.plugin.game.p0) l1Var).getClass();
        if (context == null) {
            context = a3.f181960a;
        }
        com.tencent.mm.plugin.game.model.r0 r0Var = new com.tencent.mm.plugin.game.model.r0();
        r0Var.f131993e = string;
        r0Var.jump_url = string;
        aw2.f.s(context, r0Var, "", string2, f1Var);
    }
}
