package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class o implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f129380d;

    public o(v0 v0Var) {
        this.f129380d = v0Var;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit == null || strArrSplit.length == 0 || !strArrSplit[0].equals("update")) {
            return;
        }
        int i16 = 1;
        while (true) {
            int length = strArrSplit.length;
            v0 v0Var = this.f129380d;
            if (i16 >= length) {
                ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(65556, new t0(v0Var, null));
                return;
            } else {
                long jU = x8.U(strArrSplit[i16], 0L);
                ((com.tencent.mm.plugin.fts.t) v0Var.f129460e).b(65554, new u0(v0Var, jU));
                i16++;
            }
        }
    }
}
