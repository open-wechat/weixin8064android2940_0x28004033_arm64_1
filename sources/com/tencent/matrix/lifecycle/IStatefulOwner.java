package com.tencent.matrix.lifecycle;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/matrix/lifecycle/IStatefulOwner;", "Lcom/tencent/matrix/lifecycle/l;", "", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes10.dex */
public interface IStatefulOwner extends l {
    @Override // com.tencent.matrix.lifecycle.l
    /* synthetic */ boolean active();

    /* synthetic */ void observeForever(k kVar);

    /* synthetic */ void observeWithLifecycle(androidx.lifecycle.y yVar, k kVar);

    /* synthetic */ void removeObserver(k kVar);
}
