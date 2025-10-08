package y62;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveMarqueeTextView;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveInfiniteLoopView;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew;
import com.tencent.mm.plugin.finder.live.widget.qy;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pa1;
import wq4.w32;

/* loaded from: classes.dex */
public final class ra extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ta f431619d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w32 f431620e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(ta taVar, w32 w32Var, Continuation continuation) {
        super(2, continuation);
        this.f431619d = taVar;
        this.f431620e = w32Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ra(this.f431619d, this.f431620e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        ra raVar = (ra) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        raVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ta taVar = this.f431619d;
        FinderLiveInfiniteLoopView finderLiveInfiniteLoopView = (FinderLiveInfiniteLoopView) taVar.F3(R.id.teh);
        w32 w32Var = this.f431620e;
        if (!taVar.Q3((pa1) w32Var.getCustom(0))) {
            FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNewN3 = ta.N3(taVar);
            if (finderLiveTaskBannerViewNewN3 != null && finderLiveInfiniteLoopView != null) {
                finderLiveInfiniteLoopView.f(finderLiveTaskBannerViewNewN3);
            }
        } else if (finderLiveInfiniteLoopView != null) {
            FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNewN32 = ta.N3(taVar);
            if (finderLiveTaskBannerViewNewN32 != null) {
                boolean zContains = finderLiveInfiniteLoopView.f111148p.contains(finderLiveTaskBannerViewNewN32);
                String str = taVar.f431770m;
                if (!zContains) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "add banner item", null);
                    finderLiveInfiniteLoopView.c(finderLiveTaskBannerViewNewN32);
                    finderLiveTaskBannerViewNewN32.post(new pa(finderLiveTaskBannerViewNewN32, taVar, w32Var));
                    qy qyVar = taVar.f431771n;
                    if (qyVar != null) {
                        LinkedList linkedList = qyVar.S;
                        if (linkedList == null || linkedList.isEmpty()) {
                            qyVar.T(null);
                        }
                    }
                } else if (kotlin.jvm.internal.o.b(ta.O3(taVar, taVar.f431773p), ta.O3(taVar, (pa1) w32Var.getCustom(0)))) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "same one, do noting", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "update banner item", null);
                    FinderLiveMarqueeTextView finderLiveMarqueeTextView = finderLiveTaskBannerViewNewN32.f111178e;
                    if (finderLiveMarqueeTextView == null) {
                        kotlin.jvm.internal.o.o("txtView");
                        throw null;
                    }
                    finderLiveMarqueeTextView.f();
                    finderLiveTaskBannerViewNewN32.post(new qa(finderLiveTaskBannerViewNewN32, taVar, w32Var));
                }
            }
            finderLiveInfiniteLoopView.setSmoothScrollDuration(800);
        }
        boolean zIsShown = finderLiveInfiniteLoopView != null ? finderLiveInfiniteLoopView.isShown() : false;
        View viewF3 = taVar.F3(R.id.egj);
        if (viewF3 != null) {
            ViewGroup.LayoutParams layoutParams = viewF3.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = zIsShown ? taVar.B3().getResources().getDimensionPixelOffset(R.dimen.f36518cz) : -2;
            }
            viewF3.requestLayout();
        }
        View viewF32 = taVar.F3(R.id.fj9);
        if (viewF32 != null) {
            ViewGroup.LayoutParams layoutParams2 = viewF32.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = zIsShown ? taVar.B3().getResources().getDimensionPixelOffset(R.dimen.f36550dv) : 0;
            }
            viewF32.requestLayout();
        }
        taVar.f431773p = (pa1) w32Var.getCustom(0);
        return oh5.f0.f319900a;
    }
}
