package vi3;

import android.os.Bundle;
import android.util.Range;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ oh5.l f382682d;

    /* renamed from: e */
    public final /* synthetic */ ProfessionalCameraKitPluginLayout f382683e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(oh5.l lVar, ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f382682d = lVar;
        this.f382683e = professionalCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f382682d, this.f382683e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r0 r0Var = (r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Bundle bundle = (Bundle) this.f382682d.f319908e;
        ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout = this.f382683e;
        if (bundle != null) {
            float f16 = bundle.getFloat("camera_float_1");
            float f17 = bundle.getFloat("camera_float_2");
            float f18 = bundle.getFloat("camera_float_3");
            s sVar = professionalCameraKitPluginLayout.H;
            Range range = new Range(new Float(f16), new Float(f17));
            sVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKitIndicatorPlugin", "initIndicatorData >> " + range + ", " + f18, null);
            sVar.f382711z = ((float) fi5.d.b(f18 * 10.0f)) / 10.0f;
            sVar.A = range;
            Object lower = range.getLower();
            kotlin.jvm.internal.o.f(lower, "getLower(...)");
            float fFloatValue = ((Number) lower).floatValue();
            HashMap map = sVar.f382709x;
            if (0.0f < fFloatValue) {
                Object lower2 = range.getLower();
                kotlin.jvm.internal.o.f(lower2, "getLower(...)");
                if (((Number) lower2).floatValue() < 1.0f) {
                    kotlin.jvm.internal.o.f(range.getLower(), "getLower(...)");
                    map.put(1, Float.valueOf(fi5.d.b(((Number) r1).floatValue() * 10.0f) / 10.0f));
                }
            }
            Float f19 = (Float) range.getUpper();
            float f26 = 2;
            float f27 = 1;
            float fFloatValue2 = (((f19.floatValue() / f26) % f27) > 0.0f ? 1 : (((f19.floatValue() / f26) % f27) == 0.0f ? 0 : -1)) == 0 ? f19.floatValue() / f26 : (f19.floatValue() / f26) + f27;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKitIndicatorPlugin", "initIndicatorData >> " + fFloatValue2, null);
            if (fFloatValue2 > 2.0f) {
                map.put(2, Float.valueOf(1.0f));
                map.put(3, Float.valueOf(2.0f));
                map.put(4, Float.valueOf(fFloatValue2));
                map.put(5, f19);
            } else if (1.0f < fFloatValue2 && fFloatValue2 <= 2.0f) {
                map.put(2, Float.valueOf(1.0f));
                map.put(3, Float.valueOf(2.0f));
                map.put(5, f19);
            } else if (kotlin.jvm.internal.o.a(f19, 2.0f)) {
                map.put(2, Float.valueOf(1.0f));
                map.put(3, Float.valueOf(2.0f));
            } else if (kotlin.jvm.internal.o.a(f19, 1.0f) && (!map.isEmpty())) {
                map.put(2, Float.valueOf(1.0f));
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CameraKitIndicatorPlugin", "get indicator data is no support to show bar", null);
                View viewB = sVar.b();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorData", "(Landroid/util/Range;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewB, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorData", "(Landroid/util/Range;F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                sVar.E = false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKitIndicatorPlugin", "initIndicatorBar >> " + sVar.f382711z + ", " + sVar.A, null);
            View viewB2 = sVar.b();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewB2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewB2, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            sVar.E = true;
            sVar.l();
            if (map.containsKey(1)) {
                View viewJ = sVar.j();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewJ, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewJ.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewJ, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                sVar.j().setOnClickListener(sVar);
                Object value = ((oh5.n) sVar.f382699n).getValue();
                kotlin.jvm.internal.o.f(value, "getValue(...)");
                ((TextView) value).setText(String.valueOf(map.get(1)));
            }
            if (map.containsKey(2)) {
                View viewG = sVar.g();
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewG, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewG, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                sVar.g().setOnClickListener(sVar);
                Object value2 = ((oh5.n) sVar.f382701p).getValue();
                kotlin.jvm.internal.o.f(value2, "getValue(...)");
                TextView textView = (TextView) value2;
                Float f28 = (Float) map.get(2);
                textView.setText(String.valueOf(f28 != null ? Integer.valueOf((int) f28.floatValue()) : null));
            }
            if (map.containsKey(3)) {
                View viewH = sVar.h();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewH, arrayList5.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewH.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewH, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                sVar.h().setOnClickListener(sVar);
                Object value3 = ((oh5.n) sVar.f382703r).getValue();
                kotlin.jvm.internal.o.f(value3, "getValue(...)");
                TextView textView2 = (TextView) value3;
                Float f29 = (Float) map.get(3);
                textView2.setText(String.valueOf(f29 != null ? Integer.valueOf((int) f29.floatValue()) : null));
            }
            if (map.containsKey(4)) {
                View viewI = sVar.i();
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(viewI, arrayList6.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewI.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewI, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                sVar.i().setOnClickListener(sVar);
                Object value4 = ((oh5.n) sVar.f382705t).getValue();
                kotlin.jvm.internal.o.f(value4, "getValue(...)");
                TextView textView3 = (TextView) value4;
                Float f36 = (Float) map.get(4);
                textView3.setText(String.valueOf(f36 != null ? Integer.valueOf((int) f36.floatValue()) : null));
            }
            if (map.containsKey(5)) {
                View viewF = sVar.f();
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                ie0.a.d(viewF, arrayList7.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewF.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(viewF, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin", "initIndicatorBarView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                sVar.f().setOnClickListener(sVar);
                Object value5 = ((oh5.n) sVar.f382707v).getValue();
                kotlin.jvm.internal.o.f(value5, "getValue(...)");
                TextView textView4 = (TextView) value5;
                Float f37 = (Float) map.get(5);
                textView4.setText(String.valueOf(f37 != null ? Integer.valueOf((int) f37.floatValue()) : null));
            }
        }
        l5 l5Var = professionalCameraKitPluginLayout.D;
        if (l5Var.f382617f == 1 && l5Var.f382616e) {
            l5Var.f382615d.f298283e.setLightTorch(true);
        }
        return oh5.f0.f319900a;
    }
}
