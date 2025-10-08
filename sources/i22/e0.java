package i22;

import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;
import ph5.c1;

/* loaded from: classes2.dex */
public final class e0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266306a;

    public e0(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC) {
        this.f266306a = finderMusicTopicHeaderUIC;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[4];
        fz fzVar = jz.f126821y1;
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266306a;
        jz jzVarF = fzVar.f(finderMusicTopicHeaderUIC.getActivity());
        lVarArr[0] = new oh5.l("session_id", jzVarF != null ? jzVarF.f126833p : null);
        jz jzVarF2 = fzVar.f(finderMusicTopicHeaderUIC.getActivity());
        lVarArr[1] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        jz jzVarF3 = fzVar.f(finderMusicTopicHeaderUIC.getActivity());
        lVarArr[2] = new oh5.l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
        jz jzVarF4 = fzVar.f(finderMusicTopicHeaderUIC.getActivity());
        lVarArr[3] = new oh5.l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
        return c1.j(lVarArr);
    }
}
