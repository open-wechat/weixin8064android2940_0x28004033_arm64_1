package dg2;

import android.content.Context;
import bh2.m;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class f extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ Context f211133d;

    /* renamed from: e */
    public final /* synthetic */ int f211134e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, int i16) {
        super(2);
        this.f211133d = context;
        this.f211134e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        BaseFinderFeed feed = (BaseFinderFeed) obj;
        String username = (String) obj2;
        o.g(feed, "feed");
        o.g(username, "username");
        m.f15936a.a(this.f211133d, feed.getFeedObject(), username, this.f211134e);
        return f0.f319900a;
    }
}
