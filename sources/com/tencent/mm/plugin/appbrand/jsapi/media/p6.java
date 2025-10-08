package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class p6 extends u {
    public static final int CTRL_INDEX = 216;
    public static final String NAME = "saveVideoToPhotosAlbum";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.u
    public boolean D(String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.toLowerCase().contains("video");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.u
    public String E(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "mp4";
        }
        return mt4.c.b(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.u
    public void F(String str) {
        com.tencent.mm.sdk.platformtools.x3.h(new o6(this, str));
    }
}
