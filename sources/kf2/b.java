package kf2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.um0;

/* loaded from: classes2.dex */
public final class b implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final um0 f289102d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f289103e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f289104f;

    /* renamed from: g, reason: collision with root package name */
    public final String f289105g;

    public b(um0 feed, boolean z16, boolean z17, String username) {
        o.g(feed, "feed");
        o.g(username, "username");
        this.f289102d = feed;
        this.f289103e = z16;
        this.f289104f = z17;
        this.f289105g = username;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return -15;
    }
}
