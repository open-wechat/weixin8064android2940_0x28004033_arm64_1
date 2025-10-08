package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;

/* loaded from: classes4.dex */
public abstract class i8 {
    public static w3 a(Context context) {
        String str = vn.v1.f384945m.D;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (str.equals("surface")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoViewFactory", "match full type surface", null);
            return new VideoSurfaceView(context, null);
        }
        if (eo.f0.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoViewFactory", "IS MTK platform", null);
            return new VideoSightView(context);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoViewFactory", "default settings, use sightview", null);
        return new VideoSightView(context);
    }
}
