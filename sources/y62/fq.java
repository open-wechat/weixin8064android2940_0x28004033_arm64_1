package y62;

import com.tencent.mm.plugin.finder.live.controller.LivePromoteBannerController$initView$5;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class fq extends WxRecyclerAdapter {
    public final /* synthetic */ er H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq(er erVar, LivePromoteBannerController$initView$5 livePromoteBannerController$initView$5, ArrayList arrayList) {
        super(livePromoteBannerController$initView$5, arrayList, false);
        this.H = erVar;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: l0 */
    public void C(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        er erVar = this.H;
        if (erVar.f430569y.size() > 0) {
            i16 %= erVar.f430569y.size();
        }
        super.C(holder, i16);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: m0 */
    public void F(c75.s0 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        er erVar = this.H;
        if (erVar.f430569y.size() > 0) {
            i16 %= erVar.f430569y.size();
        }
        super.F(holder, i16, payloads);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public int v() {
        if (this.H.f430569y.size() > 0) {
            return Integer.MAX_VALUE;
        }
        return super.v();
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public long w(int i16) {
        return 0L;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public int x(int i16) {
        return 1;
    }
}
