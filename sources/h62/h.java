package h62;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class h extends zd2.e {

    /* renamed from: f */
    public final LiveMutableData f259271f;

    /* renamed from: g */
    public int f259272g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f259271f = new LiveMutableData();
    }

    public final void A3(boolean z16) {
        m2.j("LiveBubbleSlice", "update tagLiveBubbleShow: " + z16, null);
        this.f259271f.postValue(Boolean.valueOf(z16));
    }
}
