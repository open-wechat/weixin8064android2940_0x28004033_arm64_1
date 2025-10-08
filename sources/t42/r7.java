package t42;

import com.tencent.mm.plugin.finder.feed.component.FinderJumperCarouselCardObserver$onBindView$1$2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class r7 extends WxRecyclerAdapter {
    public final /* synthetic */ ArrayList H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(ArrayList arrayList, FinderJumperCarouselCardObserver$onBindView$1$2 finderJumperCarouselCardObserver$onBindView$1$2) {
        super(finderJumperCarouselCardObserver$onBindView$1$2, arrayList, false);
        this.H = arrayList;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: l0 */
    public void C(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.C(holder, i16 % this.H.size());
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: m0 */
    public void F(c75.s0 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        super.F(holder, i16 % this.H.size(), payloads);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public int v() {
        return 214748;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public long w(int i16) {
        ArrayList arrayList = this.H;
        return ((e8) arrayList.get(i16 % arrayList.size())).hashCode();
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public int x(int i16) {
        ArrayList arrayList = this.H;
        return ((e8) arrayList.get(i16 % arrayList.size())).h();
    }
}
