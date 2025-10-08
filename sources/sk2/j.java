package sk2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class j extends UIComponent {

    /* renamed from: d */
    public final String f356978d;

    /* renamed from: e */
    public View f356979e;

    /* renamed from: f */
    public boolean f356980f;

    /* renamed from: g */
    public RecyclerView f356981g;

    /* renamed from: h */
    public FinderVideoLayout f356982h;

    /* renamed from: i */
    public ViewGroup f356983i;

    /* renamed from: m */
    public FinderFullSeekBarLayout f356984m;

    /* renamed from: n */
    public float f356985n;

    /* renamed from: o */
    public List f356986o;

    /* renamed from: p */
    public int f356987p;

    /* renamed from: q */
    public int f356988q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f356978d = "FinderShareGuideBaseUIC";
        this.f356985n = 1.0f;
        this.f356987p = -1;
        this.f356988q = -1;
    }

    public static /* synthetic */ void C3(j jVar, int i16, long j16, float f16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissLayout");
        }
        if ((i17 & 4) != 0) {
            f16 = 0.0f;
        }
        jVar.B3(i16, j16, f16);
    }

    public void B3(int i16, long j16, float f16) {
        View view;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy3;
        ViewPropertyAnimator duration3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate4;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy4;
        ViewPropertyAnimator duration4;
        ViewPropertyAnimator viewPropertyAnimatorAnimate5;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy5;
        ViewPropertyAnimator duration5;
        ViewPropertyAnimator viewPropertyAnimatorAnimate6;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy6;
        ViewPropertyAnimator duration6;
        ViewPropertyAnimator listener2;
        View view2;
        View viewFindViewById;
        View view3;
        View view4;
        View view5;
        View view6;
        float f17 = i16;
        boolean z16 = false;
        if (this.f356988q != 0) {
            RecyclerView recyclerView = this.f356981g;
            View view7 = null;
            h3 h3VarO0 = recyclerView != null ? recyclerView.o0(D3()) : null;
            View viewFindViewById2 = (h3VarO0 == null || (view6 = h3VarO0.itemView) == null) ? null : view6.findViewById(R.id.ee3);
            View viewFindViewById3 = (h3VarO0 == null || (view5 = h3VarO0.itemView) == null) ? null : view5.findViewById(R.id.g1y);
            View viewFindViewById4 = (h3VarO0 == null || (view4 = h3VarO0.itemView) == null) ? null : view4.findViewById(R.id.dq6);
            ImageView imageView = (h3VarO0 == null || (view3 = h3VarO0.itemView) == null) ? null : (ImageView) view3.findViewById(R.id.r2o);
            if (h3VarO0 != null && (view2 = h3VarO0.itemView) != null && (viewFindViewById = view2.findViewById(R.id.swl)) != null) {
                viewFindViewById.setTag(Boolean.FALSE);
                view7 = viewFindViewById;
            }
            if (viewFindViewById2 != null && (viewPropertyAnimatorAnimate6 = viewFindViewById2.animate()) != null && (viewPropertyAnimatorTranslationYBy6 = viewPropertyAnimatorAnimate6.translationYBy(f17)) != null && (duration6 = viewPropertyAnimatorTranslationYBy6.setDuration(j16)) != null && (listener2 = duration6.setListener(new g(this))) != null) {
                listener2.start();
            }
            float f18 = f16 > 0.0f ? f16 + f17 : f17;
            if (viewFindViewById3 != null && (viewPropertyAnimatorAnimate5 = viewFindViewById3.animate()) != null && (viewPropertyAnimatorTranslationYBy5 = viewPropertyAnimatorAnimate5.translationYBy(f18)) != null && (duration5 = viewPropertyAnimatorTranslationYBy5.setDuration(j16)) != null) {
                duration5.start();
            }
            if (view7 != null && (viewPropertyAnimatorAnimate4 = view7.animate()) != null && (viewPropertyAnimatorTranslationYBy4 = viewPropertyAnimatorAnimate4.translationYBy(f18)) != null && (duration4 = viewPropertyAnimatorTranslationYBy4.setDuration(j16)) != null) {
                duration4.start();
            }
            if (viewFindViewById4 != null && (viewPropertyAnimatorAnimate3 = viewFindViewById4.animate()) != null && (viewPropertyAnimatorTranslationYBy3 = viewPropertyAnimatorAnimate3.translationYBy(f18)) != null && (duration3 = viewPropertyAnimatorTranslationYBy3.setDuration(j16)) != null) {
                duration3.start();
            }
            if (imageView != null && (viewPropertyAnimatorAnimate2 = imageView.animate()) != null && (viewPropertyAnimatorTranslationYBy2 = viewPropertyAnimatorAnimate2.translationYBy(f18)) != null && (duration2 = viewPropertyAnimatorTranslationYBy2.setDuration(j16)) != null && (listener = duration2.setListener(new h(this, h3VarO0))) != null) {
                listener.start();
            }
            this.f356988q = 0;
        }
        View view8 = this.f356979e;
        if (view8 != null && view8.getVisibility() == 0) {
            z16 = true;
        }
        if (!z16 || (view = this.f356979e) == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (viewPropertyAnimatorTranslationYBy = viewPropertyAnimatorAlpha.translationYBy(f17)) == null || (duration = viewPropertyAnimatorTranslationYBy.setDuration(j16)) == null) {
            return;
        }
        duration.start();
    }

    public int D3() {
        return 0;
    }

    public abstract int E3();

    public void F3(List feeds) {
        kotlin.jvm.internal.o.g(feeds, "feeds");
        this.f356986o = feeds;
    }

    public void G3(RecyclerView recyclerView) {
        h3 h3VarO0;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f356981g = recyclerView;
        recyclerView.f(new f(this));
        int iE3 = E3();
        if (iE3 <= 0) {
            return;
        }
        RecyclerView recyclerView2 = this.f356981g;
        View view = (recyclerView2 == null || (h3VarO0 = recyclerView2.o0(D3())) == null) ? null : h3VarO0.itemView;
        ViewStub viewStub = view != null ? (ViewStub) view.findViewById(iE3) : null;
        this.f356979e = viewStub != null ? viewStub.inflate() : null;
        FinderVideoLayout finderVideoLayout = view != null ? (FinderVideoLayout) view.findViewById(R.id.e_k) : null;
        this.f356982h = finderVideoLayout;
        if (finderVideoLayout == null) {
            if (view != null) {
            }
            if (view != null) {
            }
        }
        this.f356983i = (ViewGroup) getActivity().findViewById(R.id.ee3);
        this.f356984m = view != null ? (FinderFullSeekBarLayout) view.findViewById(R.id.ghd) : null;
    }

    public final boolean I3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((u) d05.z.f207384a.a(activity).a(u.class)).f357007i;
    }

    public void J3() {
        View view;
        View view2;
        View view3;
        View view4 = this.f356979e;
        if (view4 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/finder/share/FinderShareGuideBaseUIC", "onDismiss", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/share/FinderShareGuideBaseUIC", "onDismiss", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        RecyclerView recyclerView = this.f356981g;
        View viewFindViewById = null;
        h3 h3VarO0 = recyclerView != null ? recyclerView.o0(D3()) : null;
        View viewFindViewById2 = (h3VarO0 == null || (view3 = h3VarO0.itemView) == null) ? null : view3.findViewById(R.id.ee3);
        View viewFindViewById3 = (h3VarO0 == null || (view2 = h3VarO0.itemView) == null) ? null : view2.findViewById(R.id.g1y);
        if (h3VarO0 != null && (view = h3VarO0.itemView) != null) {
            viewFindViewById = view.findViewById(R.id.dq6);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setTranslationY(0.0f);
        }
        if (viewFindViewById3 != null) {
            viewFindViewById3.setTranslationY(0.0f);
        }
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setTranslationY(0.0f);
    }

    public void K3(float f16) {
        View view = this.f356979e;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/share/FinderShareGuideBaseUIC", "onScrollDown", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/share/FinderShareGuideBaseUIC", "onScrollDown", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void L3(float f16, long j16) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy3;
        ViewPropertyAnimator duration3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate4;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy4;
        ViewPropertyAnimator duration4;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy5;
        ViewPropertyAnimator duration5;
        View view;
        View viewFindViewById;
        View view2;
        View view3;
        View view4;
        View view5;
        RecyclerView recyclerView = this.f356981g;
        View view6 = null;
        h3 h3VarO0 = recyclerView != null ? recyclerView.o0(D3()) : null;
        View viewFindViewById2 = (h3VarO0 == null || (view5 = h3VarO0.itemView) == null) ? null : view5.findViewById(R.id.ee3);
        View viewFindViewById3 = (h3VarO0 == null || (view4 = h3VarO0.itemView) == null) ? null : view4.findViewById(R.id.g1y);
        View viewFindViewById4 = (h3VarO0 == null || (view3 = h3VarO0.itemView) == null) ? null : view3.findViewById(R.id.dq6);
        ImageView imageView = (h3VarO0 == null || (view2 = h3VarO0.itemView) == null) ? null : (ImageView) view2.findViewById(R.id.r2o);
        if (h3VarO0 != null && (view = h3VarO0.itemView) != null && (viewFindViewById = view.findViewById(R.id.swl)) != null) {
            viewFindViewById.setTag(Boolean.TRUE);
            view6 = viewFindViewById;
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setTranslationY(viewFindViewById2.getTranslationY() + f16);
            ViewPropertyAnimator viewPropertyAnimatorAnimate5 = viewFindViewById2.animate();
            if (viewPropertyAnimatorAnimate5 != null && (viewPropertyAnimatorTranslationYBy5 = viewPropertyAnimatorAnimate5.translationYBy(-f16)) != null && (duration5 = viewPropertyAnimatorTranslationYBy5.setDuration(j16)) != null) {
                duration5.start();
            }
        }
        if (viewFindViewById3 != null && (viewPropertyAnimatorAnimate4 = viewFindViewById3.animate()) != null && (viewPropertyAnimatorTranslationYBy4 = viewPropertyAnimatorAnimate4.translationYBy(-f16)) != null && (duration4 = viewPropertyAnimatorTranslationYBy4.setDuration(j16)) != null) {
            duration4.start();
        }
        if (viewFindViewById4 != null && (viewPropertyAnimatorAnimate3 = viewFindViewById4.animate()) != null && (viewPropertyAnimatorTranslationYBy3 = viewPropertyAnimatorAnimate3.translationYBy(-f16)) != null && (duration3 = viewPropertyAnimatorTranslationYBy3.setDuration(j16)) != null) {
            duration3.start();
        }
        if (view6 != null && (viewPropertyAnimatorAnimate2 = view6.animate()) != null && (viewPropertyAnimatorTranslationYBy2 = viewPropertyAnimatorAnimate2.translationYBy(-f16)) != null && (duration2 = viewPropertyAnimatorTranslationYBy2.setDuration(j16)) != null) {
            duration2.start();
        }
        if (imageView != null && (viewPropertyAnimatorAnimate = imageView.animate()) != null && (viewPropertyAnimatorTranslationYBy = viewPropertyAnimatorAnimate.translationYBy(-f16)) != null && (duration = viewPropertyAnimatorTranslationYBy.setDuration(j16)) != null && (listener = duration.setListener(new i(this, h3VarO0))) != null) {
            listener.start();
        }
        this.f356988q = 1;
    }

    public abstract boolean M3();

    public void N3() {
    }

    public String getTag() {
        return this.f356978d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f356978d = "FinderShareGuideBaseUIC";
        this.f356985n = 1.0f;
        this.f356987p = -1;
        this.f356988q = -1;
    }
}
