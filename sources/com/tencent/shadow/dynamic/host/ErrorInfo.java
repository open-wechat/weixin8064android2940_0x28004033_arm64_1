package com.tencent.shadow.dynamic.host;

import java.util.Objects;

/* loaded from: classes11.dex */
public class ErrorInfo {
    public final String errMsg;
    public final int errno;

    public ErrorInfo(int i16) {
        this(i16, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.errno == ((ErrorInfo) obj).errno;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.errno));
    }

    public boolean isOk() {
        return this.errno == 0;
    }

    public String toJsonString() {
        return "{'errno':" + this.errno + ",'errMsg'='" + this.errMsg + "'}";
    }

    public String toString() {
        return "ErrorInfo{errno=" + this.errno + ", errMsg='" + this.errMsg + "'}";
    }

    public ErrorInfo(int i16, String str) {
        this.errno = i16;
        this.errMsg = str;
    }

    public ErrorInfo(FailedException failedException) {
        this.errno = failedException.errorCode;
        this.errMsg = failedException.errorMessage;
    }
}
