package com.tencent.skyline.jni;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a8\u0006\b\u00c0\u0006\u0003"}, d2 = {"Lcom/tencent/skyline/jni/ISkylineFileSystemCallback;", "", "", OpenSDKTool4Assistant.EXTRA_ERROR_CODE, "", ConstantsKinda.INTENT_LITEAPP_PATH, "Loh5/f0;", "onWriteTempFile", "skyline_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public interface ISkylineFileSystemCallback {
    void onWriteTempFile(int i16, String str);
}
