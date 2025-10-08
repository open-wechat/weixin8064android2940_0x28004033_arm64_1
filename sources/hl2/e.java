package hl2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.od;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tavkit.component.TAVPlayer;
import j42.o0;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThanksButton f263162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f263163e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f263164f;

    public e(FinderThanksButton finderThanksButton, h0 h0Var, od odVar, BaseFinderFeed baseFinderFeed) {
        this.f263162d = finderThanksButton;
        this.f263163e = h0Var;
        this.f263164f = baseFinderFeed;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderThanksButton finderThanksButton = this.f263162d;
        if (finderThanksButton != null) {
            FinderCommentInfo finderCommentInfo = (FinderCommentInfo) this.f263163e.f292782d;
            f0 f0Var = null;
            if (finderCommentInfo != null) {
                String username = finderCommentInfo.getUsername();
                if (username == null) {
                    m2.e("Finder.FeedFullConvert", "commentInfoToThank.username is null", null);
                } else {
                    finderThanksButton.setVisibility(0);
                    Context context = finderThanksButton.getContext();
                    Integer numValueOf = context != null ? Integer.valueOf(context.getColor(R.color.ajm)) : null;
                    Context context2 = finderThanksButton.getContext();
                    Integer numValueOf2 = context2 != null ? Integer.valueOf(context2.getColor(R.color.adh)) : null;
                    Context context3 = finderThanksButton.getContext();
                    Integer numValueOf3 = context3 != null ? Integer.valueOf(context3.getColor(R.color.abx)) : null;
                    Context context4 = finderThanksButton.getContext();
                    String string = context4 != null ? context4.getString(R.string.nov) : null;
                    Context context5 = finderThanksButton.getContext();
                    n nVar = new n(0, 0L, numValueOf, numValueOf2, numValueOf3, null, 500, string, context5 != null ? Integer.valueOf(context5.getColor(R.color.adh)) : null, Integer.valueOf(R.raw.thankful_flower_heavy), 35, null);
                    BaseFinderFeed baseFinderFeed = this.f263164f;
                    FinderThanksButton.F(finderThanksButton, baseFinderFeed.getItemId(), username, finderCommentInfo.getThank_flag() == 1, 6, nVar, finderCommentInfo, null, 0, null, null, TAVPlayer.VIDEO_PLAYER_HEIGHT, null);
                    o0.e(finderThanksButton, "thank_friend_recommend_feed_bubble", 0, 0, false, false, null, new d(baseFinderFeed), 62, null);
                }
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                finderThanksButton.setVisibility(8);
            }
        }
    }
}
