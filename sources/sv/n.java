package sv;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes.dex */
public final class n extends bv4.w implements xj.k {
    public final void aa(Context context, JSONObject jSONObject, List list, xj.j jVar) throws JSONException {
        r3 r3VarG = r3.g(context, context.getString(R.string.ggd), false, 3, null);
        r3VarG.show();
        m2.j("MircoMsg.BizPublishImageExternalService", "parseData, publishScene: " + jSONObject.optString("publishScene"), null);
        ((h) ((xj.i) n0.c(xj.i.class))).aa(context, new m(r3VarG, jVar, jSONObject, this, list, context));
    }
}
