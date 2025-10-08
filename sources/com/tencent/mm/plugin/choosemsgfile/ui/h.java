package com.tencent.mm.plugin.choosemsgfile.ui;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class h implements ValueCallback {
    public h(ChooseMsgFileShowUI chooseMsgFileShowUI) {
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("MicroMsg.ChooseMsgFileShowUI", "updateRetCallback onReceiveValue ret = %d", (Integer) obj);
    }
}
