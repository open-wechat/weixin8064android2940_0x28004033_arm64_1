package com.tencent.tinker.loader;

/* loaded from: classes11.dex */
public class TinkerRuntimeException extends RuntimeException {
    private static final String TINKER_RUNTIME_EXCEPTION_PREFIX = "Tinker Exception:";
    private static final long serialVersionUID = 1;

    public TinkerRuntimeException(String str) {
        super(TINKER_RUNTIME_EXCEPTION_PREFIX + str);
    }

    public TinkerRuntimeException(String str, Throwable th6) {
        super(TINKER_RUNTIME_EXCEPTION_PREFIX + str, th6);
    }
}
