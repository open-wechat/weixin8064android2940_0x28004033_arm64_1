package com.tencent.shadow.core.common;

import android.content.Intent;

/* loaded from: classes6.dex */
public interface IWVAComponentDelegateV2 extends IWVAComponentDelegate {
    void moveToForeground();

    @Override // com.tencent.shadow.core.common.IWVAComponentDelegate
    default void startActivity(Intent intent) {
        startActivity(intent, false);
    }

    void startActivity(Intent intent, boolean z16);

    boolean supportRunInBackground();
}
