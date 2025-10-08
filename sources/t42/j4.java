package t42;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderFeedLiveNoticeView;
import dz0.qa;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f361016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f361017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderFeedLiveNoticeView f361018f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361019g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f361020h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f361021i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(y42.l0 l0Var, kotlin.jvm.internal.h0 h0Var, FinderFeedLiveNoticeView finderFeedLiveNoticeView, c75.s0 s0Var, String str, BaseFinderFeed baseFinderFeed) {
        super(0);
        this.f361016d = l0Var;
        this.f361017e = h0Var;
        this.f361018f = finderFeedLiveNoticeView;
        this.f361019g = s0Var;
        this.f361020h = str;
        this.f361021i = baseFinderFeed;
    }

    @Override // di5.a
    public Object invoke() {
        String userName;
        FinderItem feedObject;
        qa qaVar = (qa) bv4.n0.c(qa.class);
        BaseFinderFeed baseFinderFeed = this.f361016d.f429616f;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (userName = feedObject.getUserName()) == null) {
            userName = "";
        }
        String string = ((rv1) this.f361017e.f292782d).getString(4);
        rv1 rv1VarIa = ((f12.a1) qaVar).Ia(userName, string != null ? string : "");
        if (rv1VarIa != null) {
            FinderFeedLiveNoticeView finderFeedLiveNoticeView = this.f361018f;
            String str = this.f361020h;
            Context context = this.f361019g.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            BaseFinderFeed baseFinderFeed2 = this.f361021i;
            finderFeedLiveNoticeView.b(context, rv1VarIa, str, true, baseFinderFeed2 != null ? Long.valueOf(baseFinderFeed2.getItemId()) : null);
        }
        return oh5.f0.f319900a;
    }
}
