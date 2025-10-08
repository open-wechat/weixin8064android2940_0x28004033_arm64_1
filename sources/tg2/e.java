package tg2;

import c75.s;
import c75.s0;
import c75.w;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class e extends WxRecyclerAdapter {
    public final ArrayList H;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(s itemConvertFactory, ArrayList dataList, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 4) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(itemConvertFactory, "itemConvertFactory");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        super(itemConvertFactory, dataList, z16);
        this.H = dataList;
    }

    public final int B0(int i16) {
        int size = this.H.size();
        if (size == 0) {
            return i16;
        }
        int i17 = i16 % size;
        return i17 >= size ? size - 1 : i17;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: j0 */
    public void y(s0 holder, int i16, w info) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(info, "info");
        super.y(holder, B0(i16), info);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: k0 */
    public void A(s0 holder, int i16, w info) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(info, "info");
        super.A(holder, B0(i16), info);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: l0 */
    public void C(s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.C(holder, B0(i16));
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: m0 */
    public void F(s0 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        super.F(holder, B0(i16), payloads);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public int v() {
        return this.H.size() > 0 ? Integer.MAX_VALUE : 0;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public long w(int i16) {
        return super.w(B0(i16));
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public int x(int i16) {
        return super.x(B0(i16));
    }
}
