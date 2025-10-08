package rv2;

import android.view.View;
import com.tencent.mm.plugin.game.media.GameRecommendVideoFragment;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameRecommendVideoFragment f349831d;

    public h2(GameRecommendVideoFragment gameRecommendVideoFragment) {
        this.f349831d = gameRecommendVideoFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        yt2.s sVar;
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GameRecommendVideoFragment$onViewCreated$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameRecommendVideoFragment gameRecommendVideoFragment = this.f349831d;
        yt2.g0 g0Var = gameRecommendVideoFragment.f131633d.C;
        if (g0Var != null && (sVar = g0Var.f439416e) != null && (str = sVar.f439480d) != null) {
            com.tencent.mm.plugin.game.commlib.util.n.b(gameRecommendVideoFragment.requireContext(), str, -1, false, "");
        }
        gameRecommendVideoFragment.N(true, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameRecommendVideoFragment$onViewCreated$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
