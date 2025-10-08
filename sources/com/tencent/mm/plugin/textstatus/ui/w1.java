package com.tencent.mm.plugin.textstatus.ui;

import java.util.Objects;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class w1 implements s44.m0 {

    /* renamed from: a */
    public final /* synthetic */ y1 f164411a;

    public w1(y1 y1Var) {
        this.f164411a = y1Var;
    }

    @Override // s44.m0
    public final void a(int i16, Object obj) throws JSONException {
        Objects.toString(obj);
        if (i16 != 1) {
            return;
        }
        y1 y1Var = this.f164411a;
        y1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.MultipleTextStatusCardDialog", "dismissByCloseBtn: ", null);
        y1Var.dismiss();
        s44.n0 n0VarB = y1Var.b();
        if (n0VarB != null) {
            ((e3) n0VarB).j3(102L);
        }
    }
}
