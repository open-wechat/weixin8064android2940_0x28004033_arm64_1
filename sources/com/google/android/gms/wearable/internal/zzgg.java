package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes11.dex */
final class zzgg implements BaseImplementation.ResultHolder<Status> {
    private final TaskCompletionSource<Boolean> zzes;

    public zzgg(TaskCompletionSource<Boolean> taskCompletionSource) {
        this.zzes = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    public final void setFailedResult(Status status) {
        this.zzes.setException(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    public final /* synthetic */ void setResult(Status status) {
        TaskCompletionSource<Boolean> taskCompletionSource;
        Boolean bool;
        Status status2 = status;
        int statusCode = status2.getStatusCode();
        if (statusCode == 0) {
            taskCompletionSource = this.zzes;
            bool = Boolean.TRUE;
        } else if (statusCode != 4002) {
            setFailedResult(status2);
            return;
        } else {
            taskCompletionSource = this.zzes;
            bool = Boolean.FALSE;
        }
        taskCompletionSource.setResult(bool);
    }
}
