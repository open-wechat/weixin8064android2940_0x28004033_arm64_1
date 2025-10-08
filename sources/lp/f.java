package lp;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import com.tencent.cso.CsoLoader;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.dynamicbackground.model.DynamicBackgroundNative;
import com.tencent.mm.dynamicbackground.view.GameGLSurfaceView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes9.dex */
public final class f implements w {

    /* renamed from: n */
    public static long f298955n = 500;

    /* renamed from: a */
    public final DynamicBackgroundNative f298956a;

    /* renamed from: b */
    public final WeakReference f298957b;

    /* renamed from: c */
    public int f298958c;

    /* renamed from: d */
    public int f298959d;

    /* renamed from: e */
    public View f298960e;

    /* renamed from: f */
    public boolean f298961f;

    /* renamed from: g */
    public boolean f298962g;

    /* renamed from: h */
    public boolean f298963h;

    /* renamed from: i */
    public GameGLSurfaceView f298964i;

    /* renamed from: j */
    public int f298965j;

    /* renamed from: k */
    public a f298966k;

    /* renamed from: l */
    public boolean f298967l;

    /* renamed from: m */
    public final jp.c f298968m;

    public f(Context context) {
        kotlin.jvm.internal.o.h(context, "context");
        jp.c cVar = jp.d.f281645a;
        jp.c cVar2 = jp.d.f281645a;
        this.f298968m = cVar2;
        if (cVar2 == null || !cVar2.getIsEnable() || cVar2 == null || cVar2.willCrash()) {
            kp.h.a("MicroMsg.DynamicBgSurfaceView", "alvinluo AppBrandDesktopConfig not enableNativeDynamicBackground", new Object[0]);
        } else {
            this.f298956a = new DynamicBackgroundNative();
        }
        this.f298957b = new WeakReference(context);
    }

    public final void a() {
        kp.h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo NativeRender init", new Object[0]);
        DynamicBackgroundNative dynamicBackgroundNative = this.f298956a;
        if (dynamicBackgroundNative != null) {
            try {
                if (dynamicBackgroundNative.f61780a <= 0) {
                    dynamicBackgroundNative.f61780a = dynamicBackgroundNative.nativeInit();
                    kp.h.b("MicroMsg.DynamicBackgroundNative", "create DynamicBackgroundNative inst: " + dynamicBackgroundNative.f61780a, new Object[0]);
                }
            } catch (Throwable th6) {
                kp.h.c("MicroMsg.DynamicBgSurfaceView", th6, "alvinluo nativeInit exception", new Object[0]);
                if (th6 instanceof UnsatisfiedLinkError) {
                    kp.h.a("MicroMsg.DynamicBgSurfaceView", "alvinluo nativeInit called failed, try to load so once more", new Object[0]);
                    try {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("dynamicBg");
                        Object obj = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/dynamicbackground/view/DynamicBackgroundGLSurfaceView$GLRenderer", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                        CsoLoader.e((String) arrayList.get(0));
                        ie0.a.f(obj, "com/tencent/mm/dynamicbackground/view/DynamicBackgroundGLSurfaceView$GLRenderer", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
                        if (dynamicBackgroundNative != null) {
                            dynamicBackgroundNative.nativeInit();
                        }
                        this.f298967l = true;
                        return;
                    } catch (Throwable unused) {
                        jp.c cVar = this.f298968m;
                        if (cVar != null) {
                            cVar.onInitCrash();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
        this.f298967l = true;
        a aVar = this.f298966k;
        if (aVar == null || dynamicBackgroundNative == null) {
            return;
        }
        int i16 = aVar.f298946a;
        int i17 = aVar.f298947b;
        int i18 = aVar.f298948c;
        int i19 = aVar.f298949d;
        int i26 = aVar.f298950e;
        long j16 = dynamicBackgroundNative.f61780a;
        if (j16 > 0) {
            dynamicBackgroundNative.setColor(j16, i16, i17, i18, i19, i26);
        }
    }

    public final void b() {
        DynamicBackgroundNative dynamicBackgroundNative = this.f298956a;
        if (dynamicBackgroundNative != null) {
            int i16 = this.f298958c;
            int i17 = this.f298959d;
            long j16 = dynamicBackgroundNative.f61780a;
            if (j16 > 0) {
                dynamicBackgroundNative.surfaceCreated(j16, i16, i17);
            }
        }
        Context context = (Context) this.f298957b.get();
        if (context != null) {
            StringBuilder sb6 = new StringBuilder();
            kp.e eVar = kp.e.f293371a;
            sb6.append(eVar.b(context));
            sb6.append("scene_shaderv.glsl");
            String vertexShader = sb6.toString();
            String fragmentShader = eVar.b(context) + "scene_shaderf.glsl";
            String vertexFrameBuffer = eVar.b(context) + "vertex_framebuffer_plane.glsl";
            String fragFrameBuffer = eVar.b(context) + "frag_framebuffer_plane.glsl";
            String textureVertexShader = eVar.b(context) + "texture_vertex_shader.glsl";
            String textureFragmentShader = eVar.b(context) + "texture_fragment_shader.glsl";
            String bgVertexShader = eVar.b(context) + "bg_gradient_vertex_shader.glsl";
            String bgFragmentShader = eVar.b(context) + "bg_gradient_fragment_shader.glsl";
            DynamicBackgroundNative dynamicBackgroundNative2 = this.f298956a;
            if (dynamicBackgroundNative2 != null) {
                kotlin.jvm.internal.o.h(vertexShader, "vertexShader");
                kotlin.jvm.internal.o.h(fragmentShader, "fragmentShader");
                kotlin.jvm.internal.o.h(vertexFrameBuffer, "vertexFrameBuffer");
                kotlin.jvm.internal.o.h(fragFrameBuffer, "fragFrameBuffer");
                kotlin.jvm.internal.o.h(textureVertexShader, "textureVertexShader");
                kotlin.jvm.internal.o.h(textureFragmentShader, "textureFragmentShader");
                kotlin.jvm.internal.o.h(bgVertexShader, "bgVertexShader");
                kotlin.jvm.internal.o.h(bgFragmentShader, "bgFragmentShader");
                if (dynamicBackgroundNative2.f61780a > 0) {
                    synchronized (DynamicBackgroundNative.class) {
                        dynamicBackgroundNative2.setupGlslFiles(dynamicBackgroundNative2.f61780a, vertexShader, fragmentShader, vertexFrameBuffer, fragFrameBuffer, textureVertexShader, textureFragmentShader, bgVertexShader, bgFragmentShader);
                    }
                }
            }
            DynamicBackgroundNative dynamicBackgroundNative3 = this.f298956a;
            if (dynamicBackgroundNative3 != null) {
                long j17 = dynamicBackgroundNative3.f61780a;
                if (j17 > 0) {
                    dynamicBackgroundNative3.initView(j17);
                }
            }
            this.f298965j = 0;
        }
    }

    public void c(GL10 gl10, boolean z16) {
        View view;
        jp.c cVar = this.f298968m;
        if (cVar != null && cVar.needMarkDrawPoint() && cVar != null) {
            cVar.markDrawStartPoint();
        }
        try {
            DynamicBackgroundNative dynamicBackgroundNative = this.f298956a;
            if (dynamicBackgroundNative != null) {
                long j16 = dynamicBackgroundNative.f61780a;
                if (j16 > 0) {
                    dynamicBackgroundNative.draw(j16);
                }
            }
        } catch (Throwable th6) {
            kp.h.c("MicroMsg.DynamicBgSurfaceView", th6, "alvinluo onDraw exception", new Object[0]);
            if (cVar != null) {
                cVar.setEnableNativeDynamicBackground(false);
            }
        }
        if (cVar != null && cVar.needMarkDrawPoint()) {
            int i16 = this.f298965j + 1;
            this.f298965j = i16;
            if (i16 >= 2 && cVar != null) {
                cVar.markDrawEndPoint();
            }
        }
        boolean z17 = this.f298961f;
        if (!z17 && !this.f298963h) {
            this.f298963h = true;
            View view2 = this.f298960e;
            if (view2 != null) {
                view2.post(new c(this));
                return;
            }
            return;
        }
        if (z17) {
            View view3 = this.f298960e;
            if ((view3 == null || view3.getVisibility() != 0) && (view = this.f298960e) != null) {
                view.post(new e(this));
            }
        }
    }

    public void d(GL10 gl10, EGLConfig eGLConfig) {
        Point point;
        jp.c cVar = this.f298968m;
        try {
            a();
            Context context = (Context) this.f298957b.get();
            if (context != null) {
                if (cVar == null || (point = cVar.getDisplayRealSize(context)) == null) {
                    point = new Point(0, 0);
                }
                int i16 = point.x;
                this.f298958c = i16;
                this.f298959d = point.y;
                kp.h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo onEGLCreated width: %d, height: %d", Integer.valueOf(i16), Integer.valueOf(this.f298959d));
                b();
                if (cVar == null || !cVar.getIsEnable() || cVar == null || cVar.isInitCrash() || cVar == null) {
                    return;
                }
                cVar.onInitEnd();
            }
        } catch (Throwable th6) {
            kp.h.c("MicroMsg.DynamicBgSurfaceView", th6, "alvinluo onEGLCreated exception", new Object[0]);
            if (cVar != null) {
                cVar.onInitCrash();
            }
        }
    }

    public void e(Throwable th6) {
        kp.h.a("MicroMsg.DynamicBgSurfaceView", "alvinluo GLSurfaceView onError", new Object[0]);
        jp.c cVar = this.f298968m;
        if (cVar != null) {
            cVar.markWillCrash();
        }
    }

    public void f(GL10 gl10, int i16, int i17) {
        try {
            kp.h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo onSurfaceSizeChanged width: %d, height: %d", Integer.valueOf(i16), Integer.valueOf(i17));
            int i18 = this.f298958c;
            if ((i18 == i16 || this.f298959d != i17) && (this.f298959d == i17 || i18 == i16)) {
                return;
            }
            a();
            this.f298958c = i16;
            this.f298959d = i17;
            kp.h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo onSurfaceSizeChanged reCreated width: %d, height: %d", Integer.valueOf(i16), Integer.valueOf(this.f298959d));
            b();
        } catch (Throwable th6) {
            kp.h.c("MicroMsg.DynamicBgSurfaceView", th6, "alvinluo onSurfaceSizeChanged exception", new Object[0]);
            jp.c cVar = this.f298968m;
            if (cVar != null) {
                cVar.setEnableNativeDynamicBackground(false);
            }
        }
    }

    public void g() {
        kp.h.b("MicroMsg.DynamicBgSurfaceView", "preDestroy", new Object[0]);
        DynamicBackgroundNative dynamicBackgroundNative = this.f298956a;
        if (dynamicBackgroundNative == null || dynamicBackgroundNative.f61781b > 0) {
            return;
        }
        kp.h.b("MicroMsg.DynamicBackgroundNative", "preRelease: " + dynamicBackgroundNative.f61780a, new Object[0]);
        dynamicBackgroundNative.f61781b = dynamicBackgroundNative.f61780a;
        dynamicBackgroundNative.f61780a = -1L;
    }
}
