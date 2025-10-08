package com.tencent.mm.plugin.fts.ui;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public class g2 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f2 f129758a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(f2 f2Var, Looper looper) {
        super(looper);
        this.f129758a = f2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        f2 f2Var = this.f129758a;
        if (f2Var.B || f2Var.f129714g <= 0) {
            return;
        }
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c = true;
        ((com.tencent.mm.plugin.sns.model.i1) cw3.q0.d()).o0();
        f2Var.notifyDataSetChanged();
    }
}
