package com.tencent.mm.plugin.wallet_core.utils;

/* loaded from: classes6.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final t0 f170950d = new t0();

    public t0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        StackTraceElement stackTraceElement = (StackTraceElement) obj;
        return stackTraceElement.getFileName() + ':' + stackTraceElement.getLineNumber() + '/' + stackTraceElement.getClassName() + '.' + stackTraceElement.getMethodName();
    }
}
