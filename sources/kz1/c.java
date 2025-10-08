package kz1;

import android.content.Context;
import android.os.Bundle;

/* loaded from: classes13.dex */
public class c extends a {
    public c(Context context, e eVar, int i16, int i17, Bundle bundle) {
        super(context, eVar, i16, i17);
        bundle.getString("appId", null);
        bundle.getString("request_verify_pre_info", null);
        bundle.getString("feedbackUrl", null);
        bundle.getFloat("key_current_light", 0.0f);
        bundle.getBoolean("key_upload_video", false);
    }

    @Override // kz1.a
    public void a() {
    }
}
