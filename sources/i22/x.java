package i22;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.activity.music.fragment.FinderMusicTopicFragment;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.plugin.finder.assist.a6;
import com.tencent.mm.plugin.finder.feed.c00;
import com.tencent.mm.plugin.finder.feed.i00;
import com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.n10;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import j42.o0;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.vb5;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f266345e;

    public x(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC, oh5.l lVar) {
        this.f266344d = finderMusicTopicHeaderUIC;
        this.f266345e = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        LinkedList list;
        vr2 vr2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initRingtone$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266344d;
        finderMusicTopicHeaderUIC.getClass();
        oh5.l lVar = this.f266345e;
        int iIntValue = ((Number) lVar.f319907d).intValue();
        if (iIntValue == 1) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) lVar.f319908e;
            if (baseFinderFeed != null) {
                a6.f96519a.d(finderMusicTopicHeaderUIC.getActivity(), baseFinderFeed, 6L, (24 & 8) != 0, (24 & 16) != 0 ? "" : null, (24 & 32) != 0 ? "" : null, (24 & 64) != 0 ? 0 : 0, (24 & 128) != 0 ? null : null, h.f266312d);
            }
        } else if (iIntValue == 2) {
            AppCompatActivity activity = finderMusicTopicHeaderUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            FinderMusicTopicFragment finderMusicTopicFragment = ((k0) zVar.a(activity).a(k0.class)).I;
            if (finderMusicTopicFragment != null) {
                i00 i00VarP3 = ((j0) zVar.b(finderMusicTopicFragment).a(j0.class)).P3();
                Intent intentT = i00VarP3.T(((BaseFinderFeed) i00VarP3.u().f103191e.getListOfType(BaseFinderFeed.class).get(0)).getFeedObject(), 0);
                vb5 vb5VarX = ((c00) i00VarP3.u()).x();
                BaseFeedLoader baseFeedLoader = i00VarP3.u().f103191e;
                kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderTopicFeedLoader");
                i00VarP3.u().f103191e.saveCache(intentT, 0, new n10(vb5VarX, ((FinderTopicFeedLoader) baseFeedLoader).c((vb5VarX == null || (list = vb5VarX.getList(0)) == null || (vr2Var = (vr2) list.get(0)) == null) ? null : vr2Var.getString(0))));
                intentT.putExtra("key_enable_ringtone_bubble", true);
                fz.e(jz.f126821y1, i00VarP3.f101159d, intentT, 0L, null, 0, 0, false, 0, 252, null);
                ((com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).kh(i00VarP3.f101159d, intentT);
            }
        }
        FinderMusicTopicHeaderUIC.c4(this.f266344d, 105, null, null, 0, 14, null);
        kotlin.jvm.internal.o.d(view);
        o0.d(view, "music_topic_page_set_ringtone", "view_clk", false, finderMusicTopicHeaderUIC.O3(), null, 20, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initRingtone$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
