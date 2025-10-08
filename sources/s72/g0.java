package s72;

import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.an0;
import wq4.p36;

/* loaded from: classes2.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f352965d;

    /* renamed from: e */
    public final /* synthetic */ int f352966e;

    /* renamed from: f */
    public final /* synthetic */ j0 f352967f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(int i16, j0 j0Var, Continuation continuation) {
        super(2, continuation);
        this.f352966e = i16;
        this.f352967f = j0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f352966e, this.f352967f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FinderItem feedObject;
        an0 styleInfo;
        p36 p36Var;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f352965d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f352966e;
            this.f352965d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        j0 j0Var = this.f352967f;
        u uVar = (u) j0Var.A3(u.class);
        int integer = 0;
        if (uVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(uVar.f353351e, "setBarrier false", null);
            uVar.f353357n = false;
        }
        ViewGroup viewGroup = j0Var.f353022e;
        if (viewGroup != null && (viewPropertyAnimatorAnimate = viewGroup.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
            duration.start();
        }
        if (j0Var.f353028n) {
            j0Var.f353028n = false;
            w0 w0Var = (w0) j0Var.A3(w0.class);
            if (w0Var != null) {
                BaseFinderFeed baseFinderFeed = j0Var.f369882d.f369889h;
                if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (styleInfo = feedObject.getStyleInfo()) != null && (p36Var = (p36) styleInfo.getCustom(3)) != null) {
                    integer = p36Var.getInteger(2);
                }
                w0Var.M3(3L, 1000 * integer, "{comment_msg_cnt:" + j0Var.f353029o + '}');
            }
        }
        return oh5.f0.f319900a;
    }
}
