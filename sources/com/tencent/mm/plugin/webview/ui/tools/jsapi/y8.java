package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.ui.qc;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class y8 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b9 f175491e;

    public y8(gj4.y2 y2Var, b9 b9Var) {
        this.f175490d = y2Var;
        this.f175491e = b9Var;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException, NumberFormatException {
        gj4.y2 y2Var = this.f175490d;
        b9 b9Var = this.f175491e;
        if (i17 != -1) {
            b9Var.f174895a.j5(y2Var, "cancel", ph5.b1.d(new oh5.l("err_msg", "cancel")));
            return;
        }
        Object obj = ((HashMap) y2Var.f247333a).get("liteAppUuid");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "0";
        }
        long j16 = Long.parseLong(str);
        oh5.l[] lVarArr = {new oh5.l("bindMobile", nt0.w1.d())};
        b9Var.getClass();
        JSONObject jSONObject = new JSONObject();
        oh5.l lVar = lVarArr[0];
        jSONObject.put(lVar.f319907d.toString(), lVar.f319908e.toString());
        LiteAppCenter.publishGlobalEventToTopPage(j16, "onBindMobileChange", jSONObject);
        b9Var.f174895a.j5(y2Var, "ok", ph5.b1.d(new oh5.l("err_msg", "ok")));
    }
}
