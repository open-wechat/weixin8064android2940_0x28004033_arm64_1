package com.tencent.mm.plugin.zero;

import android.content.Context;
import com.tencent.mars.Mars;

@cv4.b
/* loaded from: classes8.dex */
public class LoadNormsgJNIService extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        eo.d0.o("stlport_shared");
        eo.d0.o(Mars.libMarsXlog);
        eo.d0.o("wechatnormsg");
    }
}
