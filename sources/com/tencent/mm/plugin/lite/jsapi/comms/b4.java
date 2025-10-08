package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b4 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        String strOptString = jSONObject.optString(gl.d4.COL_USERNAME);
        boolean zOptBoolean = jSONObject.optBoolean("halfPage", false);
        Intent intent = new Intent();
        try {
            intent.putExtra("nextAnimIn", s03.w.a(jSONObject));
            intent.putExtra("currentAnimOut", s03.w.b(jSONObject));
            Context contextC = c();
            if (!(contextC instanceof AppCompatActivity) && !(contextC instanceof Activity) && !(contextC instanceof FragmentActivity)) {
                intent.addFlags(268435456);
            }
            if (strOptString == null || strOptString.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiProfile", "profile fail, username is null", null);
                this.f134947f.a("username is null");
                return;
            }
            if (x8.K0(strOptString)) {
                com.tencent.mm.ipcinvoker.w0.c(true, new x3(this, contextC));
                this.f134947f.a("fail");
                return;
            }
            if (!rg0.j1.b().n()) {
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiProfile", "have to login", null);
                return;
            }
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strOptString, true);
            if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
                d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().g0(strOptString);
            }
            String strOptString2 = jSONObject.optString("profileReportInfo");
            if (!x8.K0(strOptString2)) {
                intent.putExtra("key_add_contact_report_info", strOptString2);
            }
            if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
                com.tencent.mm.ipcinvoker.w0.c(true, new a4(this, contextC, strOptString, intent, zOptBoolean));
                return;
            }
            intent.putExtra("Contact_User", d3VarN.h1());
            if (d3VarN.o2()) {
                intent.putExtra("Contact_Scene", 42);
            }
            y(contextC, zOptBoolean, intent);
            this.f134947f.b();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("LiteAppJsApiProfile", e16, "parse json", new Object[0]);
            this.f134947f.a("exception");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }

    public final void y(Context context, boolean z16, Intent intent) {
        if (!z16 || !(context instanceof FragmentActivity)) {
            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, s3.j.a(context, R.anim.f34659c6, R.anim.f34573p).toBundle());
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        DialogFragment dialogFragmentAa = ((av.o) ((yt.a3) bv4.n0.c(yt.a3.class))).aa(fragmentActivity, intent, null, 0);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).d1(dialogFragmentAa);
        dialogFragmentAa.show(fragmentActivity.getSupportFragmentManager(), "BizContactInfoDialogFragment");
    }
}
