package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;

/* loaded from: classes11.dex */
public class Response<T extends Result> {
    private T zzdm;

    public Response() {
    }

    public Response(T t16) {
        this.zzdm = t16;
    }

    public T getResult() {
        return this.zzdm;
    }

    public void setResult(T t16) {
        this.zzdm = t16;
    }
}
