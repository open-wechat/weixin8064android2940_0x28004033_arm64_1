package com.tencent.mm.plugin.lite.jsapi.comms;

import android.graphics.Bitmap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g4 implements d30.y {

    /* renamed from: a */
    public final /* synthetic */ String f135048a;

    /* renamed from: b */
    public final /* synthetic */ String f135049b;

    /* renamed from: c */
    public final /* synthetic */ JSONObject f135050c;

    /* renamed from: d */
    public final /* synthetic */ String f135051d;

    /* renamed from: e */
    public final /* synthetic */ l4 f135052e;

    public g4(l4 l4Var, String str, String str2, JSONObject jSONObject, String str3) {
        this.f135052e = l4Var;
        this.f135048a = str;
        this.f135049b = str2;
        this.f135050c = jSONObject;
        this.f135051d = str3;
    }

    @Override // d30.y
    public void a(Bitmap bitmap, byte[] bArr) {
        String str = this.f135048a;
        if (bitmap == null || bitmap.isRecycled()) {
            d.a(this.f135051d, str, new f4(this));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiSaveToPhotosAlbum", "downloadCdnImage result success", null);
            this.f135052e.D(str, this.f135049b, bitmap, this.f135050c);
        }
    }
}
