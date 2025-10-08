package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.v9;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z implements v9 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f175492d;

    /* renamed from: e */
    public final /* synthetic */ gj4.y2 f175493e;

    public z(gj4.j jVar, gj4.y2 y2Var) {
        this.f175492d = jVar;
        this.f175493e = y2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
        if (a0.f174847e == i16) {
            gj4.y2 y2Var = this.f175493e;
            gj4.j jVar = this.f175492d;
            if (i17 == 0) {
                gj4.g gVar = jVar.f247399d;
                String str = y2Var.f247558c;
                a0 a0Var = a0.f174846d;
                gVar.c(str, "createAvatar:cancel", null);
                return;
            }
            if (intent == null) {
                gj4.g gVar2 = jVar.f247399d;
                String str2 = y2Var.f247558c;
                a0 a0Var2 = a0.f174846d;
                gVar2.c(str2, "createAvatar:fail", null);
                return;
            }
            int intExtra = intent.getIntExtra(gl.d4.COL_ID, -1);
            String stringExtra = intent.getStringExtra("desc");
            if (stringExtra == null) {
                stringExtra = "";
            }
            String stringExtra2 = intent.getStringExtra("nickname");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            String stringExtra3 = intent.getStringExtra("avatarurl");
            String str3 = stringExtra3 != null ? stringExtra3 : "";
            if (stringExtra2.length() > 0) {
                if (str3.length() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(gl.d4.COL_ID, intExtra);
                    jSONObject.put("nickname", stringExtra2);
                    jSONObject.put("url", str3);
                    jSONObject.put("desc", stringExtra);
                    Map mapD = ph5.b1.d(new oh5.l("avatarInfo", jSONObject));
                    gj4.g gVar3 = jVar.f247399d;
                    String str4 = y2Var.f247558c;
                    a0 a0Var3 = a0.f174846d;
                    gVar3.c(str4, "createAvatar:ok", mapD);
                    return;
                }
            }
            gj4.g gVar4 = jVar.f247399d;
            String str5 = y2Var.f247558c;
            a0 a0Var4 = a0.f174846d;
            gVar4.c(str5, "createAvatar:fail", null);
        }
    }
}
