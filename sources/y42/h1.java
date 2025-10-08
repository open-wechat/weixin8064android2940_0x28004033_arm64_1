package y42;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f429550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f429551e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(Context context, BaseFinderFeed baseFinderFeed) {
        super(0);
        this.f429550d = context;
        this.f429551e = baseFinderFeed;
    }

    @Override // di5.a
    public Object invoke() {
        t2.f429717a.q0(this.f429550d, this.f429551e.getFeedObject());
        return oh5.f0.f319900a;
    }
}
