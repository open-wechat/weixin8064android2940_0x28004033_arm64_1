package bb3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.h4;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class h0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerUI f14025d;

    public h0(MusicMvMakerUI musicMvMakerUI) {
        this.f14025d = musicMvMakerUI;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = MusicMvMakerUI.f142053v;
        MusicMvMakerUI activity = this.f14025d;
        activity.Q6().animate().setListener(null);
        kotlin.jvm.internal.o.g(activity, "activity");
        h4 h4Var = (h4) d05.z.f207384a.a(activity).a(h4.class);
        if (h4Var.f142354p + 1 < h4Var.E3().getItemCount()) {
            WxRecyclerView wxRecyclerViewF3 = h4Var.F3();
            int i17 = h4Var.f142354p + 1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerViewF3, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerFixEditUIC", "moveToNextItem", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            wxRecyclerViewF3.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerViewF3, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerFixEditUIC", "moveToNextItem", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }
}
