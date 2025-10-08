package kr0;

import com.tencent.maas.base.Vec2;
import com.tencent.maas.camstudio.d0;
import com.tencent.maas.camstudio.gesture.MJGestureEvent;
import com.tencent.maas.camstudio.gesture.MJPinchGestureEvent;
import com.tencent.maas.camstudio.gesture.MJTapGestureEvent;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Objects;
import jr0.z7;
import kotlin.jvm.internal.o;
import ph5.z;
import xq0.e1;

/* loaded from: classes6.dex */
public final class k implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f293737a;

    /* renamed from: b, reason: collision with root package name */
    public final float f293738b;

    /* renamed from: c, reason: collision with root package name */
    public float f293739c;

    public k(WeakReference weakReference) {
        o.g(weakReference, "weakReference");
        this.f293737a = weakReference;
        this.f293738b = 0.1f;
        this.f293739c = 1.0f;
    }

    public void a(MJGestureEvent mJGestureEvent) {
        z7 z7Var;
        if (mJGestureEvent == null || (z7Var = (z7) this.f293737a.get()) == null) {
            return;
        }
        if (!z7Var.S()) {
            e1 e1Var = z7Var.M1;
            if (!(e1Var != null && z.y0(new xq0.d0[]{xq0.d0.f426287p, xq0.d0.f426288q}).contains(e1Var.f426317b))) {
                com.tencent.maas.camstudio.o oVar = mJGestureEvent.f29451a;
                int i16 = oVar == null ? -1 : j.f293736b[oVar.ordinal()];
                if (i16 != 1) {
                    if (i16 != 2) {
                        return;
                    }
                    MJTapGestureEvent mJTapGestureEvent = (MJTapGestureEvent) mJGestureEvent;
                    Objects.toString(mJTapGestureEvent.f29459c);
                    Objects.toString(mJTapGestureEvent.f29452b);
                    if (mJTapGestureEvent.f29452b == MJGestureEvent.MJGesturePhase.Ended) {
                        xq0.z zVar = z7Var.f283094d;
                        Vec2 vec2 = mJTapGestureEvent.f29459c;
                        o.f(vec2, "getPosition(...)");
                        ((ShootComposingPluginLayout) zVar).y0(vec2);
                        return;
                    }
                    return;
                }
                MJPinchGestureEvent mJPinchGestureEvent = (MJPinchGestureEvent) mJGestureEvent;
                Objects.toString(mJPinchGestureEvent.f29452b);
                MJGestureEvent.MJGesturePhase mJGesturePhase = mJPinchGestureEvent.f29452b;
                int i17 = mJGesturePhase != null ? j.f293735a[mJGesturePhase.ordinal()] : -1;
                if (i17 == 1) {
                    this.f293739c = mJPinchGestureEvent.f29458c;
                    return;
                }
                if (i17 == 2 && Math.abs(mJPinchGestureEvent.f29458c - this.f293739c) >= this.f293738b) {
                    xq0.z zVar2 = z7Var.f283094d;
                    boolean z16 = mJPinchGestureEvent.f29458c > this.f293739c;
                    ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) zVar2;
                    em0.j jVar = shootComposingPluginLayout.f65462q;
                    if (jVar != null) {
                        jVar.getHorizontalViewAngle();
                    }
                    if (z16) {
                        em0.j jVar2 = shootComposingPluginLayout.f65462q;
                        if (jVar2 != null) {
                            jVar2.a();
                        }
                    } else {
                        em0.j jVar3 = shootComposingPluginLayout.f65462q;
                        if (jVar3 != null) {
                            jVar3.b();
                        }
                    }
                    this.f293739c = mJPinchGestureEvent.f29458c;
                    return;
                }
                return;
            }
        }
        m2.j("MicroMsg.ShootComposingCorePlugin-GestureEventCallback", "Ignore gesture event when being isImportPreviewState", null);
    }
}
