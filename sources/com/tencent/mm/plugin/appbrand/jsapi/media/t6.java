package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject;

/* loaded from: classes14.dex */
public class t6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLocalMediaObject f77220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f77221e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f77222f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask f77223g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77224h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f77225i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c7 f77226m;

    public t6(c7 c7Var, AppBrandLocalMediaObject appBrandLocalMediaObject, Context context, String str, JsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77226m = c7Var;
        this.f77220d = appBrandLocalMediaObject;
        this.f77221e = context;
        this.f77222f = str;
        this.f77223g = jsApiUploadEncryptedFileToCDN$JsApiUploadEncryptedMediaFileTask;
        this.f77224h = lVar;
        this.f77225i = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandLocalMediaObject appBrandLocalMediaObject = this.f77220d;
        boolean zIsEmpty = TextUtils.isEmpty(appBrandLocalMediaObject.f71702f);
        Context context = this.f77221e;
        tw4.e1.t(context, context.getString(R.string.a2i, (zIsEmpty || !appBrandLocalMediaObject.f71702f.contains("video")) ? context.getString(R.string.a2g) : context.getString(R.string.a2m), this.f77222f), context.getString(R.string.f46545yv), new r6(this), new s6(this));
    }
}
