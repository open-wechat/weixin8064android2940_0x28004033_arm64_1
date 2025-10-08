package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;

/* loaded from: classes11.dex */
public abstract class ResultCallbacks<R extends Result> implements ResultCallback<R> {
    public abstract void onFailure(Status status);

    @Override // com.google.android.gms.common.api.ResultCallback
    public final void onResult(R r16) {
        Status status = r16.getStatus();
        if (status.isSuccess()) {
            onSuccess(r16);
            return;
        }
        onFailure(status);
        if (r16 instanceof Releasable) {
            try {
                ((Releasable) r16).release();
            } catch (RuntimeException unused) {
                new StringBuilder(String.valueOf(r16).length() + 18);
            }
        }
    }

    public abstract void onSuccess(R r16);
}
