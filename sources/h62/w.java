package h62;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import qb2.nc;

/* loaded from: classes3.dex */
public final class w extends zd2.e {

    /* renamed from: f */
    public final String f259315f;

    /* renamed from: g */
    public Long f259316g;

    /* renamed from: h */
    public final LiveMutableData f259317h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f259318i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f259315f = "LiveOneClickGiftSlice";
        this.f259317h = new LiveMutableData();
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        nc.f334695h.f(17);
        this.f259316g = null;
        this.f259318i = null;
    }
}
