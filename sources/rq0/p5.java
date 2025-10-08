package rq0;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.moviecomposing.Timeline;
import java.util.Map;

/* loaded from: classes6.dex */
public final class p5 extends ao0.p {

    /* renamed from: w */
    public final oh5.g f348248w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f348248w = oh5.h.a(o5.f348217d);
    }

    public final zj0.l0 O3() {
        return (zj0.l0) ((oh5.n) this.f348248w).getValue();
    }

    public final void P3(Timeline timeline) {
        kotlin.jvm.internal.o.g(timeline, "timeline");
        js0.m7 m7Var = (js0.m7) O3();
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.l1(m7Var, timeline, null), 3, null);
    }

    public final void Q3(String exportScene, Map exportParams) {
        kotlin.jvm.internal.o.g(exportScene, "exportScene");
        kotlin.jvm.internal.o.g(exportParams, "exportParams");
        js0.m7 m7Var = (js0.m7) O3();
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.m1(m7Var, exportScene, exportParams, null), 3, null);
    }

    public final void R3(String batchClippingID) {
        kotlin.jvm.internal.o.g(batchClippingID, "batchClippingID");
        js0.m7 m7Var = (js0.m7) O3();
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.s2(m7Var, batchClippingID, null), 3, null);
    }

    public final void S3(float f16, float f17, float f18, float f19, float f26, float f27) {
        js0.m7 m7Var = (js0.m7) O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.t2(m7Var, f16, f17, f18, f19, f26, f27, null), 3, null);
    }

    public final void T3(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        js0.m7 m7Var = (js0.m7) O3();
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.x4(m7Var, text, null), 3, null);
    }

    public final void U3() {
        js0.m7 m7Var = (js0.m7) O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.f5(m7Var, null), 3, null);
    }

    public final void V3(String reportingEventName, String reportingEventDetails) {
        kotlin.jvm.internal.o.g(reportingEventName, "reportingEventName");
        kotlin.jvm.internal.o.g(reportingEventDetails, "reportingEventDetails");
        ((js0.m7) O3()).Ta(reportingEventName, reportingEventDetails);
    }
}
