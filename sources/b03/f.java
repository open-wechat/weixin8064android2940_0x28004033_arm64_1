package b03;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes.dex */
public class f extends com.tencent.mm.plugin.lite.api.p {
    public static Bundle y(String str) {
        Bundle bundle = new Bundle();
        if (!x8.K0(str)) {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                try {
                    if (strArrSplit.length == 2) {
                        bundle.putString(URLDecoder.decode(strArrSplit[0], rv.f32703b), URLDecoder.decode(strArrSplit[1], rv.f32703b));
                    } else if (strArrSplit.length == 1) {
                        bundle.putString(URLDecoder.decode(strArrSplit[0], rv.f32703b), "");
                    }
                } catch (UnsupportedEncodingException unused) {
                }
            }
        }
        return bundle;
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            m2.s("LiteAppJsApiHandleFinderJump", "data is null", null);
            return;
        }
        final String strOptString = jSONObject.optString("jump_info_str");
        if (TextUtils.isEmpty(strOptString)) {
            this.f134947f.a("jump_info_str is null");
            m2.s("LiteAppJsApiHandleFinderJump", "jump_info_str is null", null);
            return;
        }
        m2.j("LiteAppJsApiHandleFinderJump", String.format("Invoke jumpInfoStr:%s", strOptString), null);
        ((t0) t0.f344539d).B(new Runnable() { // from class: b03.f$$a
            /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:20:0x00a4  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x01ea  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 868
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: b03.f$$a.run():void");
            }
        });
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
