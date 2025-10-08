package com.tencent.mm.plugin.fts.ui;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public final class c2 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ d2 f129722a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(d2 d2Var, Looper looper) {
        super(looper);
        this.f129722a = d2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (msg.what == 1) {
            d2 d2Var = this.f129722a;
            if (d2Var.f129736u || d2Var.f129714g <= 0) {
                return;
            }
            ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c = true;
            ((com.tencent.mm.plugin.sns.model.i1) cw3.q0.d()).o0();
            d2Var.notifyDataSetChanged();
        }
    }
}
