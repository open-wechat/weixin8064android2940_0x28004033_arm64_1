package a50;

import android.app.ProgressDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.u7;

/* loaded from: classes.dex */
public class h2 implements com.tencent.mm.modelbase.j1 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        o53.r rVar = (o53.r) bv4.n0.c(o53.r.class);
        rVar.getClass();
        try {
            if (vs4.c.a()) {
                u7.makeText(a3.f181960a, String.format("just debug errType %s errCode %s errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str), 1).show();
            }
            if (n1Var.getType() == 853) {
                ProgressDialog progressDialog = rVar.f316695m;
                if (progressDialog != null) {
                    progressDialog.dismiss();
                    rVar.f316695m = null;
                }
                if (n1Var.equals(rVar.f316696n)) {
                    o60.x xVar = (o60.x) n1Var;
                    if (i17 == 0) {
                        a3.f181960a.getSharedPreferences("switch_contact_prefs", 0).edit().putBoolean(rVar.Ka(((ox0.h0) xVar).f322885f, ((ox0.h0) xVar).f322887h), true).commit();
                        rVar.Ra(((ox0.h0) xVar).f322885f);
                    }
                    m2.s("MicroMsg.PluginMessenger", "onSceneEnd VerifyOpenIMContact errCode: " + i17 + " errType: " + i16 + " userName: " + ((ox0.h0) xVar).f322885f + " ticket: " + ((ox0.h0) xVar).f322886g + " talkerUsername: " + ((ox0.h0) xVar).f322887h, null);
                }
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.PluginMessenger", "onSceneEnd " + th6, null);
        }
    }
}
