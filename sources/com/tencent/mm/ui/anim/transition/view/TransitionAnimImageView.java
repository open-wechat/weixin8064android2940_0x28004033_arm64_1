package com.tencent.mm.ui.anim.transition.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ow4.a;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/ui/anim/transition/view/TransitionAnimImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Low4/a;", "Landroid/view/View;", "f", "Landroid/view/View;", "getBindingLayout", "()Landroid/view/View;", "setBindingLayout", "(Landroid/view/View;)V", "bindingLayout", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class TransitionAnimImageView extends AppCompatImageView implements a {

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public View bindingLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionAnimImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    public final View getBindingLayout() {
        return this.bindingLayout;
    }

    @Override // ow4.a
    public void k(boolean z16) {
        if (!z16) {
            View view = this.bindingLayout;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/anim/transition/view/TransitionAnimImageView", "showBindView", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/ui/anim/transition/view/TransitionAnimImageView", "showBindView", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        View view2 = this.bindingLayout;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/anim/transition/view/TransitionAnimImageView", "showBindView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/anim/transition/view/TransitionAnimImageView", "showBindView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = this.bindingLayout;
        if (view3 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = c.f279565a;
        arrayList3.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/anim/transition/view/TransitionAnimImageView", "showBindView", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/ui/anim/transition/view/TransitionAnimImageView", "showBindView", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // ow4.a
    public void q() {
        View view = this.bindingLayout;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() != null) {
                setImageDrawable(imageView.getDrawable());
            }
        }
    }

    public final void setBindingLayout(View view) {
        this.bindingLayout = view;
    }
}
