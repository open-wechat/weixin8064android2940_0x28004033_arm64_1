package u83;

import android.animation.Animator;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f371493d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f371494e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f371495f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f371496g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(View view, Activity activity, ImageView imageView, View view2) {
        super(1);
        this.f371493d = view;
        this.f371494e = activity;
        this.f371495f = imageView;
        this.f371496g = view2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Animator it = (Animator) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.MultiTaskAnimHelper", "onAnimationEnd", null);
        View view = this.f371493d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper$createFadeOutListener$3", "invoke", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper$createFadeOutListener$3", "invoke", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f371493d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper$createFadeOutListener$3", "invoke", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskAnimHelper$createFadeOutListener$3", "invoke", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        j.f371508b = false;
        j.f371507a.b(this.f371494e, this.f371495f, this.f371496g);
        it.removeAllListeners();
        return f0.f319900a;
    }
}
