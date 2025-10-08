package com.tencent.tmassistantsdk.network;

import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import org.apache.http.client.methods.HttpGet;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes11.dex */
public abstract class GetHttpRequest {
    protected static final String REQUEST_SERVER_URL = "http://" + w9.a(R.string.fxw) + "/cgi-bin/appstage/yyb_get_userapp_info";
    protected static final String TAG = "NetworkTask";
    protected HttpGet mHttpGet = null;

    public abstract void onFinished(JSONObject jSONObject, int i16);

    public synchronized boolean sendData(final String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (this.mHttpGet != null) {
            return false;
        }
        ((t0) t0.f344539d).p(new Runnable() { // from class: com.tencent.tmassistantsdk.network.GetHttpRequest.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0129  */
            /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v6, types: [org.apache.http.client.HttpClient] */
            /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.StringBuilder] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.tmassistantsdk.network.GetHttpRequest.AnonymousClass1.run():void");
            }
        });
        return false;
    }
}
