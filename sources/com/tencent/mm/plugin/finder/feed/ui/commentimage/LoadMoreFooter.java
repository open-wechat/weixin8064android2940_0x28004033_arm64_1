package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00038\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter;", "Landroid/widget/FrameLayout;", "Li75/c;", "Landroid/view/View;", "f", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lm75/c;", "g", "Lm75/c;", "getSpinnerStyle", "()Lm75/c;", "spinnerStyle", "Lkotlin/Function0;", "Loh5/f0;", "h", "Ldi5/a;", "getOnRefreshStateNone", "()Ldi5/a;", "setOnRefreshStateNone", "(Ldi5/a;)V", "onRefreshStateNone", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LoadMoreFooter extends FrameLayout implements i75.c {

    /* renamed from: d, reason: collision with root package name */
    public final View f104039d;

    /* renamed from: e, reason: collision with root package name */
    public final View f104040e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final View view;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final m75.c spinnerStyle;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public di5.a onRefreshStateNone;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadMoreFooter(Context context, AttributeSet attributeSet) {
        ViewGroup.LayoutParams layoutParams;
        super(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
        this.view = this;
        this.spinnerStyle = m75.c.f303054b;
        m75.b bVar = m75.b.f303034m;
        View.inflate(context, R.layout.e9q, this);
        View viewFindViewById = findViewById(R.id.ilg);
        this.f104039d = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), 0);
        }
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.height = (int) getResources().getDimension(R.dimen.f36468bp);
            viewFindViewById.setLayoutParams(layoutParams);
        }
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(viewFindViewById, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = findViewById(R.id.ilh);
        this.f104040e = viewFindViewById2;
        if (viewFindViewById2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(iIntValue2));
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(viewFindViewById2, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // i75.c
    public boolean a(boolean z16) {
        Integer num;
        int i16;
        int i17;
        View view = this.f104040e;
        View view2 = this.f104039d;
        if (z16) {
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                i17 = 0;
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(view2, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                i17 = 0;
            }
            if (view == null) {
                return true;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue2 = ((Integer) arrayList3.get(i17)).intValue();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(iIntValue2));
            Collections.reverse(arrayList4);
            ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList4.get(i17)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(view, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        if (view2 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            i16 = 0;
            ie0.a.d(view2, arrayList5.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue3 = ((Integer) arrayList5.get(0)).intValue();
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(Integer.valueOf(iIntValue3));
            Collections.reverse(arrayList6);
            ie0.a.d(view2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            num = 0;
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(view2, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            num = 0;
            i16 = 0;
        }
        if (view == null) {
            return true;
        }
        ArrayList arrayList7 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList7.add(num);
        Collections.reverse(arrayList7);
        int i18 = i16;
        ie0.a.d(view, arrayList7.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue4 = ((Integer) arrayList7.get(i18)).intValue();
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(Integer.valueOf(iIntValue4));
        Collections.reverse(arrayList8);
        ie0.a.d(view, arrayList8.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList8.get(i18)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/commentimage/LoadMoreFooter", "setNoMoreData", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(view, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    @Override // k75.e
    public void b(i75.f refreshLayout, m75.b oldState, m75.b newState) {
        di5.a aVar;
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        kotlin.jvm.internal.o.g(oldState, "oldState");
        kotlin.jvm.internal.o.g(newState, "newState");
        if (oldState == newState || newState != m75.b.f303037p || (aVar = this.onRefreshStateNone) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // i75.g
    public void c(float f16, int i16, int i17) {
    }

    @Override // i75.g
    public void e(i75.f refreshLayout, int i16, int i17) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void f(i75.f refreshLayout, int i16, int i17) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
    }

    @Override // i75.g
    public void g(i75.e kernel, int i16, int i17) {
        kotlin.jvm.internal.o.g(kernel, "kernel");
    }

    public final di5.a getOnRefreshStateNone() {
        return this.onRefreshStateNone;
    }

    @Override // i75.g
    public m75.c getSpinnerStyle() {
        return this.spinnerStyle;
    }

    @Override // i75.g
    public View getView() {
        return this.view;
    }

    @Override // i75.g
    public int h(i75.f refreshLayout, boolean z16) {
        kotlin.jvm.internal.o.g(refreshLayout, "refreshLayout");
        return 0;
    }

    @Override // i75.g
    public void i(boolean z16, float f16, int i16, int i17, int i18) {
    }

    public final void setOnRefreshStateNone(di5.a aVar) {
        this.onRefreshStateNone = aVar;
    }
}
