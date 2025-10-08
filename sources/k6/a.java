package k6;

import android.content.Context;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f286527a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static j f286528b;

    public static final j a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        j jVar = f286528b;
        if (jVar != null) {
            return jVar;
        }
        synchronized (f286527a) {
            j jVar2 = f286528b;
            if (jVar2 != null) {
                return jVar2;
            }
            context.getApplicationContext();
            int i16 = j.f286548a;
            j jVarA = new i(context).a();
            f286528b = jVarA;
            return jVarA;
        }
    }
}
