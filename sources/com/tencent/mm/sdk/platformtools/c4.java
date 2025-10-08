package com.tencent.mm.sdk.platformtools;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/* loaded from: classes8.dex */
public class c4 {
    public static String a() {
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace != null && stackTrace.length >= 3) {
                return (stackTrace[2].getClassName().substring(15) + ":" + stackTrace[2].getMethodName()) + "(" + stackTrace[2].getLineNumber() + ")";
            }
            return "";
        } catch (Throwable th6) {
            m2.e("MicroMsg.Util.MMStack", "getCaller e:%s", c(th6));
            return "";
        }
    }

    public static String b(boolean z16) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace == null || stackTrace.length < 4) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 3; i16 < stackTrace.length; i16++) {
            if (stackTrace[i16].getClassName().contains("com.tencent.") && !stackTrace[i16].getClassName().contains("sdk.platformtools.Log")) {
                sb6.append("[");
                sb6.append(stackTrace[i16].getClassName().replace("com.tencent.mm", ""));
                sb6.append(":");
                sb6.append(stackTrace[i16].getMethodName());
                if (z16) {
                    sb6.append("(" + stackTrace[i16].getLineNumber() + ")]");
                } else {
                    sb6.append("]");
                }
            }
        }
        return sb6.toString();
    }

    public static String c(Throwable th6) {
        if (th6 == null) {
            return "";
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            PrintStream printStream = new PrintStream(byteArrayOutputStream);
            th6.printStackTrace(printStream);
            String string = byteArrayOutputStream.toString();
            printStream.close();
            byteArrayOutputStream.close();
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    public String toString() {
        return b(true);
    }
}
