package bx2;

import android.os.Handler;
import android.os.Looper;
import com.tencent.matrix.lifecycle.k;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public class b implements k {

    /* renamed from: f, reason: collision with root package name */
    public static final b f18614f = new b();

    /* renamed from: g, reason: collision with root package name */
    public static boolean f18615g = false;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f18617e = new a(this);

    /* renamed from: d, reason: collision with root package name */
    public final Handler f18616d = new Handler(Looper.getMainLooper());

    public final Method a(Class cls, Object... objArr) {
        Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
        declaredMethod.setAccessible(true);
        return (Method) declaredMethod.invoke(cls, objArr);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        this.f18616d.removeCallbacks(this.f18617e);
        m2.e("DangerousRelease", "on foreground, processName = " + z.f51272c + ", remove clear graphics task", null);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        this.f18616d.postDelayed(this.f18617e, 30000L);
        m2.e("DangerousRelease", "on background, processName = " + z.f51272c + ", postDelay clear graphics task, delay = 30000", null);
    }
}
