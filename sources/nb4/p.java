package nb4;

import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class p extends t {

    /* renamed from: e */
    public um0.h f309711e;

    /* renamed from: f */
    public final HandlerThread f309712f;

    /* renamed from: g */
    public q3 f309713g;

    /* renamed from: h */
    public final int f309714h;

    /* renamed from: i */
    public final int f309715i;

    public p(int i16, int i17) {
        super(i16, i17);
        int i18 = wd5.i.f391268b;
        this.f309712f = wd5.f.a("VLogRemuxSurface_EncodeThread", -4);
    }

    @Override // nb4.t
    public void a(Surface surface) {
        this.f309736d = surface;
        StringBuilder sb6 = new StringBuilder("[OpenGL] init egl environment before, surface: ");
        sb6.append(surface);
        sb6.append(", eglEnv: ");
        um0.h hVar = this.f309711e;
        sb6.append(hVar != null ? hVar.f374258c : null);
        m2.j("MicroMsg.VLog.VLogRemuxSurface", sb6.toString(), null);
        m2.j("MicroMsg.VLog.VLogRemuxSurface", "initGL", null);
        HandlerThread handlerThread = this.f309712f;
        handlerThread.start();
        this.f309713g = new q3(handlerThread.getLooper());
        b(new m(this));
    }

    @Override // nb4.t
    public void b(final di5.a task) {
        kotlin.jvm.internal.o.g(task, "task");
        q3 q3Var = this.f309713g;
        if (q3Var != null) {
            q3Var.post(new Runnable(task) { // from class: nb4.o

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f309710d;

                {
                    kotlin.jvm.internal.o.g(task, "function");
                    this.f309710d = task;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f309710d.invoke();
                }
            });
        }
    }

    public p(int i16, int i17, int i18, int i19) {
        this(i16, i17);
        this.f309714h = i18;
        this.f309715i = i19;
        m2.j("MicroMsg.VLog.VLogRemuxSurface", "create VLogRemuxSurface, surface:[" + i16 + ", " + i17 + "], texture:[" + i18 + ", " + i19 + ']', null);
    }
}
