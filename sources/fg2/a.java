package fg2;

import sf2.f1;

/* loaded from: classes3.dex */
public final class a extends b {

    /* renamed from: b, reason: collision with root package name */
    public final String f229042b;

    /* renamed from: c, reason: collision with root package name */
    public final f1 f229043c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f229044d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String liveUrl, f1 feed, boolean z16) {
        super(liveUrl);
        kotlin.jvm.internal.o.g(liveUrl, "liveUrl");
        kotlin.jvm.internal.o.g(feed, "feed");
        this.f229042b = liveUrl;
        this.f229043c = feed;
        this.f229044d = z16;
    }

    public String toString() {
        return "feed:" + this.f229043c + " liveUrl:" + this.f229042b + " isLeftPos:" + this.f229044d;
    }
}
