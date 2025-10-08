package com.tencent.mm.plugin.finder.convert;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class f8 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f97754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97755e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97756f;

    public f8(View view, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f97754d = view;
        this.f97755e = s0Var;
        this.f97756f = baseFinderFeed;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) throws JSONException {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f97754d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$checkShowFollowLikeLayout$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$checkShowFollowLikeLayout$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        fk2.p5 p5Var = fk2.p5.f230556a;
        Context context = this.f97755e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        p5Var.c(jzVar != null ? jzVar.J3() : null, "follow_like", true, this.f97756f.getItemId(), (48 & 16) != 0 ? null : null, (48 & 32) != 0 ? "" : null);
    }
}
