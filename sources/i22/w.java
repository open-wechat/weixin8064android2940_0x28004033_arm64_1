package i22;

import android.view.View;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import j42.o0;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266343d;

    public w(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC) {
        this.f266343d = finderMusicTopicHeaderUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initPost$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266343d;
        finderMusicTopicHeaderUIC.R3("HeaderPost", finderMusicTopicHeaderUIC.getActivity(), finderMusicTopicHeaderUIC.L3());
        kotlin.jvm.internal.o.d(view);
        o0.d(view, "music_topic_page_post_button", "view_clk", false, finderMusicTopicHeaderUIC.O3(), null, 20, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initPost$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
