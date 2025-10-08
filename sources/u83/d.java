package u83;

import android.animation.Animator;
import android.app.Activity;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f371486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f371487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f371488f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f371489g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Activity activity, ImageView imageView, TextView textView, View view) {
        super(1);
        this.f371486d = activity;
        this.f371487e = imageView;
        this.f371488f = textView;
        this.f371489g = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Animator it = (Animator) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.MultiTaskAnimHelper", "onAnimationEnd", null);
        it.removeAllListeners();
        j jVar = j.f371507a;
        m2.j("MicroMsg.MultiTaskAnimHelper", "animEnd2", null);
        View view = this.f371489g;
        View viewFindViewById = view.findViewById(R.id.hbi);
        Activity activity = this.f371486d;
        ImageView imageView = this.f371487e;
        if (viewFindViewById == null) {
            m2.e("MicroMsg.MultiTaskAnimHelper", "text or backBtn is null", null);
            jVar.b(activity, imageView, view);
        } else {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper", "startTextFadeOutAnim", "(Landroid/view/View;Landroid/app/Activity;Landroid/widget/ImageView;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper", "startTextFadeOutAnim", "(Landroid/view/View;Landroid/app/Activity;Landroid/widget/ImageView;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewPropertyAnimator duration = viewFindViewById.animate().alpha(0.0f).setDuration(600L);
            lw4.h hVar = lw4.h.f301234a;
            ViewPropertyAnimator startDelay = duration.setInterpolator(hVar.b()).setStartDelay(3000L);
            f fVar = new f(viewFindViewById, activity, imageView, view);
            TextView textView = this.f371488f;
            startDelay.setListener(new a(fVar, new g(activity, view, textView))).start();
            textView.animate().alpha(1.0f).setInterpolator(hVar.c()).setDuration(600L).setStartDelay(3000L).setListener(new a(b.f371482d, new c(activity, view, textView))).start();
        }
        return f0.f319900a;
    }
}
