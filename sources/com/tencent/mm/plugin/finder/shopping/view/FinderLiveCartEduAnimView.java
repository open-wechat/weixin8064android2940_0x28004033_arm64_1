package com.tencent.mm.plugin.finder.shopping.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import oh5.f0;
import uh5.a;
import uh5.f;
import us4.n;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\n\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/view/FinderLiveCartEduAnimView;", "Landroid/widget/FrameLayout;", "", "isFav", "Loh5/f0;", "setWording", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveCartEduAnimView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final View f118838d;

    /* renamed from: e, reason: collision with root package name */
    public final View f118839e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f118840f;

    /* renamed from: g, reason: collision with root package name */
    public final View f118841g;

    /* renamed from: h, reason: collision with root package name */
    public final View f118842h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCartEduAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f44958e43, (ViewGroup) this, true);
        o.f(viewInflate, "inflate(...)");
        this.f118838d = viewInflate;
        View viewFindViewById = findViewById(R.id.t5w);
        o.f(viewFindViewById, "findViewById(...)");
        this.f118839e = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f40666cu2);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f118840f = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.t_f);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f118841g = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tld);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f118842h = viewFindViewById4;
        c();
    }

    private final void setWording(boolean z16) {
        TextView textView = this.f118840f;
        if (z16) {
            textView.setText(getContext().getString(R.string.nnk));
        } else {
            textView.setText(getContext().getString(R.string.nnh));
        }
    }

    public final Object a(Continuation continuation) {
        r rVar = new r(f.b(continuation), 1);
        rVar.j();
        n nVar = new n(rVar);
        View view = this.f118839e;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(200L);
        View view2 = this.f118841g;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(500L);
        View view3 = this.f118842h;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view3, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat4.setDuration(500L);
        objectAnimatorOfFloat4.setStartDelay(200L);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat5.setDuration(200L);
        objectAnimatorOfFloat5.setStartDelay(500L);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat6.setDuration(200L);
        objectAnimatorOfFloat6.setStartDelay(700L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
        animatorSet.addListener(new zk2.n(nVar));
        animatorSet.start();
        Object objI = rVar.i();
        return objI == a.f373049d ? objI : f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(boolean r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.shopping.view.FinderLiveCartEduAnimView.b(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c() {
        View view = this.f118838d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveCartEduAnimView", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveCartEduAnimView", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f118839e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveCartEduAnimView", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveCartEduAnimView", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view3 = this.f118839e;
        view3.setScaleX(1.0f);
        view3.setScaleY(1.0f);
        this.f118840f.setAlpha(0.0f);
        View view4 = this.f118841g;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveCartEduAnimView", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view4.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveCartEduAnimView", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view5 = this.f118842h;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList4);
        ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveCartEduAnimView", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view5.setAlpha(((Float) arrayList4.get(0)).floatValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveCartEduAnimView", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveCartEduAnimView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f44958e43, (ViewGroup) this, true);
        o.f(viewInflate, "inflate(...)");
        this.f118838d = viewInflate;
        View viewFindViewById = findViewById(R.id.t5w);
        o.f(viewFindViewById, "findViewById(...)");
        this.f118839e = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f40666cu2);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f118840f = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.t_f);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f118841g = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tld);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f118842h = viewFindViewById4;
        c();
    }
}
