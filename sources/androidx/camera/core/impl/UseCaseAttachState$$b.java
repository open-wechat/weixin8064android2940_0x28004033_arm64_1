package androidx.camera.core.impl;

import androidx.camera.core.impl.UseCaseAttachState;

/* loaded from: classes14.dex */
public final /* synthetic */ class UseCaseAttachState$$b implements UseCaseAttachState.AttachStateFilter {
    @Override // androidx.camera.core.impl.UseCaseAttachState.AttachStateFilter
    public final boolean filter(UseCaseAttachState.UseCaseAttachInfo useCaseAttachInfo) {
        return UseCaseAttachState.lambda$getActiveAndAttachedSessionConfigs$1(useCaseAttachInfo);
    }
}
