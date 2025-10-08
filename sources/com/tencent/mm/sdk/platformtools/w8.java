package com.tencent.mm.sdk.platformtools;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* loaded from: classes8.dex */
public final class w8 {
    public w8(s8 s8Var) {
    }

    public static void a(w8 w8Var, Throwable th6, v8 v8Var) {
        w8Var.getClass();
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.add(th6);
        t8 t8Var = (t8) v8Var;
        t8Var.a(String.valueOf(th6));
        StackTraceElement[] stackTrace = th6.getStackTrace();
        for (StackTraceElement stackTraceElement : stackTrace) {
            t8Var.a("\tat " + stackTraceElement);
        }
        for (Throwable th7 : th6.getSuppressed()) {
            w8Var.b(th7, stackTrace, "Suppressed: ", "\t", setNewSetFromMap, t8Var);
        }
        Throwable cause = th6.getCause();
        if (cause != null) {
            w8Var.b(cause, stackTrace, "Caused by: ", "", setNewSetFromMap, t8Var);
        }
    }

    public final void b(Throwable th6, StackTraceElement[] stackTraceElementArr, String str, String str2, Set set, v8 v8Var) {
        if (set.contains(th6)) {
            ((t8) v8Var).a("\t[CIRCULAR REFERENCE:" + th6 + "]");
            return;
        }
        set.add(th6);
        StackTraceElement[] stackTrace = th6.getStackTrace();
        int length = stackTrace.length - 1;
        for (int length2 = stackTraceElementArr.length - 1; length >= 0 && length2 >= 0 && stackTrace[length].equals(stackTraceElementArr[length2]); length2--) {
            length--;
        }
        int length3 = (stackTrace.length - 1) - length;
        t8 t8Var = (t8) v8Var;
        t8Var.a(str2 + str + th6);
        for (int i16 = 0; i16 <= length; i16++) {
            t8Var.a(str2 + "\tat " + stackTrace[i16]);
        }
        if (length3 != 0) {
            t8Var.a(str2 + "\t... " + length3 + " more");
        }
        for (Throwable th7 : th6.getSuppressed()) {
            b(th7, stackTrace, "Suppressed: ", str2 + "\t", set, t8Var);
        }
        Throwable cause = th6.getCause();
        if (cause != null) {
            b(cause, stackTrace, "Caused by: ", str2, set, t8Var);
        }
    }
}
