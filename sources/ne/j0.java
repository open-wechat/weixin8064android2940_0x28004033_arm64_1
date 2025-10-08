package ne;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class j0 {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f310592b;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f310595e;

    /* renamed from: a, reason: collision with root package name */
    public static final j0 f310591a = new j0();

    /* renamed from: c, reason: collision with root package name */
    public static final Object f310593c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f310594d = new ArrayList();

    public static final void d(Runnable runnable) {
        if (f310592b) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        synchronized (f310593c) {
            if (!f310592b) {
                f310594d.add(runnable);
            } else {
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    public final boolean a(ICommLibReader iCommLibReader) {
        kotlin.jvm.internal.o.d(iCommLibReader);
        return Boolean.parseBoolean(iCommLibReader.Uc("skyline"));
    }

    public final boolean b() {
        r4 r4Var = ke.h.f288612c;
        return r4Var.getInt("renderBackend", 0) == 1 || r4Var.getInt("renderBackend", 0) == 2;
    }

    public final void c(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "<this>");
        if (bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }
}
