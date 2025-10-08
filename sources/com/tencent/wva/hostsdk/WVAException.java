package com.tencent.wva.hostsdk;

import com.tencent.shadow.dynamic.host.ErrorInfo;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nf5.g;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\b\u0007\u0018\u0000 \u00172\u00060\u0001j\u0002`\u0002:\u0001\u0018B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0011\u0010\u0014B\u0019\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u0011\u0010\u0015B\u0019\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/wva/hostsdk/WVAException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lcom/tencent/shadow/dynamic/host/ErrorInfo;", "errInfo", "Lcom/tencent/shadow/dynamic/host/ErrorInfo;", "getErrInfo", "()Lcom/tencent/shadow/dynamic/host/ErrorInfo;", "", "data", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "", StateEvent.Name.MESSAGE, "", "cause", "<init>", "(Lcom/tencent/shadow/dynamic/host/ErrorInfo;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Throwable;)V", "errorInfo", "(Lcom/tencent/shadow/dynamic/host/ErrorInfo;)V", "(Lcom/tencent/shadow/dynamic/host/ErrorInfo;Ljava/lang/String;)V", "(Lcom/tencent/shadow/dynamic/host/ErrorInfo;Ljava/lang/Throwable;)V", "Companion", "nf5/g", "host-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class WVAException extends RuntimeException {
    public static final g Companion = new g(null);
    private final Object data;
    private final ErrorInfo errInfo;

    public WVAException(ErrorInfo errInfo, Object obj, String str, Throwable th6) {
        String strConcat;
        o.g(errInfo, "errInfo");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(errInfo.toString());
        sb6.append((str == null || (strConcat = ": ".concat(str)) == null) ? "" : strConcat);
        super(sb6.toString(), th6);
        this.errInfo = errInfo;
        this.data = obj;
    }

    public final Object getData() {
        return this.data;
    }

    public final ErrorInfo getErrInfo() {
        return this.errInfo;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WVAException(ErrorInfo errorInfo) {
        this(errorInfo, null, null, null);
        o.g(errorInfo, "errorInfo");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WVAException(ErrorInfo errorInfo, String message) {
        this(errorInfo, null, message, null);
        o.g(errorInfo, "errorInfo");
        o.g(message, "message");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WVAException(ErrorInfo errorInfo, Throwable cause) {
        this(errorInfo, cause.getMessage(), null, cause);
        o.g(errorInfo, "errorInfo");
        o.g(cause, "cause");
    }
}
