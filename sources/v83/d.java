package v83;

import android.view.ViewGroup;
import com.tencent.mm.plugin.multitask.animation.swipeahead.FloatMultiTaskIndicatorView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f380223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f380223d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f380223d;
        FloatMultiTaskIndicatorView floatMultiTaskIndicatorView = eVar.f380227d;
        if (floatMultiTaskIndicatorView != null) {
            floatMultiTaskIndicatorView.setVisibility(8);
            ViewGroup viewGroupA = eVar.f380225b.a();
            try {
                FloatMultiTaskIndicatorView floatMultiTaskIndicatorView2 = eVar.f380227d;
                if ((floatMultiTaskIndicatorView2 != null ? floatMultiTaskIndicatorView2.getParent() : null) != null) {
                    m2.s("MicroMsg.FloatMultiTaskIndicatorController", "attachFloatIndicatorView, already attached", null);
                } else if (viewGroupA != null) {
                    int childCount = viewGroupA.getChildCount();
                    int i16 = 0;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= childCount) {
                            break;
                        }
                        if (viewGroupA.getChildAt(i17) instanceof FloatMultiTaskIndicatorView) {
                            viewGroupA.removeViewAt(i17);
                            break;
                        }
                        i17++;
                    }
                    int childCount2 = viewGroupA.getChildCount();
                    int childCount3 = viewGroupA.getChildCount();
                    while (true) {
                        if (i16 >= childCount3) {
                            break;
                        }
                        if (viewGroupA.getChildAt(i16) instanceof SwipeBackLayout) {
                            childCount2 = i16 + 1;
                            break;
                        }
                        i16++;
                    }
                    viewGroupA.addView(eVar.f380227d, childCount2);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.FloatMultiTaskIndicatorController", e16, "attachFloatIndicatorView exception:%s", e16);
            }
        }
        return f0.f319900a;
    }
}
