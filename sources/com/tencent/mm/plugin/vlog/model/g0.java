package com.tencent.mm.plugin.vlog.model;

import android.graphics.Rect;
import android.util.Size;
import com.tencent.mm.modelcontrol.VideoTransPara;
import wq4.d40;

/* loaded from: classes13.dex */
public interface g0 {
    static /* synthetic */ d40 a(g0 g0Var, String str, VideoTransPara videoTransPara, Size size, Rect rect, boolean z16, boolean z17, int i16, Object obj) {
        if (obj == null) {
            return ((p) g0Var).e(str, videoTransPara, size, rect, (i16 & 16) != 0 ? false : z16, (i16 & 32) != 0 ? false : z17);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: chooseExportConfig");
    }
}
