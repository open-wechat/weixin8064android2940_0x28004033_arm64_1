package ac2;

import android.app.Application;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f2366a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static List f2367b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f2368c;

    static {
        Context applicationContext;
        Context context = a3.f181960a;
        if (context == null || (applicationContext = context.getApplicationContext()) == null || !(applicationContext instanceof Application)) {
            return;
        }
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new b());
    }

    public final void a() {
        f2368c = false;
        f2367b = new ArrayList();
    }
}
