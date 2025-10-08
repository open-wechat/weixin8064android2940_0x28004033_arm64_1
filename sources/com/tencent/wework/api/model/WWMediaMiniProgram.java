package com.tencent.wework.api.model;

import android.os.Bundle;
import com.tencent.wework.api.model.WWMediaMessage;

/* loaded from: classes7.dex */
public class WWMediaMiniProgram extends WWMediaMessage.WWMediaObject {

    /* renamed from: f, reason: collision with root package name */
    public String f204156f;

    /* renamed from: g, reason: collision with root package name */
    public String f204157g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f204158h;

    /* renamed from: i, reason: collision with root package name */
    public String f204159i;

    /* renamed from: j, reason: collision with root package name */
    public String f204160j;

    /* renamed from: k, reason: collision with root package name */
    public int f204161k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f204162l = false;

    /* renamed from: m, reason: collision with root package name */
    public Bundle f204163m = new Bundle();

    @Override // com.tencent.wework.api.model.WWMediaMessage, com.tencent.wework.api.model.BaseMessage
    public boolean b() {
        String str;
        byte[] bArr;
        return super.b() && (str = this.f204156f) != null && str.length() >= 1 && (bArr = this.f204158h) != null && bArr.length >= 1 && bArr.length <= 134217728;
    }

    @Override // com.tencent.wework.api.model.WWMediaMessage, com.tencent.wework.api.model.BaseMessage
    public void f(Bundle bundle) {
        bundle.putString("_wwwxaobject_userName", this.f204156f);
        String str = this.f204157g;
        if (str == null) {
            str = "";
        }
        bundle.putString("_wwwxaobject_path", str);
        String str2 = this.f204159i;
        if (str2 == null) {
            str2 = "";
        }
        bundle.putString("_wwwxaobject_iconUrl", str2);
        String str3 = this.f204160j;
        if (str3 == null) {
            str3 = "";
        }
        bundle.putString("_wwwxaobject_name", str3);
        bundle.putByteArray("_wwwxaobject_hdImageData", this.f204158h);
        bundle.putInt("_wwwxaobject_type", this.f204161k);
        bundle.putString("_wwwxaobject_webpageurl", "");
        bundle.putInt("_wwwxaobject_programtype", 0);
        bundle.putBoolean("_wwwxminiprogram_issecretmsg", this.f204162l);
        bundle.putBundle("_wwwxminiprogram_ext", this.f204163m);
        super.f(bundle);
    }
}
