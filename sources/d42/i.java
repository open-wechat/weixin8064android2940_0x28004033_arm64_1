package d42;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class i extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f208093d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar) {
        super(1);
        this.f208093d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s9 cache;
        l lVar = this.f208093d;
        BaseFeedLoader baseFeedLoader = lVar.f208099r.f101244s;
        ArrayList arrayList = (baseFeedLoader == null || (cache = baseFeedLoader.getCache()) == null) ? null : cache.f102466a;
        if (arrayList == null || arrayList.isEmpty()) {
            RefreshLoadMoreLayout.T(lVar.l(), 0, false, null, 7, null);
        }
        return f0.f319900a;
    }
}
