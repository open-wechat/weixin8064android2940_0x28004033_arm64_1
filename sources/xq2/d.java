package xq2;

import b32.s1;
import com.tencent.mm.autogen.events.FeedContactChangeEvent;
import com.tencent.pigeon.mega_video.MegaVideoFinderCallback;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f426975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FeedContactChangeEvent f426976e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p pVar, FeedContactChangeEvent feedContactChangeEvent) {
        super(0);
        this.f426975d = pVar;
        this.f426976e = feedContactChangeEvent;
    }

    @Override // di5.a
    public Object invoke() {
        MegaVideoFinderCallback megaVideoFinderCallback = this.f426975d.f427037g;
        if (megaVideoFinderCallback != null) {
            FeedContactChangeEvent feedContactChangeEvent = this.f426976e;
            String username = feedContactChangeEvent.f51593g.f212585a;
            kotlin.jvm.internal.o.f(username, "username");
            megaVideoFinderCallback.onFollowStatusChanged(username, feedContactChangeEvent.f51593g.f212586b.field_follow_Flag == s1.G2, c.f426971d);
        }
        return oh5.f0.f319900a;
    }
}
