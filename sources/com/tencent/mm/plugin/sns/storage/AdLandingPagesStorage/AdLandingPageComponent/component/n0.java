package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.view.animation.TranslateAnimation;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class n0 extends Handler {

    /* renamed from: a */
    public final /* synthetic */ q0 f155626a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(q0 q0Var, Looper looper) {
        super(looper);
        this.f155626a = q0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        TranslateAnimation translateAnimation;
        TranslateAnimation translateAnimation2;
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp$2");
        int i16 = message.what;
        q0 q0Var = this.f155626a;
        if (i16 == 1) {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            int i17 = q0Var.B;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            if (i17 == 0) {
                boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                SnsMethodCalculate.markStartTimeMs("doShow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                if (q0Var.f155683u.getVisibility() != 0) {
                    View view = q0Var.f155683u;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp", "doShow", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp", "doShow", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    q0Var.H();
                    q0Var.f155683u.clearAnimation();
                    if (zBooleanValue) {
                        TranslateAnimation translateAnimation3 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.5f, 1, 0.0f);
                        translateAnimation3.setInterpolator(new OvershootInterpolator(1.0f));
                        translateAnimation3.setDuration(700L);
                        q0Var.f155683u.startAnimation(translateAnimation3);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("doShow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            } else {
                boolean zBooleanValue2 = ((Boolean) message.obj).booleanValue();
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                int i18 = q0Var.C;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                SnsMethodCalculate.markStartTimeMs("doShow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                if (q0Var.f155683u.getVisibility() != 0) {
                    View view2 = q0Var.f155683u;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp", "doShow", "(ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp", "doShow", "(ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    q0Var.H();
                    q0Var.f155683u.clearAnimation();
                    if (zBooleanValue2) {
                        float height = (q0Var.f155683u.getHeight() * 1.5f) / q0Var.f155683u.getWidth();
                        if (i18 == 0) {
                            translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.5f, 1, 0.0f);
                        } else {
                            translateAnimation2 = i18 == 90 ? new TranslateAnimation(1, -height, 1, 0.0f, 1, 0.0f, 1, 0.0f) : new TranslateAnimation(1, height, 1, 0.0f, 1, 0.0f, 1, 0.0f);
                        }
                        translateAnimation2.setInterpolator(new OvershootInterpolator(1.0f));
                        translateAnimation2.setDuration(700L);
                        q0Var.f155683u.startAnimation(translateAnimation2);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("doShow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            }
        } else if (i16 == 2) {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            int i19 = q0Var.B;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            if (i19 == 0) {
                boolean zBooleanValue3 = ((Boolean) message.obj).booleanValue();
                SnsMethodCalculate.markStartTimeMs("doHide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                if (q0Var.f155683u.getVisibility() == 0) {
                    View view3 = q0Var.f155683u;
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp", "doHide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp", "doHide", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    q0Var.K();
                    q0Var.f155683u.clearAnimation();
                    if (zBooleanValue3) {
                        TranslateAnimation translateAnimation4 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.5f);
                        translateAnimation4.setDuration(400L);
                        q0Var.f155683u.startAnimation(translateAnimation4);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("doHide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            } else {
                boolean zBooleanValue4 = ((Boolean) message.obj).booleanValue();
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                int i26 = q0Var.C;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                SnsMethodCalculate.markStartTimeMs("doHide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                if (q0Var.f155683u.getVisibility() == 0) {
                    View view4 = q0Var.f155683u;
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp", "doHide", "(ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp", "doHide", "(ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    q0Var.K();
                    q0Var.f155683u.clearAnimation();
                    if (zBooleanValue4) {
                        float height2 = (q0Var.f155683u.getHeight() * 1.5f) / q0Var.f155683u.getWidth();
                        if (i26 == 0) {
                            translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.5f);
                        } else {
                            translateAnimation = i26 == 90 ? new TranslateAnimation(1, 0.0f, 1, -height2, 1, 0.0f, 1, 0.0f) : new TranslateAnimation(1, 0.0f, 1, height2, 1, 0.0f, 1, 0.0f);
                        }
                        translateAnimation.setDuration(400L);
                        q0Var.f155683u.startAnimation(translateAnimation);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("doHide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp$2");
    }
}
