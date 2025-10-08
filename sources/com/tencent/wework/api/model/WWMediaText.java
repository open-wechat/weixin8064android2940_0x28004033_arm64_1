package com.tencent.wework.api.model;

import android.os.Bundle;
import com.tencent.wework.api.model.WWMediaMessage;

/* loaded from: classes7.dex */
public class WWMediaText extends WWMediaMessage.WWMediaObject {

    /* renamed from: f, reason: collision with root package name */
    public String f204164f;

    /* renamed from: g, reason: collision with root package name */
    public String f204165g;

    public WWMediaText() {
    }

    @Override // com.tencent.wework.api.model.WWMediaMessage, com.tencent.wework.api.model.BaseMessage
    public boolean b() {
        String str;
        return super.b() && (str = this.f204164f) != null && str.length() != 0 && this.f204164f.length() <= 10240;
    }

    @Override // com.tencent.wework.api.model.WWMediaMessage, com.tencent.wework.api.model.BaseMessage
    public void f(Bundle bundle) {
        bundle.putString("_wwtextobject_text", this.f204164f);
        bundle.putString("_ww_msg_info_id", this.f204165g);
        super.f(bundle);
    }

    public WWMediaText(String str) {
        this.f204164f = str;
    }
}
