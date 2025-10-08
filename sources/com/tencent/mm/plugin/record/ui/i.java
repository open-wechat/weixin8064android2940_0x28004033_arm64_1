package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.g4;
import tw4.o4;

/* loaded from: classes7.dex */
public class i implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f146191d;

    public i(m mVar) {
        this.f146191d = mVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        m mVar = this.f146191d;
        m2.j("MicroMsg.FavRecordDetailUI", "favItemInfo: id %d, status %d", Integer.valueOf(mVar.f146226d.f146042y.field_id), Integer.valueOf(mVar.f146226d.f146042y.field_itemStatus));
        vz1.d2 d2Var = mVar.f146226d.f146042y;
        if (d2Var.field_id > 0 && !d2Var.V0() && !mVar.f146226d.f146042y.S0()) {
            FavRecordDetailUI favRecordDetailUI = mVar.f146226d;
            if (favRecordDetailUI.f146043z) {
                g4Var.f(0, favRecordDetailUI.getString(R.string.ccw));
            }
        }
        g4Var.f(5, mVar.f146226d.getString(R.string.ccl));
        g4Var.f(3, mVar.f146226d.getString(R.string.f47136ca4));
        g4Var.f(2, mVar.f146226d.getString(R.string.f46338t0));
    }
}
