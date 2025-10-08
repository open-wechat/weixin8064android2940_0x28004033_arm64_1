package dh3;

import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.radar.ui.RadarViewController;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class n0 {

    /* renamed from: a */
    public int f211546a;

    /* renamed from: b */
    public final boolean f211547b;

    /* renamed from: c */
    public final m0 f211548c;

    /* renamed from: d */
    public final /* synthetic */ RadarViewController f211549d;

    public n0(RadarViewController radarViewController) {
        this.f211549d = radarViewController;
        Context context = radarViewController.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f211547b = context.getResources().getDisplayMetrics().densityDpi <= 240;
        this.f211548c = new m0(this);
    }

    public final Animation a() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f211549d.getContext(), R.anim.do_res_0x7f0100c1);
        kotlin.jvm.internal.o.f(animationLoadAnimation, "loadAnimation(...)");
        return animationLoadAnimation;
    }

    public final void b(int i16, View view) {
        kotlin.jvm.internal.o.g(view, "view");
        m0 m0Var = this.f211548c;
        Message messageObtainMessage = m0Var.obtainMessage();
        Object tag = view.getTag(this.f211549d.f145833u);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        messageObtainMessage.what = num != null ? num.intValue() : -1;
        messageObtainMessage.obj = view;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/radar/ui/RadarViewController$AvatarAnimator", "show", "(ILandroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/radar/ui/RadarViewController$AvatarAnimator", "show", "(ILandroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m0Var.sendMessageDelayed(messageObtainMessage, (i16 + 1) * 500);
    }
}
