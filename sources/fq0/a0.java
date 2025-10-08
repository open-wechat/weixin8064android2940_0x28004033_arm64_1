package fq0;

import android.content.Context;
import android.content.res.Resources;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.m95;

/* loaded from: classes12.dex */
public final class a0 extends zo0.a {

    /* renamed from: r1, reason: collision with root package name */
    public final float f232693r1;

    /* renamed from: s1, reason: collision with root package name */
    public final int f232694s1;

    /* renamed from: t1, reason: collision with root package name */
    public final oh5.g f232695t1;

    /* renamed from: u1, reason: collision with root package name */
    public final wo0.c f232696u1;

    /* renamed from: v1, reason: collision with root package name */
    public s f232697v1;

    /* renamed from: w1, reason: collision with root package name */
    public t f232698w1;

    /* renamed from: x1, reason: collision with root package name */
    public final aq0.b f232699x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f232693r1 = js4.m.a(context).getDimension(R.dimen.f36550dv);
        this.f232694s1 = js4.m.a(context).getDimensionPixelSize(R.dimen.f37373al1);
        this.f232695t1 = oh5.h.a(new y(context, this));
        this.f232696u1 = new wo0.c(js4.m.a(context).getDimensionPixelSize(R.dimen.f36550dv), js4.m.a(context).getDimensionPixelSize(R.dimen.f36490c9), 0, 0, 0, null, 56, null);
        this.f232698w1 = t.f232793e;
        this.f232699x1 = new aq0.b(new x(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getInitTranslationY() {
        return ((getHeight() - getContentContainer().getHeight()) - this.f232694s1) + this.f232693r1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getRecommendTitleView() {
        return (View) ((oh5.n) this.f232695t1).getValue();
    }

    @Override // zo0.t
    public void L() {
        getNextBtn().setVisibility(8);
    }

    @Override // zo0.t
    public void O() throws Resources.NotFoundException {
        super.O();
        if (t.f232792d == this.f232698w1) {
            U();
        }
    }

    @Override // zo0.t
    public void P() {
        super.P();
        if (t.f232792d == this.f232698w1) {
            V();
        }
    }

    public final void U() {
        getRecommendTitleView().animate().translationY(getInitTranslationY() - this.f232693r1).alpha(1.0f).setDuration(200L).withStartAction(new u(this)).start();
    }

    public final void V() {
        getInitTranslationY();
        getRecommendTitleView().animate().translationY(getInitTranslationY()).alpha(0.0f).setDuration(200L).withEndAction(new v(this)).start();
    }

    public final void W(eq0.b result) {
        kotlin.jvm.internal.o.g(result, "result");
        if (getHeight() <= 0) {
            post(new z(this, result));
            return;
        }
        if (!result.f223070a) {
            this.f232698w1 = t.f232793e;
            V();
        } else if (this.f232698w1 == t.f232793e) {
            this.f232698w1 = t.f232792d;
            U();
        }
        LinkedList linkedList = result.f223071b;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(new dq0.a((m95) it.next(), false));
        }
        this.f232699x1.w(arrayList);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.y
    public int getEditTextMaxLineOnExpand() {
        return 1;
    }

    @Override // zo0.t, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() throws Resources.NotFoundException {
        super.p();
        View recommendTitleView = getRecommendTitleView();
        kotlin.jvm.internal.o.f(recommendTitleView, "<get-recommendTitleView>(...)");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(recommendTitleView, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subpanels/ComposingAddTitlePanel", "onAttached", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        recommendTitleView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recommendTitleView, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subpanels/ComposingAddTitlePanel", "onAttached", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        addView(getRecommendTitleView());
        post(new w(this));
        RecyclerView recyclerView = (RecyclerView) getRecommendTitleView().findViewById(R.id.rwq);
        recyclerView.setAdapter(this.f232699x1);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        if (recyclerView.getItemDecorationCount() <= 0) {
            recyclerView.N(this.f232696u1);
        }
    }

    public final void setRecommendTitleSelector(s selector) {
        kotlin.jvm.internal.o.g(selector, "selector");
        this.f232697v1 = selector;
    }

    public final void setTextFilter$plugin_mj_template_release(InputFilter filter) {
        kotlin.jvm.internal.o.g(filter, "filter");
        getEditText().setFilters(new InputFilter[]{filter});
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.y, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void t() {
        ViewParent parent = getRecommendTitleView().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(getRecommendTitleView());
        }
        getRecommendTitleView().clearAnimation();
        this.f232698w1 = t.f232793e;
        this.f232697v1 = null;
        super.t();
    }
}
