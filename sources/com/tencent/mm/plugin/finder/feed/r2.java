package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class r2 extends y42.o {
    @Override // y42.k
    public JSONObject o(y42.l0 infoEx) throws JSONException {
        View viewN;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        JSONObject jSONObjectO = super.o(infoEx);
        if (jSONObjectO == null) {
            jSONObjectO = new JSONObject();
        }
        try {
            c75.s0 s0Var = this.f429586a;
            int i16 = 1;
            if (!((s0Var == null || (viewN = s0Var.n(R.id.sy_)) == null || viewN.getVisibility() != 0) ? false : true)) {
                i16 = 0;
            }
            jSONObjectO.put("phase", i16);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderCollectionJumperViewHandler", e16, "message: %s", e16.getMessage());
        }
        return jSONObjectO;
    }
}
