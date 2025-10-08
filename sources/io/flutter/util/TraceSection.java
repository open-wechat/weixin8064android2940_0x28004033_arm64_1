package io.flutter.util;

import java.lang.reflect.InvocationTargetException;
import m5.a;

/* loaded from: classes11.dex */
public final class TraceSection implements AutoCloseable {
    private TraceSection(String str) {
        begin(str);
    }

    public static void begin(String str) {
        cropSectionName(str);
    }

    public static void beginAsyncSection(String str, int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        a.a(cropSectionName(str), i16);
    }

    private static String cropSectionName(String str) {
        if (str.length() < 124) {
            return str;
        }
        return str.substring(0, 124) + "...";
    }

    public static void end() {
    }

    public static void endAsyncSection(String str, int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        a.b(cropSectionName(str), i16);
    }

    public static TraceSection scoped(String str) {
        return new TraceSection(str);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        end();
    }
}
