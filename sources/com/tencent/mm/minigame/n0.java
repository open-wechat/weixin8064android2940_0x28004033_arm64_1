package com.tencent.mm.minigame;

import com.tencent.shadow.core.common.IWVAPermissionListener;

/* loaded from: classes8.dex */
public final class n0 implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IWVAPermissionListener f65056a;

    public n0(IWVAPermissionListener iWVAPermissionListener) {
        this.f65056a = iWVAPermissionListener;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        IWVAPermissionListener iWVAPermissionListener = this.f65056a;
        if (iWVAPermissionListener != null) {
            iWVAPermissionListener.onRequestPermissionsResult(i16, strArr, iArr);
        }
    }
}
