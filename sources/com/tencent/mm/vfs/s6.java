package com.tencent.mm.vfs;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* loaded from: classes6.dex */
public abstract class s6 {
    public static final String a(r6 r6Var, Charset charset) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(r6Var, "<this>");
        kotlin.jvm.internal.o.g(charset, "charset");
        InputStream inputStreamD = w6.D(r6Var);
        kotlin.jvm.internal.o.f(inputStreamD, "openRead(...)");
        InputStreamReader inputStreamReader = new InputStreamReader(inputStreamD, charset);
        try {
            String strC = ai5.v.c(inputStreamReader);
            ai5.b.a(inputStreamReader, null);
            return strC;
        } finally {
        }
    }

    public static /* synthetic */ String b(r6 r6Var, Charset charset, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            charset = wk5.c.f393260a;
        }
        return a(r6Var, charset);
    }

    public static final void c(r6 r6Var, byte[] array) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(r6Var, "<this>");
        kotlin.jvm.internal.o.g(array, "array");
        OutputStream outputStreamI = w6.I(r6Var);
        try {
            outputStreamI.write(array);
            ai5.b.a(outputStreamI, null);
        } finally {
        }
    }
}
