package i22;

import android.view.View;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.gm6;
import wq4.wt2;

/* loaded from: classes2.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wt2 f266333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266334e;

    public p(wt2 wt2Var, FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC) {
        this.f266333d = wt2Var;
        this.f266334e = finderMusicTopicHeaderUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initEffectTemplate$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (((gm6) this.f266333d.getCustom(1)) != null) {
            FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266334e;
            finderMusicTopicHeaderUIC.R3("EffectTemplate", finderMusicTopicHeaderUIC.getActivity(), finderMusicTopicHeaderUIC.L3());
            FinderMusicTopicHeaderUIC.c4(finderMusicTopicHeaderUIC, 108, null, null, 0, 14, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initEffectTemplate$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
