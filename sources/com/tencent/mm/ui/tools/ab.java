package com.tencent.mm.ui.tools;

import android.view.MotionEvent;

/* loaded from: classes3.dex */
public class ab implements di5.l {
    public ab(ShowVideoUI showVideoUI) {
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((MotionEvent) obj).getPointerCount() > 1 ? Boolean.FALSE : Boolean.TRUE;
    }
}
