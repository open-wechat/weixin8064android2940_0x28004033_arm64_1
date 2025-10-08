package com.tencent.mm.ui;

import android.os.Bundle;
import android.os.ResultReceiver;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/ui/MMFragmentActivityExtensionKt$toReceiver$2", "Landroid/os/ResultReceiver;", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class MMFragmentActivityExtensionKt$toReceiver$2 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i16, Bundle bundle) {
        super.onReceiveResult(i16, bundle);
        if (i16 == androidx.lifecycle.m.ON_CREATE.ordinal() || i16 == androidx.lifecycle.m.ON_START.ordinal() || i16 == androidx.lifecycle.m.ON_RESUME.ordinal() || i16 == androidx.lifecycle.m.ON_PAUSE.ordinal() || i16 == androidx.lifecycle.m.ON_STOP.ordinal() || i16 == androidx.lifecycle.m.ON_DESTROY.ordinal()) {
            throw null;
        }
    }
}
