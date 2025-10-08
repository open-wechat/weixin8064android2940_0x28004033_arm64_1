package we2;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.AbstractCollection;
import s65.q1;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.l f391274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f391275e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1 f391276f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f391277g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(oh5.l lVar, BaseFeedLoader baseFeedLoader, q1 q1Var, String str) {
        super(0);
        this.f391274d = lVar;
        this.f391275e = baseFeedLoader;
        this.f391276f = q1Var;
        this.f391277g = str;
    }

    @Override // di5.a
    public Object invoke() {
        to2.w0 w0Var = (to2.w0) d05.u.f207372a.e(w6.class).a(to2.w0.class);
        oh5.l lVar = this.f391274d;
        w0Var.B3(((BaseFinderFeed) lVar.f319908e).getItemId());
        AbstractCollection dataListJustForAdapter = this.f391275e.getDataListJustForAdapter();
        Object obj = lVar.f319908e;
        dataListJustForAdapter.remove(obj);
        Object obj2 = lVar.f319907d;
        q1 q1Var = this.f391276f;
        if (q1Var != null) {
            q1Var.onItemRangeRemoved(((Number) obj2).intValue(), 1);
        }
        m2.j(this.f391277g, "deleteSeeLater removeAt " + ((Number) obj2).intValue() + "  " + ((BaseFinderFeed) obj).getFeedObject(), null);
        return oh5.f0.f319900a;
    }
}
