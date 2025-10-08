package com.eclipsesource.mmv8;

/* loaded from: classes8.dex */
public class V8ScriptExecutionException extends V8ScriptException {
    public V8ScriptExecutionException(String str, int i16, String str2, String str3, int i17, int i18, String str4) {
        this(0, str, i16, str2, str3, i17, i18, str4, null);
    }

    public V8ScriptExecutionException(int i16, String str, int i17, String str2, String str3, int i18, int i19, String str4, Throwable th6) {
        super(i16, str, i17, str2, str3, i18, i19, str4, th6);
    }
}
