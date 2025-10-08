package s72;

import android.content.Context;
import com.tencent.mm.autogen.events.LiveFeedRemoveEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dl.xi;

/* loaded from: classes2.dex */
public final class n7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f353174d;

    /* renamed from: e */
    public final /* synthetic */ Context f353175e;

    /* renamed from: f */
    public final /* synthetic */ z7 f353176f;

    /* renamed from: g */
    public final /* synthetic */ boolean f353177g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(String str, Context context, z7 z7Var, boolean z16) {
        super(0);
        this.f353174d = str;
        this.f353175e = context;
        this.f353176f = z7Var;
        this.f353177g = z16;
    }

    @Override // di5.a
    public Object invoke() {
        LiveFeedRemoveEvent liveFeedRemoveEvent = new LiveFeedRemoveEvent(new m7(this.f353174d, this.f353175e));
        BaseFinderFeed baseFinderFeed = this.f353176f.f369882d.f369889h;
        long itemId = baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L;
        xi xiVar = liveFeedRemoveEvent.f51820g;
        xiVar.f214579a = itemId;
        xiVar.f214580b = this.f353177g;
        liveFeedRemoveEvent.e();
        return oh5.f0.f319900a;
    }
}
