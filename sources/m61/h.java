package m61;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import gl.d4;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 107;
    private static final String NAME = "showActionSheet";

    /* renamed from: g */
    public static g f302790g;

    public static void C(Context context, i1 i1Var, String str) {
        TextView textView = new TextView(context);
        textView.setHeight(is4.a.f(context, R.dimen.dj));
        textView.setGravity(17);
        textView.setTextColor(context.getResources().getColor(R.color.jj));
        textView.setTextSize(0, is4.a.h(context, R.dimen.b3));
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        int iB = is4.a.b(context, 18);
        textView.setPadding(iB, 0, iB, 0);
        textView.setText(str);
        i1Var.r(textView, false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 == null) {
            m2.s("MicroMsg.JsApiShowActionSheet", "invoke JsApi JsApiShowActionSheet failed, current page view is null.", null);
            t8Var.a(i16, o("fail"));
            return;
        }
        int iOptInt = jSONObject.optInt(d4.COL_ID, -1);
        String strA = ue.e.a(jSONObject, "alertText");
        m2.j("MicroMsg.JsApiShowActionSheet", "invoke, alertText: " + strA, null);
        String strOptString = jSONObject.optString("itemList");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(strOptString);
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                arrayList.add((String) jSONArray.get(i17));
            }
            t8Var.p(new f(this, t8Var, p5VarL0, iOptInt, strA, jSONObject, arrayList, i16));
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiShowActionSheet", e16.getMessage(), null);
            t8Var.a(i16, o("fail"));
        }
    }
}
