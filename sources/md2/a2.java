package md2;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f303937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f303938e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MenuItem f303939f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f303940g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f303941h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f303942i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(BaseFinderFeed baseFinderFeed, kotlin.jvm.internal.h0 h0Var, MenuItem menuItem, Context context, kotlin.jvm.internal.h0 h0Var2, String str) {
        super(1);
        this.f303937d = baseFinderFeed;
        this.f303938e = h0Var;
        this.f303939f = menuItem;
        this.f303940g = context;
        this.f303941h = h0Var2;
        this.f303942i = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String userName = (String) obj;
        kotlin.jvm.internal.o.g(userName, "userName");
        FinderObject feedObject = this.f303937d.getFeedObject().getFeedObject();
        if (feedObject != null) {
            Context context = this.f303940g;
            kotlin.jvm.internal.h0 h0Var = this.f303941h;
            BaseFinderFeed baseFinderFeed = this.f303937d;
            String str = this.f303942i;
            kotlin.jvm.internal.h0 h0Var2 = this.f303938e;
            qo4.w1 w1Var = (qo4.w1) h0Var2.f292782d;
            if (w1Var != null) {
                MenuItem menuItem = this.f303939f;
                kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
                ((com.tencent.mm.pluginsdk.forward.m) w1Var).Fa((tw4.h4) menuItem, new z1(context, h0Var, baseFinderFeed, h0Var2, feedObject, menuItem, str));
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, yc2.q1.f434304o, null, null, null, null, null, false, 126, null);
        }
        return oh5.f0.f319900a;
    }
}
