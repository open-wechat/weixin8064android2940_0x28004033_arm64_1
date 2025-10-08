package bb3;

import android.animation.Animator;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.c3;
import com.tencent.mm.plugin.mv.ui.uic.g3;
import com.tencent.mm.plugin.mv.ui.uic.h4;
import com.tencent.mm.plugin.mv.ui.uic.s5;
import com.tencent.mm.plugin.mv.ui.uic.z5;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class c0 implements g3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerUI f14004a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c3 f14005b;

    public c0(MusicMvMakerUI musicMvMakerUI, c3 c3Var) {
        this.f14004a = musicMvMakerUI;
        this.f14005b = c3Var;
    }

    public void a(int i16, xa3.q item, boolean z16, xa3.w wVar) {
        kotlin.jvm.internal.o.g(item, "item");
        MusicMvMakerUI activity = this.f14004a;
        if (wVar == null) {
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            ((z5) zVar.a(activity).a(z5.class)).K3(true);
            z5 z5Var = (z5) zVar.a(activity).a(z5.class);
            z5Var.getClass();
            kotlinx.coroutines.l.d(z5Var.E, null, null, new s5(z5Var, item, null), 3, null);
            activity.Q6().animate().translationY(((View) ((oh5.n) activity.f142055g).getValue()).getY() - ((View) ((oh5.n) activity.f142054f).getValue()).getY()).start();
            ((h4) zVar.a(activity).a(h4.class)).f142360v = z16;
            activity.Q6().c();
            return;
        }
        int i17 = MusicMvMakerUI.f142053v;
        View viewO6 = activity.O6();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewO6, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$4$2", "onEditItem", "(ILcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;ZLcom/tencent/mm/plugin/mv/model/MusicMvAnimationInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO6.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewO6, "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$4$2", "onEditItem", "(ILcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;ZLcom/tencent/mm/plugin/mv/model/MusicMvAnimationInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        activity.P6().setRadius(is4.a.b(activity.getContext(), 12));
        ImageView imageView = (ImageView) ((oh5.n) activity.f142062q).getValue();
        kotlin.jvm.internal.o.f(imageView, "access$getMvItemEditThumb(...)");
        MMRoundCornerImageView mMRoundCornerImageViewP6 = activity.P6();
        kotlin.jvm.internal.o.f(mMRoundCornerImageViewP6, "access$getAlbumFakeThumb(...)");
        Animator animatorB = wVar.b(xa3.x.a(imageView), mMRoundCornerImageViewP6, false);
        animatorB.addListener(new b0(activity));
        animatorB.setDuration(250L);
        animatorB.start();
        d05.z zVar2 = d05.z.f207384a;
        ((z5) zVar2.a(activity).a(z5.class)).K3(true);
        z5 z5Var2 = (z5) zVar2.a(activity).a(z5.class);
        z5Var2.getClass();
        kotlinx.coroutines.l.d(z5Var2.E, null, null, new s5(z5Var2, item, null), 3, null);
        activity.Q6().animate().translationY(((View) ((oh5.n) activity.f142055g).getValue()).getY() - ((View) ((oh5.n) activity.f142054f).getValue()).getY()).start();
        ((h4) zVar2.a(activity).a(h4.class)).f142360v = z16;
        activity.Q6().c();
    }
}
