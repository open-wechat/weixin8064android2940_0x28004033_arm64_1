package ai5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class v {
    public static final void a(Reader reader, di5.l action) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(reader, "<this>");
        kotlin.jvm.internal.o.g(action, "action");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            Iterator it = b(bufferedReader).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            b.a(bufferedReader, null);
        } finally {
        }
    }

    public static final vk5.l b(BufferedReader bufferedReader) {
        kotlin.jvm.internal.o.g(bufferedReader, "<this>");
        return vk5.v.b(new s(bufferedReader));
    }

    public static final String c(Reader reader) throws IOException {
        kotlin.jvm.internal.o.g(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i16 = reader.read(cArr);
        while (i16 >= 0) {
            stringWriter.write(cArr, 0, i16);
            i16 = reader.read(cArr);
        }
        String string = stringWriter.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
