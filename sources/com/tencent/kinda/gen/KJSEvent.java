package com.tencent.kinda.gen;

import java.util.HashMap;

/* loaded from: classes10.dex */
public interface KJSEvent {
    void kindaCloseWebViewImpl(boolean z16, VoidCallback voidCallback);

    void kindaEndWithResult(String str, HashMap<String, String> map);

    KindaJSEventType kindaGetType();
}
