package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import vz1.g3;

/* loaded from: classes7.dex */
public class f extends g0 {

    /* renamed from: y */
    public static final HashMap f146162y = new HashMap();

    /* renamed from: x */
    public final g3 f146163x;

    public f(Context context, e0 e0Var) {
        super(context, e0Var);
        this.f146163x = new e(this);
    }

    @Override // com.tencent.mm.plugin.record.ui.g0
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.record.ui.g0
    public void g(rh3.b bVar) {
        long j16 = ((b) this.f146179q).f146127c.field_localId;
        bVar.f345985f = 1;
        bVar.f345984e = 1;
        bVar.f345986g = 15;
        bVar.f345981b = ((b) this.f146179q).f146127c;
    }

    @Override // com.tencent.mm.plugin.record.ui.g0
    public void h(a aVar) {
        b bVar = (b) aVar;
        m2.j("MicroMsg.FavRecordAdapter", "updateData localId %s,status %s", Long.valueOf(bVar.f146127c.field_localId), Integer.valueOf(bVar.f146127c.field_itemStatus));
        this.f146179q = aVar;
        List list = this.f146178p;
        ((LinkedList) list).clear();
        ((LinkedList) list).addAll(aVar.f146120a);
        notifyDataSetChanged();
    }
}
