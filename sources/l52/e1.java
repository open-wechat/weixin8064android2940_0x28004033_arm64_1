package l52;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes13.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f295888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f295889e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FeedData f295890f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f295891g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f295892h;

    public e1(p1 p1Var, FinderItem finderItem, FeedData feedData, long j16, boolean z16) {
        this.f295888d = p1Var;
        this.f295889e = finderItem;
        this.f295890f = feedData;
        this.f295891g = j16;
        this.f295892h = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ah0.v.V(new d1(this.f295888d, this.f295889e, this.f295890f, this.f295891g, this.f295892h));
    }
}
