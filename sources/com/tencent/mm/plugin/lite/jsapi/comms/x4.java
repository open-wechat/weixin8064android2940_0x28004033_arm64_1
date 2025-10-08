package com.tencent.mm.plugin.lite.jsapi.comms;

import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.vfs.w6;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class x4 implements d30.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f135202a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f135203b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f135204c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f135205d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z4 f135206e;

    public x4(z4 z4Var, String str, String str2, String str3, String str4) {
        this.f135206e = z4Var;
        this.f135202a = str;
        this.f135203b = str2;
        this.f135204c = str3;
        this.f135205d = str4;
    }

    @Override // d30.y
    public void a(Bitmap bitmap, byte[] bArr) throws JSONException {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiSendFileMessage", "downloadCdnThumbImage result success", null);
        String str = "MMImage_" + com.tencent.mm.sdk.platformtools.z2.a(this.f135202a) + "_" + System.currentTimeMillis() + ResourcesUtils.JPG;
        z4 z4Var = this.f135206e;
        z4.z(bitmap, z4Var.f135231p, str);
        String str2 = z4Var.f135231p + str;
        if (w6.k(str2)) {
            z4Var.f135230o = str2;
            z4Var.A(this.f135203b, this.f135204c, str2, this.f135205d);
        }
    }
}
