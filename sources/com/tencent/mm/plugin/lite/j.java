package com.tencent.mm.plugin.lite;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class j implements rc.a {
    @Override // rc.a
    public void d(String str, String format, Object... objects) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(objects, "objects");
        if (objects.length == 0) {
            return;
        }
        String.format(format, Arrays.copyOf(objects, objects.length));
    }

    @Override // rc.a
    public void e(String str, String format, Object... objects) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(objects, "objects");
        if (objects.length == 0) {
            m2.e(str, format, null);
        } else {
            m2.e(str, String.format(format, Arrays.copyOf(objects, objects.length)), null);
        }
    }

    @Override // rc.a
    public void i(String str, String format, Object... objects) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(objects, "objects");
        if (objects.length == 0) {
            m2.j(str, format, null);
        } else {
            m2.j(str, String.format(format, Arrays.copyOf(objects, objects.length)), null);
        }
    }

    @Override // rc.a
    public void v(String str, String format, Object... objects) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(objects, "objects");
        if (objects.length == 0) {
            return;
        }
        String.format(format, Arrays.copyOf(objects, objects.length));
    }

    @Override // rc.a
    public void w(String str, String format, Object... objects) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(objects, "objects");
        if (objects.length == 0) {
            m2.s(str, format, null);
        } else {
            m2.s(str, String.format(format, Arrays.copyOf(objects, objects.length)), null);
        }
    }
}
