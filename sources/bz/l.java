package bz;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import ox.y1;

/* loaded from: classes.dex */
public final class l implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18677a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y1 f18678b;

    public l(int i16, y1 y1Var) {
        this.f18677a = i16;
        this.f18678b = y1Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) throws JSONException {
        int i18;
        if (i16 != this.f18677a) {
            return false;
        }
        if (i17 != -1) {
            i18 = 3;
            if (i17 == 0 && intent != null) {
                if (!intent.getBooleanExtra("sns_upload_is_cancel_save_draft", false)) {
                    intent = null;
                }
                if (intent != null) {
                    i18 = 2;
                }
            }
        } else {
            i18 = 1;
        }
        m2.j("MicroMsg.EcsSnsHelper", "onResult resultType " + i18, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("resultType", i18);
        this.f18678b.c(jSONObject);
        return true;
    }
}
