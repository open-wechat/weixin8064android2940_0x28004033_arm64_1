package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.TextView;

/* loaded from: classes3.dex */
public final class fk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f106649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f106650e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk(rk rkVar, long j16) {
        super(0);
        this.f106649d = rkVar;
        this.f106650e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        rk rkVar = this.f106649d;
        String str = rkVar.f108129r;
        StringBuilder sb6 = new StringBuilder("setBalance: balance:");
        long j16 = this.f106650e;
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        TextView textView = rkVar.B;
        if (j16 < 0) {
            String str2 = rkVar.f108129r;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "setBalance: invalid balance:" + j16, null);
            qb2.dd ddVarV0 = rkVar.V0();
            Long lValueOf = ddVarV0 != null ? Long.valueOf(((qb2.e4) ddVarV0).Q()) : null;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "getBalanceFromCache: balance:" + lValueOf, null);
            if (lValueOf != null) {
                lValueOf.longValue();
                if (lValueOf.longValue() >= 0) {
                    textView.setText(String.valueOf(lValueOf));
                    if (!rkVar.H) {
                        rkVar.H = true;
                        rkVar.F1();
                    }
                }
            }
        } else {
            textView.setText(String.valueOf(j16));
            if (!rkVar.H) {
                rkVar.H = true;
                rkVar.F1();
            }
        }
        return oh5.f0.f319900a;
    }
}
