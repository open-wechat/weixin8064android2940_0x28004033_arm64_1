package wj2;

import c75.c;
import kotlin.jvm.internal.o;
import wq4.yt5;

/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final yt5 f392504d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f392505e;

    public a(yt5 cover) {
        o.g(cover, "cover");
        this.f392504d = cover;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f392504d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
