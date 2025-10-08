package xq0;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class w1 implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final View f426790d;

    /* renamed from: e, reason: collision with root package name */
    public final View f426791e;

    /* renamed from: f, reason: collision with root package name */
    public final View f426792f;

    /* renamed from: g, reason: collision with root package name */
    public final z f426793g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f426794h;

    public w1(View moreTemplateBtn, View bottomShadow, View sideShadow, z controller) {
        kotlin.jvm.internal.o.g(moreTemplateBtn, "moreTemplateBtn");
        kotlin.jvm.internal.o.g(bottomShadow, "bottomShadow");
        kotlin.jvm.internal.o.g(sideShadow, "sideShadow");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f426790d = moreTemplateBtn;
        this.f426791e = bottomShadow;
        this.f426792f = sideShadow;
        this.f426793g = controller;
        this.f426794h = true;
        MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) moreTemplateBtn.findViewById(R.id.f43439o14);
        mMRoundCornerImageView.setBackgroundColor(-16777216);
        mMRoundCornerImageView.setImageResource(R.drawable.cpj);
        TextView textView = (TextView) moreTemplateBtn.findViewById(R.id.o1a);
        textView.setText(is4.a.r(moreTemplateBtn.getContext(), R.string.f48913ly0));
        sj.a(textView);
        moreTemplateBtn.setBackgroundColor(-16777216);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(moreTemplateBtn, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "<init>", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/IShootComposingController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        moreTemplateBtn.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(moreTemplateBtn, "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "<init>", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/IShootComposingController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(bottomShadow, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "<init>", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/IShootComposingController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        bottomShadow.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(bottomShadow, "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "<init>", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/IShootComposingController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(sideShadow, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "<init>", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/IShootComposingController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        sideShadow.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(sideShadow, "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "<init>", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/tencent/mm/mj_publisher/finder/shoot_composing/IShootComposingController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        moreTemplateBtn.setOnClickListener(new s1(this));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (this.f426794h && i16 != this.f426790d.getVisibility()) {
            if (i16 != 0) {
                kw4.a.c(this.f426790d, 0, 0L, new t1(this, i16), 3, null);
                kw4.a.c(this.f426791e, 0, 0L, new u1(this, i16), 3, null);
                kw4.a.c(this.f426792f, 0, 0L, new v1(this, i16), 3, null);
                return;
            }
            View view = this.f426790d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view2 = this.f426790d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            kw4.a.b(this.f426790d, 0.0f, 0L, null, 7, null);
            View view3 = this.f426791e;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view4 = this.f426791e;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            kw4.a.b(this.f426791e, 0.0f, 0L, null, 7, null);
            View view5 = this.f426792f;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view5.setAlpha(((Float) arrayList5.get(0)).floatValue());
            ie0.a.f(view5, "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view6 = this.f426792f;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/mj_publisher/finder/shoot_composing/MoreTemplatePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            kw4.a.b(this.f426792f, 0.0f, 0L, null, 7, null);
        }
    }
}
