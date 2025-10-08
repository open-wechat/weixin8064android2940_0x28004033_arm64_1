package com.tencent.mm.plugin.finder.live.view;

import com.tencent.mm.R;
import org.json.JSONException;
import wq4.j15;

/* loaded from: classes3.dex */
public final class x9 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ zd2.y6 f110390a;

    /* renamed from: b */
    public final /* synthetic */ FinderLiveProductRecordView f110391b;

    public x9(zd2.y6 y6Var, FinderLiveProductRecordView finderLiveProductRecordView) {
        this.f110390a = y6Var;
        this.f110391b = finderLiveProductRecordView;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) throws JSONException {
        if (z16) {
            zd2.y6 y6Var = this.f110390a;
            j15 j15Var = y6Var.f444357e;
            int integer = j15Var != null ? j15Var.getInteger(2) : 0;
            FinderLiveProductRecordView finderLiveProductRecordView = this.f110391b;
            if (integer > 0) {
                long jE = nt0.kc.e() - integer;
                int i16 = FinderLiveProductRecordView.f109700s;
                if (jE < 5) {
                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.h0.dd((yc2.h0) mVarC, 7, 1, 0L, 0, 12, null);
                    FinderLiveProductRecordView.e(finderLiveProductRecordView, R.string.e6v);
                    return;
                }
            }
            FinderLiveProductRecordView.c(finderLiveProductRecordView, 106, y6Var, new w9(finderLiveProductRecordView, y6Var));
        }
    }
}
