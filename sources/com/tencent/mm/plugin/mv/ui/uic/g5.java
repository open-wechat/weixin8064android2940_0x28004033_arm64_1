package com.tencent.mm.plugin.mv.ui.uic;

import android.animation.Animator;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class g5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z5 f142327d;

    public g5(z5 z5Var) {
        this.f142327d = z5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        xa3.q qVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z5 z5Var = this.f142327d;
        long j16 = z5Var.D;
        if (j16 >= 0 && z5Var.f142767u + j16 <= z5Var.f142766t) {
            xa3.q qVar2 = z5Var.f142769w;
            xa3.o oVar = qVar2 != null ? qVar2.f421956n : null;
            if (oVar != null) {
                oVar.a(j16);
            }
        }
        w4 w4Var = z5Var.H;
        if (w4Var != null) {
            boolean z16 = z5Var.B;
            bb3.j0 j0Var = (bb3.j0) w4Var;
            int i16 = MusicMvMakerUI.f142053v;
            MusicMvMakerUI musicMvMakerUI = j0Var.f14032a;
            View viewO6 = musicMvMakerUI.O6();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewO6, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$5", "onConfirm", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewO6.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewO6, "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$onCreate$5", "onConfirm", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            musicMvMakerUI.P6().setRadius(is4.a.b(musicMvMakerUI.getContext(), 12));
            d05.z zVar = d05.z.f207384a;
            androidx.lifecycle.c1 c1VarA = zVar.a(musicMvMakerUI).a(h4.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            h4 h4Var = (h4) c1VarA;
            if (z16) {
                h4Var.f142359u = true;
            }
            View viewFindViewByPosition = ((LinearLayoutManager) ((oh5.n) h4Var.f142349h).getValue()).findViewByPosition(h4Var.f142352n.f143051m);
            ImageView imageView = (ImageView) ((oh5.n) musicMvMakerUI.f142062q).getValue();
            kotlin.jvm.internal.o.f(imageView, "access$getMvItemEditThumb(...)");
            kotlin.jvm.internal.o.d(viewFindViewByPosition);
            MMRoundCornerImageView mMRoundCornerImageViewP6 = musicMvMakerUI.P6();
            kotlin.jvm.internal.o.f(mMRoundCornerImageViewP6, "access$getAlbumFakeThumb(...)");
            Animator animatorB = xa3.x.a(imageView).b(xa3.x.a(viewFindViewByPosition), mMRoundCornerImageViewP6, false);
            animatorB.addListener(new bb3.g0(musicMvMakerUI));
            animatorB.setDuration(250L);
            animatorB.start();
            musicMvMakerUI.Q6().animate().translationY(0.0f).setListener(new bb3.h0(musicMvMakerUI)).start();
            bb3.i0 i0Var = new bb3.i0(z16);
            int i17 = h4Var.f142352n.f143051m;
            xa3.q qVar3 = (xa3.q) ph5.n0.Y(h4Var.f142346e, i17);
            if (qVar3 != null) {
                i0Var.invoke(Integer.valueOf(i17), qVar3);
            }
            h4 h4Var2 = (h4) zVar.a(musicMvMakerUI).a(h4.class);
            h4Var2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "disableCurrentSyncMusic", null);
            com.tencent.mm.plugin.mv.ui.view.i iVar = h4Var2.f142352n;
            if (iVar.f143051m + 1 < h4Var2.E3().getItemCount() && (qVar = (xa3.q) ph5.n0.Y(h4Var2.f142346e, iVar.f143051m)) != null) {
                qVar.f421954i = false;
            }
            ((z5) zVar.a(musicMvMakerUI).a(z5.class)).K3(false);
            musicMvMakerUI.Q6().d();
            if (!j0Var.f14033b.C3()) {
                MusicMvMakerUI.M6(musicMvMakerUI);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
