package i22;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.plugin.finder.storage.h70;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.vc0;
import j42.o0;
import java.util.ArrayList;
import wq4.bb2;
import wq4.jb2;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f266339e;

    public t(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC, ConstraintLayout constraintLayout) {
        this.f266338d = finderMusicTopicHeaderUIC;
        this.f266339e = constraintLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jb2 jb2Var;
        bb2 bb2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initMusic$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266338d;
        ConstraintLayout clListenCompleteSong = finderMusicTopicHeaderUIC.Q3().f429343c;
        kotlin.jvm.internal.o.f(clListenCompleteSong, "clListenCompleteSong");
        o0.d(clListenCompleteSong, "listen_whole_song", "view_clk", false, finderMusicTopicHeaderUIC.O3(), null, 20, null);
        vr2 vr2Var = (vr2) finderMusicTopicHeaderUIC.f11289d;
        if (vr2Var != null && (jb2Var = (jb2) vr2Var.getCustom(19)) != null && (bb2Var = (bb2) jb2Var.getCustom(3)) != null) {
            m2.j("FinderMusicTopicHeaderUIC", "click listen complete song, switch on, goToTingPage", null);
            if (finderMusicTopicHeaderUIC.W3()) {
                finderMusicTopicHeaderUIC.Y3();
            }
            finderMusicTopicHeaderUIC.e4(bb2Var);
            h70 h70Var = h70.f119756a;
            Context context = this.f266339e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string = bb2Var.getString(0);
            if (string == null) {
                string = "";
            }
            h70Var.g(context, bb2Var, string, false, vc0.TingScene_FinderMusicEvent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initMusic$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
