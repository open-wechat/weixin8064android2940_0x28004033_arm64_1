package ph2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;
import wq4.i52;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a */
    public final BaseFinderFeedLoader f327326a;

    /* renamed from: b */
    public final i52 f327327b;

    /* renamed from: c */
    public final int f327328c;

    /* renamed from: d */
    public final String f327329d;

    /* renamed from: e */
    public final boolean f327330e;

    /* renamed from: f */
    public final int f327331f;

    /* renamed from: g */
    public boolean f327332g;

    /* renamed from: h */
    public boolean f327333h;

    /* renamed from: i */
    public boolean f327334i;

    /* renamed from: j */
    public boolean f327335j;

    /* renamed from: k */
    public long f327336k;

    public b(RecyclerView recyclerView, BaseFinderFeedLoader feedLoader, i52 i52Var, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(feedLoader, "feedLoader");
        this.f327326a = feedLoader;
        this.f327327b = i52Var;
        this.f327328c = i16;
        this.f327329d = "FeedStreamPreload";
        a20 a20Var = a20.f118939a;
        this.f327330e = ((Number) ((g) ((n) a20.R3).getValue()).p()).intValue() == 1;
        this.f327331f = ((Number) a20Var.c0().p()).intValue();
        this.f327334i = true;
        recyclerView.f(new a(this));
    }

    public final void a(boolean z16) {
        m2.j(this.f327329d, "finishPreload hasMore:" + z16 + " preloadTime:" + (System.currentTimeMillis() - this.f327336k), null);
        this.f327333h = false;
        this.f327334i = z16;
    }
}
