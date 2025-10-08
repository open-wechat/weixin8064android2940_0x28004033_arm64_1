package qn;

import android.app.ApplicationStartInfo;
import android.icu.text.SimpleDateFormat;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f338151a;

    public a(Object obj, i iVar) {
        this.f338151a = obj;
    }

    public final String a() {
        Object obj = this.f338151a;
        if (obj != null && Build.VERSION.SDK_INT >= 35) {
            try {
                Method declaredMethod = obj.getClass().getDeclaredMethod("dump", PrintWriter.class, String.class, String.class, SimpleDateFormat.class);
                o.f(declaredMethod, "getDeclaredMethod(...)");
                declaredMethod.setAccessible(true);
                StringWriter stringWriter = new StringWriter();
                declaredMethod.invoke(obj, new PrintWriter(stringWriter), "", "", new SimpleDateFormat());
                return stringWriter.toString();
            } catch (Throwable th6) {
                m2.s("MicroMsg.ApplicationStartInfoCompat", "reflect dump fail: " + th6, null);
            }
        }
        return null;
    }

    public final String b() {
        Object obj = this.f338151a;
        if (obj != null) {
            if (Build.VERSION.SDK_INT >= 35) {
                o.e(obj, "null cannot be cast to non-null type android.app.ApplicationStartInfo");
                return ((ApplicationStartInfo) obj).getProcessName();
            }
            try {
                return (String) obj.getClass().getDeclaredMethod("getProcessName", new Class[0]).invoke(obj, new Object[0]);
            } catch (Throwable th6) {
                m2.s("MicroMsg.ApplicationStartInfoCompat", "reflect getProcessName err: " + th6.getMessage(), null);
            }
        }
        return null;
    }
}
