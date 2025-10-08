package com.tencent.mm.svg;

import android.graphics.Canvas;
import eo.b0;
import eo.d0;
import gv4.b;
import java.util.Set;

/* loaded from: classes11.dex */
public class WeChatSVG {
    static {
        if (b.b()) {
            Set set = d0.f222277a;
            b0.f222274a.b("wechatsvg");
            nativeInit();
        }
    }

    public static native float[] getViewPort(long j16);

    private static native void nativeInit();

    public static native long parse(String str);

    public static native void release(long j16);

    public static native int render(long j16, Canvas canvas);

    public static native int renderViewPort(long j16, Canvas canvas, float f16, float f17);
}
