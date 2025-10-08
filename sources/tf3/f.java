package tf3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.r0;
import mx0.d0;
import mx0.e0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class f implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f364261a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d3 f364262b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f364263c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f364264d;

    public f(e0 e0Var, d3 d3Var, d0 d0Var, Context context) {
        this.f364261a = e0Var;
        this.f364262b = d3Var;
        this.f364263c = d0Var;
        this.f364264d = context;
    }

    @Override // com.tencent.mm.ui.base.preference.r0
    public boolean a(Preference preference) {
        String strOptString;
        e0 e0Var = this.f364261a;
        Intent intent = new Intent();
        try {
            strOptString = new JSONObject(e0Var.f307433e).optString("url");
        } catch (JSONException e16) {
            m2.n("MicroMsg.Profile.OpenIMProfileLogic", e16, "loadProfile", new Object[0]);
            strOptString = "";
        }
        g0 g0Var = g0.INSTANCE;
        d3 d3Var = this.f364262b;
        g0Var.c(15319, d3Var.V0(), Integer.valueOf(e0Var.f307432d), this.f364263c.f307427a);
        intent.putExtra("geta8key_scene", 58);
        intent.putExtra("geta8key_username", d3Var.h1());
        intent.putExtra("msgUsername", d3Var.h1());
        intent.putExtra("rawUrl", strOptString);
        oq4.l.j(this.f364264d, "webview", ".ui.tools.WebViewUI", intent, null);
        return true;
    }
}
