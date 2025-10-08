package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class iu implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public float f159526d;

    /* renamed from: e, reason: collision with root package name */
    public float f159527e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f159528f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbsSnsUploadSayFooter f159529g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WrapScollview f159530h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ lu f159531i;

    public iu(AbsSnsUploadSayFooter absSnsUploadSayFooter, WrapScollview wrapScollview, lu luVar) {
        this.f159529g = absSnsUploadSayFooter;
        this.f159530h = wrapScollview;
        this.f159531i = luVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v16, MotionEvent event) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper$setUpView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUploadInputScrollHelper$setUpView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(event, "event");
        if (v16.getId() != R.id.n7y) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/SnsUploadInputScrollHelper$setUpView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper$setUpView$1");
            return false;
        }
        boolean z16 = this.f159529g.getVisibility() == 0;
        int action = event.getAction();
        lu luVar = this.f159531i;
        if (action == 0) {
            event.getX();
            this.f159526d = event.getY();
            this.f159527e = 0.0f;
        } else {
            int action2 = event.getAction();
            WrapScollview wrapScollview = this.f159530h;
            if (action2 == 2) {
                if (z16) {
                    wrapScollview.setCheckInterceptTouchEventByCheckArea(true);
                    float y16 = this.f159527e + (event.getY() - this.f159526d);
                    this.f159527e = y16;
                    if (Math.abs(y16) >= 50.0f) {
                        luVar.getClass();
                        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
                        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
                        Context context = luVar.f159872a;
                        SnsUploadUI snsUploadUI = context instanceof SnsUploadUI ? (SnsUploadUI) context : null;
                        if (snsUploadUI != null) {
                            snsUploadUI.d7();
                        }
                        this.f159528f = true;
                        this.f159527e = 0.0f;
                        z16 = false;
                    }
                }
                if (!z16) {
                    wrapScollview.setCheckInterceptTouchEventByCheckArea(false);
                }
            } else if (event.getAction() == 1) {
                wrapScollview.setCheckInterceptTouchEventByCheckArea(false);
            }
        }
        lu.c(luVar);
        event.getAction();
        boolean z17 = this.f159528f;
        ie0.a.i(z17, this, "com/tencent/mm/plugin/sns/ui/SnsUploadInputScrollHelper$setUpView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper$setUpView$1");
        return z17;
    }
}
