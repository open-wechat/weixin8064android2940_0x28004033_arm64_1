package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class n6 extends u {
    public static final int CTRL_INDEX = 217;
    public static final String NAME = "saveImageToPhotosAlbum";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.u
    public boolean D(String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.toLowerCase().contains("image");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.u
    public String E(String str) {
        return mt4.c.a(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.u
    public void F(String str) {
        com.tencent.mm.sdk.platformtools.x3.h(new m6(this));
    }
}
