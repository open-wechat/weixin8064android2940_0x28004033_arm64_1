package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.sdk.platformtools.x3;
import wq4.tl0;

/* loaded from: classes7.dex */
public class h implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ FavRecordDetailUI f146188d;

    public h(FavRecordDetailUI favRecordDetailUI) {
        this.f146188d = favRecordDetailUI;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        Object obj;
        tl0 tl0Var;
        if (u0Var == null || (obj = u0Var.f264845d) == null) {
            return;
        }
        long jLongValue = ((Long) obj).longValue();
        if (jLongValue < 0) {
            return;
        }
        long j16 = this.f146188d.f146040w;
        if (j16 == jLongValue) {
            vz1.d2 d2VarA = oh3.z0.a(j16);
            b bVar = new b();
            bVar.f146127c = d2VarA;
            if (d2VarA == null || (tl0Var = d2VarA.field_favProto) == null) {
                return;
            }
            bVar.f146120a = tl0Var.f410838f;
            x3.h(new g(this, bVar));
        }
    }
}
