package np0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.voice.MCVoiceInputLayout;
import com.tencent.mm.ui.ad;
import cp0.r6;
import cp0.s6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class d extends BaseComposingPanel {
    public MCVoiceInputLayout A;
    public LinearLayoutCompat B;
    public HorizontalScrollView C;
    public View D;
    public View E;
    public View F;
    public View G;
    public final int H;
    public final int I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context, null, 0, 6, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.H = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 40);
        this.I = js4.m.a(context).getDimensionPixelSize(R.dimen.ag2);
    }

    public final void B(View view, boolean z16) {
        float f16;
        if (z16) {
            r6 r6Var = s6.f205032d;
            f16 = 1.0f;
        } else {
            r6 r6Var2 = s6.f205032d;
            f16 = 0.3f;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "setEditItemEnabled", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "setEditItemEnabled", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public final void C(double d16) {
        View view = this.F;
        if (view == null) {
            kotlin.jvm.internal.o.o("volumeButton");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = ((int) d16) + this.H;
        view.setLayoutParams(layoutParams2);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public ao0.g0 b() {
        return new ao0.f0(true);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.djo, bodyContainerLayout);
        View viewFindViewById = findViewById(R.id.qm5);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        setNarrationLayout$plugin_mj_template_release((MCVoiceInputLayout) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.qm6);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        setNarrationSegmentEditOptContainer$plugin_mj_template_release((LinearLayoutCompat) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.qhv);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.C = (HorizontalScrollView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.qr7);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.D = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.qr6);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.E = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.q3p);
        viewFindViewById6.setOnClickListener(new b(this));
        this.F = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.or);
        viewFindViewById7.setOnClickListener(c.f313079d);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById7, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById7.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById7, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.G = viewFindViewById7;
        LinearLayoutCompat narrationSegmentEditOptContainer$plugin_mj_template_release = getNarrationSegmentEditOptContainer$plugin_mj_template_release();
        mr0.s sVar = mr0.s.f306316a;
        narrationSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(narrationSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338320s, R.string.lwo, R.drawable.aqu, narrationSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.dv), new k2(this)));
        View view = new View(narrationSegmentEditOptContainer$plugin_mj_template_release.getContext());
        view.setTag(a.f313056d);
        LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(view.getContext().getResources().getDimensionPixelSize(R.dimen.bh), view.getContext().getResources().getDimensionPixelSize(R.dimen.cs));
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = view.getContext().getResources().getDimensionPixelSize(R.dimen.c8);
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = view.getContext().getResources().getDimensionPixelSize(R.dimen.dv);
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(-1);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.1f));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel_menuKt", "createBottomMenu", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel_menuKt", "createBottomMenu", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        narrationSegmentEditOptContainer$plugin_mj_template_release.addView(view);
        narrationSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(narrationSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338309e, R.string.ll8, R.drawable.cmv, narrationSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.dv), new l2(this)));
        narrationSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(narrationSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338321t, R.string.lwn, R.drawable.cpl, narrationSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.dv), new m2(this)));
        View viewA = sVar.a(narrationSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338312h, R.string.llc, R.drawable.cn0, narrationSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.dv), new n2(this));
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewA, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel_menuKt", "createBottomMenu", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel_menuKt", "createBottomMenu", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        narrationSegmentEditOptContainer$plugin_mj_template_release.addView(viewA);
        View view2 = new View(narrationSegmentEditOptContainer$plugin_mj_template_release.getContext());
        LinearLayoutCompat.LayoutParams layoutParams2 = new LinearLayoutCompat.LayoutParams(view2.getContext().getResources().getDimensionPixelSize(R.dimen.bh), view2.getContext().getResources().getDimensionPixelSize(R.dimen.cs));
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = view2.getContext().getResources().getDimensionPixelSize(R.dimen.c8);
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = view2.getContext().getResources().getDimensionPixelSize(R.dimen.dv);
        view2.setLayoutParams(layoutParams2);
        view2.setBackgroundColor(-1);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Float.valueOf(0.1f));
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel_menuKt", "createBottomMenu", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList4.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel_menuKt", "createBottomMenu", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        narrationSegmentEditOptContainer$plugin_mj_template_release.addView(view2);
        narrationSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(narrationSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338322u, R.string.hk, R.drawable.lr, narrationSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.dv), new o2(this)));
        narrationSegmentEditOptContainer$plugin_mj_template_release.addView(sVar.a(narrationSegmentEditOptContainer$plugin_mj_template_release, qo0.a.f338323v, R.string.iu, R.drawable.n3, narrationSegmentEditOptContainer$plugin_mj_template_release.getContext().getResources().getDimensionPixelSize(R.dimen.dv), new p2(this)));
    }

    public final MCVoiceInputLayout getNarrationLayout$plugin_mj_template_release() {
        MCVoiceInputLayout mCVoiceInputLayout = this.A;
        if (mCVoiceInputLayout != null) {
            return mCVoiceInputLayout;
        }
        kotlin.jvm.internal.o.o("narrationLayout");
        throw null;
    }

    public final LinearLayoutCompat getNarrationSegmentEditOptContainer$plugin_mj_template_release() {
        LinearLayoutCompat linearLayoutCompat = this.B;
        if (linearLayoutCompat != null) {
            return linearLayoutCompat;
        }
        kotlin.jvm.internal.o.o("narrationSegmentEditOptContainer");
        throw null;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public boolean n(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return true;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        HorizontalScrollView horizontalScrollView = this.C;
        if (horizontalScrollView != null) {
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.b(this, horizontalScrollView, Integer.valueOf(this.I));
        } else {
            kotlin.jvm.internal.o.o("containerOfOptContainer");
            throw null;
        }
    }

    public final void setNarrationLayout$plugin_mj_template_release(MCVoiceInputLayout mCVoiceInputLayout) {
        kotlin.jvm.internal.o.g(mCVoiceInputLayout, "<set-?>");
        this.A = mCVoiceInputLayout;
    }

    public final void setNarrationSegmentEditOptContainer$plugin_mj_template_release(LinearLayoutCompat linearLayoutCompat) {
        kotlin.jvm.internal.o.g(linearLayoutCompat, "<set-?>");
        this.B = linearLayoutCompat;
    }
}
