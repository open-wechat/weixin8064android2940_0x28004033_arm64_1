package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import android.text.TextUtils;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class p extends g0 implements mh3.t {

    /* renamed from: x, reason: collision with root package name */
    public final int f146239x;

    public p(Context context, e0 e0Var) {
        super(context, e0Var);
        this.f146239x = 3;
    }

    @Override // mh3.t
    public void b1(int i16, mh3.y yVar) {
        this.f146172g.post(this.f146185w);
    }

    @Override // com.tencent.mm.plugin.record.ui.g0
    public int c() {
        return this.f146239x;
    }

    @Override // com.tencent.mm.plugin.record.ui.g0
    public void g(rh3.b bVar) {
        bVar.f345984e = 3;
        bVar.f345985f = this.f146239x;
        bVar.f345986g = this.f146182t;
        a aVar = this.f146179q;
        bVar.f345982c = ((x) aVar).f146385c;
        bVar.f345989j = ((x) aVar).f146386d;
        bVar.f345983d = ((x) aVar).f146387e;
        if (((x) aVar).f146386d != null) {
            bVar.f345990k = ((x) aVar).f146386d.V0();
        }
        if (TextUtils.isEmpty(bVar.f345990k)) {
            return;
        }
        bVar.f345990k = ((x) this.f146179q).f146388f;
    }

    @Override // com.tencent.mm.plugin.record.ui.g0
    public void h(a aVar) {
        if (aVar != null) {
            this.f146179q = aVar;
            List list = this.f146178p;
            ((LinkedList) list).clear();
            List list2 = aVar.f146120a;
            if (list2 != null) {
                ((LinkedList) list).addAll(list2);
            }
            notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.plugin.record.ui.g0
    public com.tencent.mm.plugin.record.ui.viewWrappers.m j(com.tencent.mm.plugin.record.ui.viewWrappers.m mVar) {
        mVar.f146325h = this.f146239x;
        return mVar;
    }
}
