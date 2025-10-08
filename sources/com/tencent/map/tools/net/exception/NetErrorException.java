package com.tencent.map.tools.net.exception;

import java.io.IOException;

/* loaded from: classes11.dex */
public class NetErrorException extends IOException {
    public int errorCode;
    public int statusCode;

    public NetErrorException() {
    }

    public NetErrorException(String str) {
        super(str);
    }

    public NetErrorException(String str, Throwable th6) {
        super(str);
        initCause(th6);
    }
}
