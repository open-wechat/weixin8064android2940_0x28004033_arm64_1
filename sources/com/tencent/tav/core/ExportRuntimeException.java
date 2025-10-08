package com.tencent.tav.core;

/* loaded from: classes13.dex */
public class ExportRuntimeException extends RuntimeException {
    private final ExportErrorStatus errorStatus;

    public ExportRuntimeException(int i16, Throwable th6) {
        this(new ExportErrorStatus(i16, th6));
    }

    public ExportErrorStatus getErrorStatus() {
        return this.errorStatus;
    }

    public ExportRuntimeException(ExportErrorStatus exportErrorStatus) {
        super(exportErrorStatus.throwable);
        this.errorStatus = exportErrorStatus;
    }
}
