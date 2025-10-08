package com.tencent.wework.api.model;

import android.os.Bundle;
import com.tencent.wework.api.model.WWMediaMessage;

/* loaded from: classes7.dex */
public class WWMediaLink extends WWMediaMessage.WWMediaObject {

    /* renamed from: f, reason: collision with root package name */
    public String f204144f;

    /* renamed from: g, reason: collision with root package name */
    public String f204145g;

    @Override // com.tencent.wework.api.model.WWMediaMessage, com.tencent.wework.api.model.BaseMessage
    public boolean b() {
        String str;
        return super.b() && (str = this.f204144f) != null && str.length() != 0 && this.f204144f.length() <= 10240;
    }

    @Override // com.tencent.wework.api.model.WWMediaMessage, com.tencent.wework.api.model.BaseMessage
    public void f(Bundle bundle) {
        bundle.putString("_wwwebpageobject_thumbUrl", this.f204145g);
        bundle.putString("_wwwebpageobject_webpageUrl", this.f204144f);
        bundle.putBoolean("_withshareticket", false);
        bundle.putString("_state", null);
        super.f(bundle);
    }
}
