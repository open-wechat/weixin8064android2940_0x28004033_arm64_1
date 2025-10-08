package s72;

import android.content.Context;
import com.tencent.mm.autogen.events.LiveFeedRemoveEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dl.xi;

/* loaded from: classes2.dex */
public final class t5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f353343d;

    /* renamed from: e */
    public final /* synthetic */ Context f353344e;

    /* renamed from: f */
    public final /* synthetic */ e6 f353345f;

    /* renamed from: g */
    public final /* synthetic */ boolean f353346g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(String str, Context context, e6 e6Var, boolean z16) {
        super(0);
        this.f353343d = str;
        this.f353344e = context;
        this.f353345f = e6Var;
        this.f353346g = z16;
    }

    @Override // di5.a
    public Object invoke() {
        LiveFeedRemoveEvent liveFeedRemoveEvent = new LiveFeedRemoveEvent(new s5(this.f353343d, this.f353344e));
        BaseFinderFeed baseFinderFeed = this.f353345f.f369882d.f369889h;
        long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
        xi xiVar = liveFeedRemoveEvent.f51820g;
        xiVar.f214579a = itemId;
        xiVar.f214580b = this.f353346g;
        liveFeedRemoveEvent.e();
        return oh5.f0.f319900a;
    }
}
