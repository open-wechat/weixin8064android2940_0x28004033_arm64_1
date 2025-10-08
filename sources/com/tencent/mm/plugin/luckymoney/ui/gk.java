package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class gk implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f138326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lk f138327e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f138328f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f138329g;

    public gk(int i16, lk lkVar, ImageView imageView, ImageView imageView2) {
        this.f138326d = i16;
        this.f138327e = lkVar;
        this.f138328f = imageView;
        this.f138329g = imageView2;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        int i16 = this.f138326d;
        ImageView imageView = this.f138328f;
        lk lkVar = this.f138327e;
        if (i16 != 2) {
            View view = lkVar.f138534e;
            if (view == null) {
                kotlin.jvm.internal.o.o("pagLl");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeItemDetailDecorationEnvelopeDynamicUIC$renderEnvelopeDynamic$1", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeItemDetailDecorationEnvelopeDynamicUIC$renderEnvelopeDynamic$1", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(4);
            return;
        }
        View view2 = lkVar.f138536g;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("pagWidgetLl");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeItemDetailDecorationEnvelopeDynamicUIC$renderEnvelopeDynamic$1", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeItemDetailDecorationEnvelopeDynamicUIC$renderEnvelopeDynamic$1", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = lkVar.f138536g;
        if (view3 != null) {
            view3.postDelayed(new fk(this.f138329g, imageView), 100L);
        } else {
            kotlin.jvm.internal.o.o("pagWidgetLl");
            throw null;
        }
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
