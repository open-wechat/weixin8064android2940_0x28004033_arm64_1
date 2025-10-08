package com.tencent.kinda.framework.module.impl;

import com.tencent.kinda.framework.widget.tools.ActivityController;
import com.tencent.kinda.gen.IUIModal;
import com.tencent.kinda.gen.IUIPagePlatformDelegate;
import com.tencent.kinda.gen.KindaModalManager;
import com.tencent.kinda.gen.Platform;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class KindaModalManagerImpl implements KindaModalManager {
    public static final String TAG = "MicroMsg.KindaModalManagerImpl";

    @Override // com.tencent.kinda.gen.KindaModalManager
    public void addModalView(IUIModal iUIModal) {
        m2.j(TAG, "kinda call addModalView, modal: %s, %s", iUIModal.getReportUrl(), Integer.valueOf(iUIModal.hashCode()));
        ActivityController.startNewUIModal(iUIModal);
    }

    public IUIPagePlatformDelegate getPlatformDelegate() {
        return new IUIPagePlatformDelegate() { // from class: com.tencent.kinda.framework.module.impl.KindaModalManagerImpl.2
            @Override // com.tencent.kinda.gen.IUIPagePlatformDelegate
            public Platform currentPlatform() {
                return Platform.ANDROID;
            }
        };
    }

    @Override // com.tencent.kinda.gen.KindaModalManager
    public void removeAllModalViews() {
        ActivityController.removeAll();
    }

    @Override // com.tencent.kinda.gen.KindaModalManager
    public void removeModalViewImpl(IUIModal iUIModal, final VoidCallback voidCallback) {
        m2.j(TAG, "kinda call reremoveModalView, modal: %s, %s", iUIModal.getReportUrl(), Integer.valueOf(iUIModal.hashCode()));
        ActivityController.remove(iUIModal);
        x3.h(new Runnable() { // from class: com.tencent.kinda.framework.module.impl.KindaModalManagerImpl.1
            @Override // java.lang.Runnable
            public void run() {
                voidCallback.call();
            }
        });
    }
}
