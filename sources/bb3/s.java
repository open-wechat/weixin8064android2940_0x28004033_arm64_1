package bb3;

import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.h4;
import com.tencent.mm.plugin.mv.ui.uic.v4;
import com.tencent.mm.plugin.mv.ui.uic.x3;
import com.tencent.mm.plugin.mv.ui.view.MusicMVCardChooseView;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMachineFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyFavFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyLikeFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabMyPostFragment;
import com.tencent.mm.plugin.mv.ui.view.MusicMvTabSearchFragment;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes10.dex */
public final class s implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMakerUI f14054d;

    public s(MusicMvMakerUI musicMvMakerUI) {
        this.f14054d = musicMvMakerUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        MusicMvMakerUI activity = this.f14054d;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        androidx.lifecycle.c1 c1VarA = zVar.a(activity).a(v4.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        androidx.lifecycle.c1 c1VarA2 = zVar.a(activity).a(h4.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        h4 h4Var = (h4) c1VarA2;
        oh5.g gVar = ((v4) c1VarA).f142678m;
        if (num != null && num.intValue() == 1) {
            ((WxRecyclerView) ((oh5.n) gVar).getValue()).setVisibility(0);
            h4Var.F3().setVisibility(8);
            int i16 = MusicMvMakerUI.f142053v;
            MusicMVCardChooseView musicMVCardChooseViewQ6 = activity.Q6();
            if (musicMVCardChooseViewQ6 != null) {
                if (!musicMVCardChooseViewQ6.D) {
                    MusicMVCardChooseView.r(musicMVCardChooseViewQ6, musicMVCardChooseViewQ6.f142812l1, musicMVCardChooseViewQ6.f142820q1, false, null, null, 28, null);
                }
                musicMVCardChooseViewQ6.W = 3;
                musicMVCardChooseViewQ6.l();
                musicMVCardChooseViewQ6.p(true, 2000);
                MusicMvTabMachineFragment musicMvTabMachineFragment = musicMVCardChooseViewQ6.f142829w;
                if (musicMvTabMachineFragment != null) {
                    musicMvTabMachineFragment.getAdapter().notifyDataSetChanged();
                }
                MusicMvTabMyPostFragment musicMvTabMyPostFragment = musicMVCardChooseViewQ6.f142830x;
                if (musicMvTabMyPostFragment != null) {
                    musicMvTabMyPostFragment.getAdapter().notifyDataSetChanged();
                }
                MusicMvTabMyFavFragment musicMvTabMyFavFragment = musicMVCardChooseViewQ6.f142832y;
                if (musicMvTabMyFavFragment != null) {
                    musicMvTabMyFavFragment.getAdapter().notifyDataSetChanged();
                }
                MusicMvTabMyLikeFragment musicMvTabMyLikeFragment = musicMVCardChooseViewQ6.f142834z;
                if (musicMvTabMyLikeFragment != null) {
                    musicMvTabMyLikeFragment.getAdapter().notifyDataSetChanged();
                }
                MusicMvTabSearchFragment musicMvTabSearchFragment = musicMVCardChooseViewQ6.f142816p;
                if (musicMvTabSearchFragment != null) {
                    musicMvTabSearchFragment.getAdapter().notifyDataSetChanged();
                    return;
                }
                return;
            }
            return;
        }
        if (num != null && num.intValue() == 0) {
            ((WxRecyclerView) ((oh5.n) gVar).getValue()).setVisibility(8);
            h4Var.F3().setVisibility(0);
            if (h4Var.f142352n.f143051m == -1) {
                h4Var.F3().post(new x3(h4Var));
            }
            int i17 = MusicMvMakerUI.f142053v;
            MusicMVCardChooseView musicMVCardChooseViewQ62 = activity.Q6();
            if (musicMVCardChooseViewQ62 != null) {
                if (!musicMVCardChooseViewQ62.D) {
                    MusicMVCardChooseView.r(musicMVCardChooseViewQ62, musicMVCardChooseViewQ62.f142820q1, musicMVCardChooseViewQ62.f142812l1, false, null, null, 28, null);
                }
                musicMVCardChooseViewQ62.W = 2;
                musicMVCardChooseViewQ62.l();
                musicMVCardChooseViewQ62.p(false, MusicMVCardChooseView.f142803u1);
                MusicMvTabMachineFragment musicMvTabMachineFragment2 = musicMVCardChooseViewQ62.f142829w;
                if (musicMvTabMachineFragment2 != null) {
                    musicMvTabMachineFragment2.getAdapter().notifyDataSetChanged();
                }
                MusicMvTabMyPostFragment musicMvTabMyPostFragment2 = musicMVCardChooseViewQ62.f142830x;
                if (musicMvTabMyPostFragment2 != null) {
                    musicMvTabMyPostFragment2.getAdapter().notifyDataSetChanged();
                }
                MusicMvTabMyFavFragment musicMvTabMyFavFragment2 = musicMVCardChooseViewQ62.f142832y;
                if (musicMvTabMyFavFragment2 != null) {
                    musicMvTabMyFavFragment2.getAdapter().notifyDataSetChanged();
                }
                MusicMvTabMyLikeFragment musicMvTabMyLikeFragment2 = musicMVCardChooseViewQ62.f142834z;
                if (musicMvTabMyLikeFragment2 != null) {
                    musicMvTabMyLikeFragment2.getAdapter().notifyDataSetChanged();
                }
                MusicMvTabSearchFragment musicMvTabSearchFragment2 = musicMVCardChooseViewQ62.f142816p;
                if (musicMvTabSearchFragment2 != null) {
                    musicMvTabSearchFragment2.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }
}
