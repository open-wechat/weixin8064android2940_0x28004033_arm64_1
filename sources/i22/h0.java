package i22;

import android.app.Activity;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import gf5.jx;
import gf5.vc0;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f266314e;

    public h0(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC, boolean z16) {
        this.f266313d = finderMusicTopicHeaderUIC;
        this.f266314e = z16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$showLikeTips$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266313d;
        if (this.f266314e) {
            finderMusicTopicHeaderUIC.R3("BottomBar", finderMusicTopicHeaderUIC.getActivity(), finderMusicTopicHeaderUIC.L3());
        } else {
            finderMusicTopicHeaderUIC.getClass();
            bv4.m mVarC = n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Activity context = finderMusicTopicHeaderUIC.getContext();
            jx jxVar = new jx();
            jxVar.j("1010");
            com.tencent.mm.plugin.finder.assist.j0.eh((com.tencent.mm.plugin.finder.assist.j0) mVarC, context, jxVar, vc0.TingScene_FinderProfileMusicianList, false, false, 24, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$showLikeTips$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
