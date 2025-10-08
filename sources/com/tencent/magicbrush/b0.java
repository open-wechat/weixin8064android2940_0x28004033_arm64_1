package com.tencent.magicbrush;

import android.content.Context;
import com.tencent.magicbrush.MBRuntime;
import fg.f0;
import kotlin.jvm.internal.i0;

/* loaded from: classes8.dex */
public abstract class b0 {
    public static final /* synthetic */ ki5.v[] G = {i0.d(new kotlin.jvm.internal.u(b0.class, "devicePixelRatio", "getDevicePixelRatio()F", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "canvasWidth", "getCanvasWidth()I", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "canvasHeight", "getCanvasHeight()I", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "animationFrameHandlerStrategy", "getAnimationFrameHandlerStrategy()Lcom/tencent/magicbrush/ui/AnimationFrameHandler$Strategy;", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "enableAntialias", "getEnableAntialias()Z", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "enableGfx", "getEnableGfx()Z", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "gcFactor", "getGcFactor()F", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "enableWindowAttributesAlpha", "getEnableWindowAttributesAlpha()Z", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "sdcardPath", "getSdcardPath()Ljava/lang/String;", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "syncSurfaceDestroy", "getSyncSurfaceDestroy()Z", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "enableGpuUnwrap", "getEnableGpuUnwrap()Z", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "renderThreadName", "getRenderThreadName()Ljava/lang/String;", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "appBrandRuntime", "getAppBrandRuntime()J", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "enableAngleTranslator", "getEnableAngleTranslator()Z", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "maxAvailableFPS", "getMaxAvailableFPS()F", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "enableProgramBinary", "getEnableProgramBinary()Z", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "programBinaryPath", "getProgramBinaryPath()Ljava/lang/String;", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "suspendRafWhenNoWindow", "getSuspendRafWhenNoWindow()Z", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "fetchFpsByPeriod", "getFetchFpsByPeriod()Z", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "resDelegate", "getResDelegate()Lcom/tencent/magicbrush/delegate/MagicBrushResDelegate;", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "enableParallelShaderCompile", "getEnableParallelShaderCompile()I", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "enableWindowRefactor", "getEnableWindowRefactor()Z", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "enableCmdbufferCanvas2d", "getEnableCmdbufferCanvas2d()Z", 0)), i0.d(new kotlin.jvm.internal.u(b0.class, "enableUnifiedCmdbuffer", "getEnableUnifiedCmdbuffer()Z", 0))};
    public final c D;
    public final c E;
    public final MBRuntime.MBParams F;

    /* renamed from: a */
    public Context f30034a;

    /* renamed from: b */
    public jg.a f30035b;

    /* renamed from: c */
    public di5.a f30036c;

    /* renamed from: g */
    public kg.a f30040g;

    /* renamed from: i */
    public fg.b0 f30042i;

    /* renamed from: d */
    public final c f30037d = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.h
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).device_pixel_ratio_ = ((Number) obj2).floatValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Float.valueOf(((MBRuntime.MBParams) obj).device_pixel_ratio_);
        }
    });

    /* renamed from: e */
    public final c f30038e = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.g
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).screen_width_ = ((Number) obj2).intValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Integer.valueOf(((MBRuntime.MBParams) obj).screen_width_);
        }
    });

    /* renamed from: f */
    public final c f30039f = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.f
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).screen_height_ = ((Number) obj2).intValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Integer.valueOf(((MBRuntime.MBParams) obj).screen_height_);
        }
    });

    /* renamed from: h */
    public final f0 f30041h = new f0();

    /* renamed from: j */
    public final c f30043j = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.d
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).animationFrameHandlerStrategy = (ng.b) obj2;
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return ((MBRuntime.MBParams) obj).animationFrameHandlerStrategy;
        }
    });

    /* renamed from: k */
    public final c f30044k = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.j
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).allow_antialias_ = ((Boolean) obj2).booleanValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Boolean.valueOf(((MBRuntime.MBParams) obj).allow_antialias_);
        }
    });

    /* renamed from: l */
    public final c f30045l = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.l
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).enable_gfx = ((Boolean) obj2).booleanValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Boolean.valueOf(((MBRuntime.MBParams) obj).enable_gfx);
        }
    });

    /* renamed from: m */
    public final c f30046m = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.t
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).gc_factor = ((Number) obj2).floatValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Float.valueOf(((MBRuntime.MBParams) obj).gc_factor);
        }
    });

    /* renamed from: n */
    public final c f30047n = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.q
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).enable_window_attributes_alpha = ((Boolean) obj2).booleanValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Boolean.valueOf(((MBRuntime.MBParams) obj).enable_window_attributes_alpha);
        }
    });

    /* renamed from: o */
    public final boolean f30048o = true;

    /* renamed from: p */
    public final boolean f30049p = true;

    /* renamed from: q */
    public final c f30050q = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.y
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).sdcard_path = (String) obj2;
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return ((MBRuntime.MBParams) obj).sdcard_path;
        }
    });

    /* renamed from: r */
    public final c f30051r = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.a0
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).sync_surface_destroy = ((Boolean) obj2).booleanValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Boolean.valueOf(((MBRuntime.MBParams) obj).sync_surface_destroy);
        }
    });

    /* renamed from: s */
    public final c f30052s = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.m
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).enable_gpu_unwrap = ((Boolean) obj2).booleanValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Boolean.valueOf(((MBRuntime.MBParams) obj).enable_gpu_unwrap);
        }
    });

    /* renamed from: t */
    public final c f30053t = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.w
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).render_thread_name = (String) obj2;
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return ((MBRuntime.MBParams) obj).render_thread_name;
        }
    });

    /* renamed from: u */
    public final c f30054u = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.e
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).app_brand_runtime = ((Number) obj2).longValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Long.valueOf(((MBRuntime.MBParams) obj).app_brand_runtime);
        }
    });

    /* renamed from: v */
    public final c f30055v = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.i
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).enable_angle_translator = ((Boolean) obj2).booleanValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Boolean.valueOf(((MBRuntime.MBParams) obj).enable_angle_translator);
        }
    });

    /* renamed from: w */
    public final c f30056w = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.u
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).max_available_fps = ((Number) obj2).floatValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Float.valueOf(((MBRuntime.MBParams) obj).max_available_fps);
        }
    });

    /* renamed from: x */
    public final c f30057x = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.o
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).enable_program_binary = ((Boolean) obj2).booleanValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Boolean.valueOf(((MBRuntime.MBParams) obj).enable_program_binary);
        }
    });

    /* renamed from: y */
    public final c f30058y = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.v
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).program_binary_path = (String) obj2;
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return ((MBRuntime.MBParams) obj).program_binary_path;
        }
    });

    /* renamed from: z */
    public final c f30059z = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.z
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).suspend_raf_when_no_window = ((Boolean) obj2).booleanValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Boolean.valueOf(((MBRuntime.MBParams) obj).suspend_raf_when_no_window);
        }
    });
    public final c A = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.s
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).fetch_fps_by_period = ((Boolean) obj2).booleanValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Boolean.valueOf(((MBRuntime.MBParams) obj).fetch_fps_by_period);
        }
    });
    public final c B = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.x
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).resDelegate = (hg.j) obj2;
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return ((MBRuntime.MBParams) obj).resDelegate;
        }
    });
    public final c C = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.n
        @Override // kotlin.jvm.internal.u, ki5.l
        public void F(Object obj, Object obj2) {
            ((MBRuntime.MBParams) obj).enable_parallel_shader_compile = ((Number) obj2).intValue();
        }

        @Override // kotlin.jvm.internal.u, ki5.u
        public Object get(Object obj) {
            return Integer.valueOf(((MBRuntime.MBParams) obj).enable_parallel_shader_compile);
        }
    });

    public b0() {
        int i16 = r.f30083e;
        this.D = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.k
            @Override // kotlin.jvm.internal.u, ki5.l
            public void F(Object obj, Object obj2) {
                ((MBRuntime.MBParams) obj).enable_cmdbuffer_canvas2d = ((Boolean) obj2).booleanValue();
            }

            @Override // kotlin.jvm.internal.u, ki5.u
            public Object get(Object obj) {
                return Boolean.valueOf(((MBRuntime.MBParams) obj).enable_cmdbuffer_canvas2d);
            }
        });
        this.E = new c(this, new kotlin.jvm.internal.u() { // from class: com.tencent.magicbrush.p
            @Override // kotlin.jvm.internal.u, ki5.l
            public void F(Object obj, Object obj2) {
                ((MBRuntime.MBParams) obj).enable_unified_cmdbuffer = ((Boolean) obj2).booleanValue();
            }

            @Override // kotlin.jvm.internal.u, ki5.u
            public Object get(Object obj) {
                return Boolean.valueOf(((MBRuntime.MBParams) obj).enable_unified_cmdbuffer);
            }
        });
        this.F = new MBRuntime.MBParams();
    }

    public final ng.b a() {
        Object objA = this.f30043j.a(this, G[3]);
        kotlin.jvm.internal.o.f(objA, "<get-animationFrameHandlerStrategy>(...)");
        return (ng.b) objA;
    }

    public final int b() {
        return ((Number) this.f30039f.a(this, G[2])).intValue();
    }

    public final int c() {
        return ((Number) this.f30038e.a(this, G[1])).intValue();
    }

    public final float d() {
        return ((Number) this.f30037d.a(this, G[0])).floatValue();
    }

    public final void e(ng.b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<set-?>");
        this.f30043j.b(this, G[3], bVar);
    }

    public final void f(long j16) {
        this.f30054u.b(this, G[12], Long.valueOf(j16));
    }

    public final void g(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f30058y.b(this, G[16], str);
    }
}
