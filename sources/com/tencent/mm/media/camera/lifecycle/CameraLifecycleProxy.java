package com.tencent.mm.media.camera.lifecycle;

import androidx.lifecycle.b0;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.y0;
import ql0.a0;
import sl0.n;
import sl0.p;
import sl0.q;
import zl0.a;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/media/camera/lifecycle/CameraLifecycleProxy;", "Landroidx/lifecycle/y;", "Landroidx/lifecycle/v;", "Lql0/a0;", "cameraKitLifecycle", "<init>", "(Lql0/a0;)V", "plugin-camera_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class CameraLifecycleProxy implements y, v {

    /* renamed from: d, reason: collision with root package name */
    public final a0 f64854d;

    /* renamed from: e, reason: collision with root package name */
    public final b0 f64855e;

    public CameraLifecycleProxy(a0 cameraKitLifecycle) {
        o.g(cameraKitLifecycle, "cameraKitLifecycle");
        this.f64854d = cameraKitLifecycle;
        this.f64855e = new b0(this);
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f64855e;
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        o.g(source, "source");
        o.g(event, "event");
        m2.j("MicroMsg.Camera.CameraLifecycleProxy", "onStateChanged:" + event, null);
        int i16 = a.f446005a[event.ordinal()];
        a0 a0Var = this.f64854d;
        b0 b0Var = this.f64855e;
        if (i16 == 1) {
            b0Var.f(event);
            q qVar = (q) a0Var;
            qVar.getClass();
            l.d(y0.b(), null, null, new n(qVar, null), 3, null);
            return;
        }
        if (i16 == 2) {
            q qVar2 = (q) a0Var;
            qVar2.getClass();
            qVar2.f357172t = qVar2.m("onPause", new sl0.o(qVar2, null));
            b0Var.f(m.ON_PAUSE);
            b0Var.f(m.ON_STOP);
            return;
        }
        if (i16 != 3) {
            if (i16 == 4 || i16 == 5) {
                b0Var.f(event);
                return;
            }
            return;
        }
        b0Var.f(event);
        q qVar3 = (q) a0Var;
        qVar3.getClass();
        qVar3.m("onResume", new p(qVar3, null));
    }
}
