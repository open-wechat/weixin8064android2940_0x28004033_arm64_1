package xm2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import wq4.q04;

/* loaded from: classes13.dex */
public class ha {

    /* renamed from: a, reason: collision with root package name */
    public final String f424935a;

    /* renamed from: b, reason: collision with root package name */
    public final String f424936b;

    /* renamed from: c, reason: collision with root package name */
    public final String f424937c;

    /* renamed from: d, reason: collision with root package name */
    public final q04 f424938d;

    /* renamed from: e, reason: collision with root package name */
    public final oe2.s4 f424939e;

    /* renamed from: f, reason: collision with root package name */
    public final FeedData f424940f;

    public ha(String str, String path, String mediaId, q04 q04Var, oe2.s4 video, FeedData feedData) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(video, "video");
        kotlin.jvm.internal.o.g(feedData, "feedData");
        this.f424935a = str;
        this.f424936b = path;
        this.f424937c = mediaId;
        this.f424938d = q04Var;
        this.f424939e = video;
        this.f424940f = feedData;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(" downloadUrl='");
        sb6.append(this.f424935a);
        sb6.append("', path='");
        sb6.append(this.f424936b);
        sb6.append("', mediaId='");
        sb6.append(this.f424937c);
        sb6.append("' localFinderMedia is null? ");
        sb6.append(this.f424938d == null);
        sb6.append(' ');
        return sb6.toString();
    }
}
