package com.tencent.mm.plugin.appbrand.ipc;

import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class SampleTask2 extends MainProcessTask {
    public static final Parcelable.Creator<SampleTask2> CREATOR = new w0();

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.e("SampleTask2", "Run in Main Process", null);
    }
}
