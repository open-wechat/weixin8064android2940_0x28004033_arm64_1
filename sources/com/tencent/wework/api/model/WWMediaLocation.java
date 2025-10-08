package com.tencent.wework.api.model;

import android.os.Bundle;
import com.tencent.wework.api.model.WWMediaMessage;

/* loaded from: classes7.dex */
public class WWMediaLocation extends WWMediaMessage.WWMediaObject {

    /* renamed from: f, reason: collision with root package name */
    public String f204146f;

    /* renamed from: g, reason: collision with root package name */
    public double f204147g;

    /* renamed from: h, reason: collision with root package name */
    public double f204148h;

    /* renamed from: i, reason: collision with root package name */
    public double f204149i;

    @Override // com.tencent.wework.api.model.WWMediaMessage, com.tencent.wework.api.model.BaseMessage
    public boolean b() {
        String str;
        return super.b() && (str = this.f204146f) != null && str.length() != 0 && this.f204146f.length() <= 10240;
    }

    @Override // com.tencent.wework.api.model.WWMediaMessage, com.tencent.wework.api.model.BaseMessage
    public void f(Bundle bundle) {
        bundle.putString("_wwlocobject_address", this.f204146f);
        bundle.putDouble("_wwlocobject_longitude", this.f204147g);
        bundle.putDouble("_wwlocobject_latitude", this.f204148h);
        bundle.putDouble("_wwlocobject_zoom", this.f204149i);
        super.f(bundle);
    }
}
