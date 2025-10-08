package d32;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import sf2.j5;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f207746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(e0 e0Var) {
        super(1);
        this.f207746d = e0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        DataBuffer<T> dataListJustForAdapter;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0) {
            return null;
        }
        e0 e0Var = this.f207746d;
        BaseFeedLoader baseFeedLoader = e0Var.f101244s;
        if (iIntValue >= ((baseFeedLoader == null || (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) == 0) ? 0 : dataListJustForAdapter.size())) {
            return null;
        }
        BaseFeedLoader baseFeedLoader2 = e0Var.f101244s;
        j5 j5Var = baseFeedLoader2 != null ? (j5) baseFeedLoader2.get(iIntValue) : null;
        if (j5Var instanceof BaseFinderFeed) {
            return (BaseFinderFeed) j5Var;
        }
        return null;
    }
}
