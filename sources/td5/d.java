package td5;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import ki5.v;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.y;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes8.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ v[] f363787a;

    /* renamed from: b, reason: collision with root package name */
    public static final g f363788b;

    /* renamed from: c, reason: collision with root package name */
    public static final g f363789c;

    /* renamed from: d, reason: collision with root package name */
    public static final g f363790d;

    static {
        y yVar = new y(i0.b(d.class, "threadpool-coroutines_release"), "field_java_lang_reflect_Field_modifiers", "getField_java_lang_reflect_Field_modifiers()Ljava/lang/reflect/Field;");
        j0 j0Var = i0.f292783a;
        f363787a = new v[]{j0Var.f(yVar), j0Var.f(new y(i0.b(d.class, "threadpool-coroutines_release"), "field_kotlinx_coroutines_Dispatchers_Default", "getField_kotlinx_coroutines_Dispatchers_Default()Ljava/lang/reflect/Field;")), j0Var.f(new y(i0.b(d.class, "threadpool-coroutines_release"), "field_kotlinx_coroutines_Dispatchers_IO", "getField_kotlinx_coroutines_Dispatchers_IO()Ljava/lang/reflect/Field;"))};
        f363788b = h.a(a.f363784d);
        f363789c = h.a(b.f363785d);
        f363790d = h.a(c.f363786d);
    }

    public static final boolean a(Field field) {
        try {
            g gVar = f363788b;
            v vVar = f363787a[0];
            Field field2 = (Field) ((n) gVar).getValue();
            if (field2 != null) {
                field2.set(field, Integer.valueOf(field.getModifiers() & (-17)));
            }
            return true;
        } catch (Throwable th6) {
            b(th6);
            return false;
        }
    }

    public static final String b(Throwable th6) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th6.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        o.c(string, "sw.toString()");
        return string;
    }
}
