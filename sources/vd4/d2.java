package vd4;

import android.opengl.EGLContext;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class d2 extends o {

    /* renamed from: v, reason: collision with root package name */
    public static final y1 f381005v = new y1(null);

    /* renamed from: t, reason: collision with root package name */
    public boolean f381006t;

    /* renamed from: u, reason: collision with root package name */
    public EGLContext f381007u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(boolean z16, di5.p scope) {
        super(z16, f381005v.hashCode(), scope);
        kotlin.jvm.internal.o.g(scope, "scope");
    }

    @Override // vd4.o
    public void b(di5.l lVar, c0 c0Var, boolean z16) {
        if (c0Var == null) {
            m(false);
            return;
        }
        um0.h hVar = c0Var.f380986d;
        EGLContext eGLContext = hVar != null ? hVar.f374258c : null;
        if (eGLContext != null) {
            this.f381007u = eGLContext;
            m(true);
        }
        if (z16) {
            z1 z1Var = new z1(this);
            ArrayList arrayList = c0Var.f380996n;
            if (!arrayList.contains(z1Var)) {
                arrayList.add(z1Var);
            }
        }
        this.f381073n = c0Var.f380983a;
        this.f381074o = c0Var.f380984b;
    }

    @Override // vd4.o
    public void d(final di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f381062c.invoke("CAMERA", new Runnable(callback) { // from class: vd4.c2

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f381002d;

            {
                kotlin.jvm.internal.o.g(callback, "function");
                this.f381002d = callback;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f381002d.invoke();
            }
        });
    }

    @Override // vd4.o
    public void h() {
        d(new b2(this));
    }

    @Override // vd4.o
    public void l(Size renderSize) {
        kotlin.jvm.internal.o.g(renderSize, "renderSize");
        super.l(renderSize);
        yc4.v.aa().f269435o = new Size(this.f381074o, this.f381073n);
    }

    public void m(boolean z16) {
        if (this.f381006t) {
            return;
        }
        m2.o("MicroMsg.WindowSurfaceRenderer", "createEGLContext, isUseShareContext:" + z16 + ", shareGLContext:" + this.f381007u, new Object[0]);
        if (!z16 || this.f381007u == null) {
            return;
        }
        d(new a2(this));
        this.f381006t = true;
    }
}
