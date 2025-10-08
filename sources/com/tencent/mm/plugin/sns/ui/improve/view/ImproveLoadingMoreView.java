package com.tencent.mm.plugin.sns.ui.improve.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.EndMaskView;
import com.tencent.mm.ui.ad;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import rz3.a0;
import rz3.b0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B%\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0011\u0010\u0015R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/view/ImproveLoadingMoreView;", "Landroid/widget/LinearLayout;", "Landroid/view/View;", "d", "Loh5/g;", "getLoadLayout", "()Landroid/view/View;", "loadLayout", "Lcom/tencent/mm/ui/EndMaskView;", "e", "getEndLineLayout", "()Lcom/tencent/mm/ui/EndMaskView;", "endLineLayout", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveLoadingMoreView extends LinearLayout {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f159243g = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g loadLayout;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g endLineLayout;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f159246f;

    public ImproveLoadingMoreView(Context context) {
        super(context);
        this.loadLayout = h.a(new b0(this));
        this.endLineLayout = h.a(new a0(this));
        ad.b(getContext()).inflate(R.layout.cs5, (ViewGroup) this, true);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f159246f = (ImageView) findViewById(R.id.f39621qn);
    }

    private final EndMaskView getEndLineLayout() {
        SnsMethodCalculate.markStartTimeMs("getEndLineLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
        Object value = this.endLineLayout.getValue();
        o.f(value, "getValue(...)");
        EndMaskView endMaskView = (EndMaskView) value;
        SnsMethodCalculate.markEndTimeMs("getEndLineLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
        return endMaskView;
    }

    private final View getLoadLayout() {
        SnsMethodCalculate.markStartTimeMs("getLoadLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
        Object value = this.loadLayout.getValue();
        o.f(value, "getValue(...)");
        View view = (View) value;
        SnsMethodCalculate.markEndTimeMs("getLoadLayout", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
        return view;
    }

    public final void a(String str) {
        SnsMethodCalculate.markStartTimeMs("showEndLine", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
        SnsMethodCalculate.markStartTimeMs("finishAnimation", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
        ImageView imageView = this.f159246f;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        SnsMethodCalculate.markEndTimeMs("finishAnimation", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
        View loadLayout = getLoadLayout();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(loadLayout, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/ImproveLoadingMoreView", "showEndLine", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        loadLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(loadLayout, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveLoadingMoreView", "showEndLine", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getEndLineLayout().setVisibility(0);
        if (TextUtils.isEmpty(str)) {
            getEndLineLayout().b();
        } else {
            EndMaskView endLineLayout = getEndLineLayout();
            o.d(str);
            endLineLayout.getClass();
            View viewFindViewById = endLineLayout.findViewById(R.id.tcc);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/EndMaskView", "showTipsWithoutEndLine", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/ui/EndMaskView", "showTipsWithoutEndLine", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = endLineLayout.findViewById(R.id.tso);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/ui/EndMaskView", "showTipsWithoutEndLine", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(viewFindViewById2, "com/tencent/mm/ui/EndMaskView", "showTipsWithoutEndLine", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = endLineLayout.f185049d;
            textView.setText(str);
            textView.setVisibility(0);
            endLineLayout.f185051f.setVisibility(8);
            endLineLayout.f185050e.setVisibility(8);
        }
        setImportantForAccessibility(2);
        SnsMethodCalculate.markEndTimeMs("showEndLine", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
        View loadLayout = getLoadLayout();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(loadLayout, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/view/ImproveLoadingMoreView", "startAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        loadLayout.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(loadLayout, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveLoadingMoreView", "startAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getEndLineLayout().setVisibility(8);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        ImageView imageView = this.f159246f;
        if (imageView != null) {
            imageView.startAnimation(rotateAnimation);
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView");
    }

    public ImproveLoadingMoreView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.loadLayout = h.a(new b0(this));
        this.endLineLayout = h.a(new a0(this));
        ad.b(getContext()).inflate(R.layout.cs5, (ViewGroup) this, true);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f159246f = (ImageView) findViewById(R.id.f39621qn);
    }

    public ImproveLoadingMoreView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.loadLayout = h.a(new b0(this));
        this.endLineLayout = h.a(new a0(this));
        ad.b(getContext()).inflate(R.layout.cs5, (ViewGroup) this, true);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f159246f = (ImageView) findViewById(R.id.f39621qn);
    }
}
