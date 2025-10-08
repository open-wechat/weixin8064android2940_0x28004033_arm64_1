package k92;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.live.loader.FinderLivePurchaseContentListLoader;
import oh5.f0;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePurchaseContentListLoader f287821d;

    /* renamed from: e */
    public final /* synthetic */ IResponse f287822e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(FinderLivePurchaseContentListLoader finderLivePurchaseContentListLoader, IResponse iResponse) {
        super(0);
        this.f287821d = finderLivePurchaseContentListLoader;
        this.f287822e = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f287821d.f105812e;
        if (lVar != null) {
            lVar.invoke(this.f287822e);
        }
        return f0.f319900a;
    }
}
