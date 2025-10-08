package com.tencent.mm.plugin.vlog.parallel;

import android.media.MediaFormat;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes6.dex */
public final class a {
    public a(i iVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b a(MediaFormat format, String fileName) {
        String strC;
        o.g(format, "format");
        o.g(fileName, "fileName");
        String string = format.getString("mime");
        int i16 = (string == null || !n0.y(string, "video", false)) ? 0 : 1;
        if (i16 != 0) {
            strC = kk3.h.f290933a.c("mux", System.currentTimeMillis() + "..h264");
        } else {
            strC = kk3.h.f290933a.c("mux", System.currentTimeMillis() + "..aac");
        }
        return new b(i16, i16, format, 0, 0, strC, null, null, 216, null);
    }
}
