package com.tencent.mm.plugin.game.luggage.jsapi;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;

/* loaded from: classes6.dex */
public class e4 implements aw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f131219a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f131220b;

    public e4(g4 g4Var, Bundle bundle, com.tencent.mm.ipcinvoker.r rVar) {
        this.f131219a = bundle;
        this.f131220b = rVar;
    }

    @Override // aw2.x
    public void a(View view, Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            x3.i("", "", bitmap, com.tencent.mm.sdk.platformtools.a3.f181960a, new d4(this));
            return;
        }
        Bundle bundle = this.f131219a;
        bundle.putBoolean(oa.b.SUCCESS, false);
        bundle.putString(OpenSDKTool4Assistant.EXTRA_ERROR_MSG, "download fail");
        this.f131220b.a(bundle);
    }

    @Override // aw2.x
    public void b(String str, View view) {
    }
}
