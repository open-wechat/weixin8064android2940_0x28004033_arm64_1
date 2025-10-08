package com.tencent.mm.ui.chatting.viewitems;

import android.os.Looper;

/* loaded from: classes7.dex */
public abstract class r5 {
    public static com.tencent.mm.sdk.platformtools.q3 a() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return com.tencent.mm.sdk.platformtools.f4.f182064b.f182065a;
        }
        return null;
    }
}
