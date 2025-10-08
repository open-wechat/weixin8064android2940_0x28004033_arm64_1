package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.vfs.w6;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class f4 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g4 f135039a;

    public f4(g4 g4Var) {
        this.f135039a = g4Var;
    }

    @Override // com.tencent.mm.plugin.lite.jsapi.comms.b
    public void a(String str, int i16, int i17) throws JSONException {
        if (str != null && str.endsWith(".temp")) {
            String strReplace = str.replace(".temp", "");
            w6.x(str, strReplace);
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiSaveToPhotosAlbum", "download videoPath:%s", strReplace);
            str = strReplace;
        }
        g4 g4Var = this.f135039a;
        if (i16 == 0) {
            g4Var.f135052e.D(str, g4Var.f135052e.C(str), null, g4Var.f135050c);
        } else {
            if (i16 != 2) {
                return;
            }
            g4Var.f135052e.f134947f.a("saveToPhotosAlbum fail, download video failed");
        }
    }
}
