package v83;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.multitask.animation.swipeahead.FloatMultiTaskIndicatorView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f380221d;

    public b(e eVar) {
        this.f380221d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewParent parent;
        e eVar = this.f380221d;
        FloatMultiTaskIndicatorView floatMultiTaskIndicatorView = eVar.f380227d;
        if (floatMultiTaskIndicatorView != null) {
            if (floatMultiTaskIndicatorView != null) {
                try {
                    parent = floatMultiTaskIndicatorView.getParent();
                } catch (Exception e16) {
                    m2.n("MicroMsg.FloatMultiTaskIndicatorController", e16, "detachFloatIndicatorView exception:%s", e16);
                    return;
                }
            } else {
                parent = null;
            }
            if (parent != null) {
                FloatMultiTaskIndicatorView floatMultiTaskIndicatorView2 = eVar.f380227d;
                ViewParent parent2 = floatMultiTaskIndicatorView2 != null ? floatMultiTaskIndicatorView2.getParent() : null;
                o.e(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent2).removeView(eVar.f380227d);
            }
        }
    }
}
