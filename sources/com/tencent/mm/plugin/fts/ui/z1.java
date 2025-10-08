package com.tencent.mm.plugin.fts.ui;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public class z1 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ a2 f130008a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(a2 a2Var, Looper looper) {
        super(looper);
        this.f130008a = a2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        a2 a2Var = this.f130008a;
        if (a2Var.f129700x || a2Var.f129714g <= 0) {
            return;
        }
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c = true;
        ((com.tencent.mm.plugin.sns.model.i1) cw3.q0.d()).o0();
        a2Var.notifyDataSetChanged();
    }
}
