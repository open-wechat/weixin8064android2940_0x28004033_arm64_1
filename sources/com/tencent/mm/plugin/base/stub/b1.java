package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.k2;
import wq4.x70;

/* loaded from: classes8.dex */
public class b1 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f88303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WXEntryActivity f88304e;

    public b1(WXEntryActivity wXEntryActivity, n1 n1Var) {
        this.f88304e = wXEntryActivity;
        this.f88303d = n1Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) throws Throwable {
        WXEntryActivity wXEntryActivity = this.f88304e;
        if (wXEntryActivity.f88282w.get() != null && !((WXEntryActivity) wXEntryActivity.f88282w.get()).isFinishing()) {
            ((WXEntryActivity) wXEntryActivity.f88282w.get()).R6();
            if (i16 == 0 && i17 == 0) {
                WXEntryActivity wXEntryActivity2 = (WXEntryActivity) wXEntryActivity.f88282w.get();
                wXEntryActivity2.getClass();
                x70 x70Var = (x70) oVar.f66621b.f66604a;
                if (x70Var == null || x8.K0(x70Var.f414065d)) {
                    wXEntryActivity2.Z6("");
                } else {
                    k2.d().c("kWXEntryActivity_data_center_session_id", true).i("kWXEntryActivity_data_center_wework_msgcontent", x70Var.f414065d);
                    wXEntryActivity2.P6(this.f88303d, null);
                }
                return 0;
            }
            ((WXEntryActivity) wXEntryActivity.f88282w.get()).V6(i16, i17, str);
        }
        return 0;
    }
}
