package com.tencent.mm.plugin.textstatus.ui;

import android.view.ViewGroup;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class a extends WxRecyclerAdapter {
    public final ArrayList H;
    public final int I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c75.s itemConvertFactory, ArrayList data) {
        super(itemConvertFactory, data, false);
        kotlin.jvm.internal.o.g(itemConvertFactory, "itemConvertFactory");
        kotlin.jvm.internal.o.g(data, "data");
        this.H = data;
        this.I = 1;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: l0 */
    public void C(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.H;
        if (arrayList.size() > this.I) {
            i16 %= arrayList.size();
        }
        super.C(holder, i16);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: m0 */
    public void F(c75.s0 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        ArrayList arrayList = this.H;
        super.F(holder, arrayList.size() > this.I ? i16 % arrayList.size() : i16, payloads);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbsMultipleStatusCardItemAdapter", "_onBindViewHolder pos:" + i16, null);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: n0 */
    public c75.s0 I(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        c75.s0 s0VarI = super.I(parent, i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbsMultipleStatusCardItemAdapter", "_onCreateViewHolder pos:" + s0VarI.getAdapterPosition(), null);
        return s0VarI;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public int v() {
        if (this.H.size() > this.I) {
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
        return 0;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, androidx.recyclerview.widget.c2
    /* renamed from: z0 */
    public void onViewRecycled(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewRecycled(holder);
        Object obj = holder.f20434h;
        if (obj instanceof e3) {
            ((e3) obj).d();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AbsMultipleStatusCardItemAdapter", "onViewRecycled pos:" + holder.getAdapterPosition(), null);
    }
}
