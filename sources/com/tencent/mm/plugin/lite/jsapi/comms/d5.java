package com.tencent.mm.plugin.lite.jsapi.comms;

import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.vfs.w6;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class d5 implements d30.y {

    /* renamed from: a */
    public final /* synthetic */ String f135020a;

    /* renamed from: b */
    public final /* synthetic */ g5 f135021b;

    public d5(String str, g5 g5Var) {
        this.f135020a = str;
        this.f135021b = g5Var;
    }

    @Override // d30.y
    public final void a(Bitmap bitmap, byte[] bArr) throws JSONException {
        String str = this.f135020a;
        g5 g5Var = this.f135021b;
        if (bitmap == null || bitmap.isRecycled()) {
            g5Var.f134947f.a("download " + str + " fail");
            return;
        }
        String str2 = "MMImage_" + com.tencent.mm.sdk.platformtools.z2.a(str) + ResourcesUtils.JPG;
        g5Var.z(bitmap, g5Var.f135056m, str2);
        String str3 = g5Var.f135056m + str2;
        if (!w6.k(str3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppJsApiShareMediaToTimeline", "saveBitmapToFile fail, filePath: " + str3, null);
            g5Var.f134947f.a("saveBitmapToFile fail");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiShareMediaToTimeline", "saveBitmapToFile success, filePath: " + str3, null);
        if (g5Var.f135053g) {
            g5Var.A(str3, "");
        } else {
            g5Var.A(g5Var.f135058o, str3);
        }
    }
}
