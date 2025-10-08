package ai5;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* loaded from: classes6.dex */
public abstract class o extends n {
    public static final String c(File file, Charset charset) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(file, "<this>");
        kotlin.jvm.internal.o.g(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strC = v.c(inputStreamReader);
            b.a(inputStreamReader, null);
            return strC;
        } finally {
        }
    }
}
