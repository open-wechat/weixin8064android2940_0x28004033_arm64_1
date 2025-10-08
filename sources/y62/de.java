package y62;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.live.widget.j30;
import com.tencent.mm.plugin.finder.live.widget.k30;
import com.tencent.mm.plugin.finder.live.widget.r30;
import com.tencent.mm.plugin.finder.live.widget.v30;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class de extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430455d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ge f430456e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ oh5.l f430457f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(ge geVar, oh5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f430456e = geVar;
        this.f430457f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new de(this.f430456e, this.f430457f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((de) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ge geVar;
        oh5.f0 f0Var;
        kotlinx.coroutines.z0 z0Var;
        boolean z16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430455d;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        kotlinx.coroutines.z0 z0Var2 = kotlinx.coroutines.z0.UNDISPATCHED;
        ge geVar2 = this.f430456e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d72.c0 c0Var = geVar2.f430733t;
            if (c0Var != null) {
                c0Var.c(0);
            }
            v30 v30Var = (v30) geVar2.E3(v30.class);
            if (v30Var != null) {
                com.tencent.mm.sdk.platformtools.x3.l(v30Var.f113373J);
                ((zd2.v0) v30Var.P0(zd2.v0.class)).f444259z1++;
                v30Var.f3734d.post(new k30(v30Var, ((zd2.v0) v30Var.f113375q.P0(zd2.v0.class)).f444259z1));
                v30Var.u1(false);
                com.tencent.mm.sdk.platformtools.m2.j(v30Var.f113376r, "[ken_stopPostLike]", null);
                geVar = geVar2;
                ld2.u.n(v30Var, null, z0Var2, new r30(v30Var, null), 1, null);
                v30Var.t1(true);
                ah0.v.T(v30Var.I - 10, new j30(v30Var));
            } else {
                geVar = geVar2;
            }
            oh5.l lVar = this.f430457f;
            int iIntValue = ((Number) lVar.f319907d).intValue();
            int iIntValue2 = ((Number) lVar.f319908e).intValue();
            this.f430455d = 1;
            String str = geVar.f430726m;
            com.tencent.mm.sdk.platformtools.m2.j(str, "launchAnim, x = " + iIntValue + ", y = " + iIntValue2, null);
            th5.n nVar = new th5.n(uh5.f.b(this));
            com.tencent.mm.plugin.finder.live.plugin.av avVar = (com.tencent.mm.plugin.finder.live.plugin.av) geVar.E3(com.tencent.mm.plugin.finder.live.plugin.av.class);
            Bitmap bitmapA1 = avVar != null ? avVar.A1() : null;
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            Object objPoll = geVar.f430731r.poll();
            h0Var.f292782d = objPoll;
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            c0Var2.f292771d = objPoll == null;
            if (objPoll == null) {
                ImageView imageView = new ImageView(geVar.B3());
                oh5.g gVar = geVar.f430734u;
                f0Var = f0Var2;
                imageView.setLayoutParams(new FrameLayout.LayoutParams(((Number) ((oh5.n) gVar).getValue()).intValue(), ((Number) ((oh5.n) gVar).getValue()).intValue()));
                h0Var.f292782d = imageView;
                c0Var2.f292771d = true;
            } else {
                f0Var = f0Var2;
            }
            ((ImageView) h0Var.f292782d).setImageBitmap(bitmapA1);
            com.tencent.mm.sdk.platformtools.m2.j(str, "isNewImageView = " + c0Var2.f292771d, null);
            Object element = h0Var.f292782d;
            kotlin.jvm.internal.o.f(element, "element");
            ah0.v.A((View) element);
            FrameLayout frameLayout = geVar.f430727n;
            if (frameLayout != null) {
                frameLayout.addView((View) h0Var.f292782d);
            }
            ((ImageView) h0Var.f292782d).setX(iIntValue);
            ((ImageView) h0Var.f292782d).setY(iIntValue2);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(h0Var.f292782d, "scaleX", 0.0f, 1.5f, 1.3f);
            objectAnimatorOfFloat.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(h0Var.f292782d, "scaleY", 0.0f, 1.5f, 1.3f);
            objectAnimatorOfFloat2.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(h0Var.f292782d, "rotation", -30.0f, 0.0f);
            objectAnimatorOfFloat3.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(h0Var.f292782d, "alpha", 0.0f, 1.0f);
            z0Var = z0Var2;
            objectAnimatorOfFloat4.setDuration(250L);
            AnimatorSet animatorSet = new AnimatorSet();
            z16 = true;
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            animatorSet.addListener(new ae(h0Var, geVar, c0Var2, nVar));
            animatorSet.start();
            Object objA = nVar.a();
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            f0Var = f0Var2;
            geVar = geVar2;
            z0Var = z0Var2;
            z16 = true;
        }
        String str2 = geVar.f430726m;
        StringBuilder sb6 = new StringBuilder("anim end, channel.isEmpty = ");
        zk5.w wVar = geVar.f430728o;
        sb6.append(wVar.isEmpty());
        sb6.append(",animRoot.childCount = ");
        FrameLayout frameLayout2 = geVar.f430727n;
        sb6.append(frameLayout2 != null ? new Integer(frameLayout2.getChildCount()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        if (wVar.isEmpty()) {
            FrameLayout frameLayout3 = geVar.f430727n;
            if ((frameLayout3 == null || frameLayout3.getChildCount() != 0) ? false : z16) {
                com.tencent.mm.sdk.platformtools.m2.j(geVar.f430726m, "root gone", null);
                d72.c0 c0Var3 = geVar.f430733t;
                if (c0Var3 != null) {
                    c0Var3.c(8);
                }
                v30 v30Var2 = (v30) geVar.E3(v30.class);
                if (v30Var2 != null) {
                    v30Var2.u1(false);
                    com.tencent.mm.sdk.platformtools.m2.j(v30Var2.f113376r, "[ken_stopPostLike]", null);
                    ld2.u.n(v30Var2, null, z0Var, new r30(v30Var2, null), 1, null);
                }
            }
        }
        return f0Var;
    }
}
