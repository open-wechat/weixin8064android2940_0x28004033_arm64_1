package bb3;

import android.animation.Animator;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.c3;
import com.tencent.mm.plugin.mv.ui.uic.h4;
import com.tencent.mm.plugin.mv.ui.uic.w4;
import com.tencent.mm.plugin.mv.ui.uic.z5;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class j0 implements w4 {

    /* renamed from: a */
    public final /* synthetic */ MusicMvMakerUI f14032a;

    /* renamed from: b */
    public final /* synthetic */ c3 f14033b;

    public j0(MusicMvMakerUI musicMvMakerUI, c3 c3Var) {
        this.f14032a = musicMvMakerUI;
        this.f14033b = c3Var;
    }

    public void a(boolean z16) {
        int i16;
        int i17 = MusicMvMakerUI.f142053v;
        MusicMvMakerUI musicMvMakerUI = this.f14032a;
        View viewO6 = musicMvMakerUI.O6();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewO6, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$5", "onCancel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO6.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewO6, "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$5", "onCancel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        musicMvMakerUI.P6().setRadius(is4.a.b(musicMvMakerUI.getContext(), 12));
        d05.z zVar = d05.z.f207384a;
        androidx.lifecycle.c1 c1VarA = zVar.a(musicMvMakerUI).a(h4.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h4 h4Var = (h4) c1VarA;
        h4 h4Var2 = (h4) zVar.a(musicMvMakerUI).a(h4.class);
        View viewFindViewByPosition = ((LinearLayoutManager) ((oh5.n) h4Var2.f142349h).getValue()).findViewByPosition(h4Var2.f142352n.f143051m);
        ImageView imageView = (ImageView) ((oh5.n) musicMvMakerUI.f142062q).getValue();
        kotlin.jvm.internal.o.f(imageView, "access$getMvItemEditThumb(...)");
        kotlin.jvm.internal.o.d(viewFindViewByPosition);
        MMRoundCornerImageView mMRoundCornerImageViewP6 = musicMvMakerUI.P6();
        kotlin.jvm.internal.o.f(mMRoundCornerImageViewP6, "access$getAlbumFakeThumb(...)");
        Animator animatorB = xa3.x.a(imageView).b(xa3.x.a(viewFindViewByPosition), mMRoundCornerImageViewP6, h4Var.f142360v);
        animatorB.addListener(new e0(musicMvMakerUI));
        animatorB.setDuration(250L);
        animatorB.start();
        f0 f0Var = new f0(z16);
        int i18 = h4Var.f142352n.f143051m;
        ArrayList arrayList2 = h4Var.f142346e;
        xa3.q qVar = (xa3.q) ph5.n0.Y(arrayList2, i18);
        if (qVar != null) {
            f0Var.invoke(Integer.valueOf(i18), qVar);
        }
        ((z5) zVar.a(musicMvMakerUI).a(z5.class)).K3(false);
        if (h4Var.f142360v && (i16 = h4Var.f142354p) >= 0 && i16 < arrayList2.size()) {
            Object obj = arrayList2.get(h4Var.f142354p);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            xa3.q qVar2 = (xa3.q) obj;
            int i19 = h4Var.f142354p;
            xa3.q qVar3 = qVar2.f421957o;
            if (qVar3 != null) {
                qVar3.f421953h = qVar2.f421953h;
                arrayList2.set(i19, qVar3);
                h4Var.E3().notifyItemChanged(i19);
                h4Var.J3(i19);
            }
        }
        musicMvMakerUI.Q6().animate().translationY(0.0f).start();
        musicMvMakerUI.Q6().d();
        if (this.f14033b.C3()) {
            return;
        }
        MusicMvMakerUI.M6(musicMvMakerUI);
    }
}
