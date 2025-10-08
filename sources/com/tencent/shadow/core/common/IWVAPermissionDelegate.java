package com.tencent.shadow.core.common;

/* loaded from: classes8.dex */
public interface IWVAPermissionDelegate {
    int checkPermission(String str, int i16, int i17);

    int checkSelfPermission(String str);

    void requestPermissions(String[] strArr, int i16, IWVAPermissionListener iWVAPermissionListener);
}
