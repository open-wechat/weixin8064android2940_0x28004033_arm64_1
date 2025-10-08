package com.google.android.gms.tasks;

/* loaded from: classes11.dex */
public interface Continuation<TResult, TContinuationResult> {
    TContinuationResult then(Task<TResult> task);
}
