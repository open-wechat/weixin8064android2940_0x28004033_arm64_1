package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.vfs.w6;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class v4 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f135187a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f135188b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z4 f135189c;

    public v4(z4 z4Var, String str, String str2) {
        this.f135189c = z4Var;
        this.f135187a = str;
        this.f135188b = str2;
    }

    @Override // com.tencent.mm.plugin.lite.jsapi.comms.b
    public void a(String str, int i16, int i17) throws JSONException {
        if (str != null && str.endsWith(".temp")) {
            String strReplace = str.replace(".temp", "");
            w6.x(str, strReplace);
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiSendFileMessage", "download videoPath:%s", strReplace);
            str = strReplace;
        }
        z4 z4Var = this.f135189c;
        if (i16 == 0) {
            z4Var.B(str, z4Var.y(str), this.f135187a, this.f135188b);
        } else {
            if (i16 != 2) {
                return;
            }
            z4Var.f134947f.a("sendFileMessage fail, download video failed");
        }
    }
}
