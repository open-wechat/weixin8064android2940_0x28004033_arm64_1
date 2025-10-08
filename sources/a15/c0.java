package a15;

import android.content.Context;
import android.os.Looper;
import android.provider.MediaStore;
import com.tencent.mm.repairer.config.screenshot.RepairerConfigNewScreenShotUtil;
import com.tencent.mm.sdk.platformtools.e5;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m7;
import com.tencent.mm.sdk.platformtools.n7;
import com.tencent.mm.sdk.platformtools.o7;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import vr.b2;

@cv4.b
/* loaded from: classes6.dex */
public final class c0 extends bv4.w implements b2 {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f598d;

    static {
        f598d = qy1.d.g().c(new RepairerConfigNewScreenShotUtil()) == 1;
    }

    public void aa(Context context, i7 i7Var) {
        kotlin.jvm.internal.o.g(context, "context");
        da(context, i7Var, Boolean.valueOf(f598d));
    }

    public void da(Context context, i7 i7Var, Boolean bool) {
        kotlin.jvm.internal.o.g(context, "context");
        if (i7Var == null) {
            m2.e("MicroMsg.ScreenShotService", "registerScreenShotCallback, failed: callback is null", null);
            return;
        }
        if (!(bool != null ? bool.booleanValue() : f598d)) {
            e5.a(context, i7Var);
            return;
        }
        wk5.t tVar = o7.f182408a;
        CopyOnWriteArrayList copyOnWriteArrayList = o7.f182410c;
        boolean z16 = false;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((WeakReference) it.next()).get() == i7Var) {
                    z16 = true;
                    break;
                }
            }
        }
        if (z16) {
            m2.j("MicroMsg.ScreenShotUtil", "register, failed: callback already registered", null);
            return;
        }
        WeakReference weakReference = new WeakReference(i7Var);
        CopyOnWriteArrayList copyOnWriteArrayList2 = o7.f182410c;
        if (copyOnWriteArrayList2.isEmpty()) {
            context.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, o7.f182413f);
            m2.j("MicroMsg.ScreenShotUtil", "registerContentObserver", null);
        }
        copyOnWriteArrayList2.add(weakReference);
        m2.j("MicroMsg.ScreenShotUtil", "register, callbackListSize: " + copyOnWriteArrayList2.size(), null);
        if (!(context instanceof androidx.lifecycle.y)) {
            m2.s("MicroMsg.ScreenShotUtil", "register, warning: context is not a LifecycleOwner", null);
            return;
        }
        m7 m7Var = new m7(context, weakReference);
        if (kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
            m7Var.run();
        } else {
            m2.j("MicroMsg.ScreenShotUtil", "register, addLifecycleObserver not in main thread", null);
            ((rd5.t0) rd5.t0.f344539d).B(m7Var);
        }
    }

    public void fa(Context context, i7 i7Var) {
        kotlin.jvm.internal.o.g(context, "context");
        ga(context, i7Var, Boolean.valueOf(f598d));
    }

    public void ga(Context context, i7 i7Var, Boolean bool) {
        kotlin.jvm.internal.o.g(context, "context");
        if (i7Var == null) {
            m2.e("MicroMsg.ScreenShotService", "unregisterScreenShotCallback, failed: callback is null", null);
            return;
        }
        if (!(bool != null ? bool.booleanValue() : f598d)) {
            e5.a(context, null);
            return;
        }
        wk5.t tVar = o7.f182408a;
        CopyOnWriteArrayList copyOnWriteArrayList = o7.f182410c;
        ph5.h0.A(copyOnWriteArrayList, new n7(i7Var));
        if (copyOnWriteArrayList.isEmpty()) {
            context.getContentResolver().unregisterContentObserver(o7.f182413f);
            m2.j("MicroMsg.ScreenShotUtil", "unregisterContentObserver", null);
        }
        m2.j("MicroMsg.ScreenShotUtil", "unregister, callbackListSize: " + copyOnWriteArrayList.size(), null);
    }
}
