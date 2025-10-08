package com.tencent.wework.api.model;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.wework.api.model.WWMediaMessage;

/* loaded from: classes7.dex */
public class WWMediaConversation extends WWMediaMessage.WWMediaObject {

    /* renamed from: f, reason: collision with root package name */
    public String f204136f;

    /* renamed from: g, reason: collision with root package name */
    public long f204137g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f204138h;

    /* renamed from: i, reason: collision with root package name */
    public WWMediaMessage.WWMediaObject f204139i;

    @Override // com.tencent.wework.api.model.BaseMessage
    public void a(Intent intent, String str) {
        try {
            this.f204139i.a(intent, str);
        } catch (Throwable unused) {
        }
    }

    @Override // com.tencent.wework.api.model.WWMediaMessage, com.tencent.wework.api.model.BaseMessage
    public boolean b() {
        WWMediaMessage.WWMediaObject wWMediaObject;
        if (!super.b()) {
            return false;
        }
        byte[] bArr = this.f204138h;
        return (bArr == null || bArr.length <= 10485760) && (wWMediaObject = this.f204139i) != null && wWMediaObject.b();
    }

    @Override // com.tencent.wework.api.model.BaseMessage
    public void d(Context context) {
        this.f204133a = context;
        try {
            this.f204139i.d(context);
        } catch (Throwable unused) {
        }
    }

    @Override // com.tencent.wework.api.model.BaseMessage
    public void e(String str) {
        this.f204134b = str;
        try {
            this.f204139i.e(str);
        } catch (Throwable unused) {
        }
    }

    @Override // com.tencent.wework.api.model.WWMediaMessage, com.tencent.wework.api.model.BaseMessage
    public void f(Bundle bundle) {
        super.f(bundle);
        bundle.putString("_wwconvobject_name", this.f204136f);
        bundle.putLong("_wwconvobject_date", this.f204137g);
        bundle.putByteArray("_wwconvobject_avatarData", this.f204138h);
        bundle.putString("_wwconvobject_avatarPath", null);
        bundle.putBundle("_wwconvobject_message", BaseMessage.c(this.f204139i));
    }
}
