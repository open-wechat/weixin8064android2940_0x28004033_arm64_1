package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;

/* loaded from: classes3.dex */
public abstract class q7 {

    /* renamed from: a */
    public static int f181401a = -1;

    public static void a(View view, VideoSightView videoSightView) {
        if (view != null && videoSightView != null) {
            if (view.getVisibility() == 0) {
                videoSightView.addOnLayoutChangeListener(new p7(view));
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("VideoSightHelper", "null view object " + view + "," + videoSightView, null);
        }
    }
}
