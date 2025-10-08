package androidx.camera.core.impl;

import androidx.camera.core.impl.UseCaseAttachState;

/* loaded from: classes14.dex */
public final /* synthetic */ class UseCaseAttachState$$a implements UseCaseAttachState.AttachStateFilter {
    @Override // androidx.camera.core.impl.UseCaseAttachState.AttachStateFilter
    public final boolean filter(UseCaseAttachState.UseCaseAttachInfo useCaseAttachInfo) {
        return useCaseAttachInfo.getAttached();
    }
}
