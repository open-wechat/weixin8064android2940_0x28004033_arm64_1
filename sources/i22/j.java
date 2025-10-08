package i22;

import android.view.View;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266317d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f266318e;

    public j(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC, BaseFinderFeed baseFinderFeed) {
        this.f266317d = finderMusicTopicHeaderUIC;
        this.f266318e = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initArtist$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g.b(FinderMusicTopicHeaderUIC.f96050w, this.f266317d.getActivity(), this.f266318e.getFeedObject().getUserName(), null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initArtist$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
