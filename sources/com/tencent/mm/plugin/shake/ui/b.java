package com.tencent.mm.plugin.shake.ui;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.n9;
import com.tencent.mm.ui.r9;
import nt0.n8;
import nt0.w1;

/* loaded from: classes7.dex */
public class b extends q3 {

    /* renamed from: a */
    public final /* synthetic */ boolean f152487a;

    /* renamed from: b */
    public final /* synthetic */ r9 f152488b;

    public b(boolean z16, r9 r9Var) {
        this.f152487a = z16;
        this.f152488b = r9Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int iO = w1.o();
        boolean z16 = this.f152487a;
        int i16 = z16 ? iO & (-257) : iO | 256;
        m2.j("MicroMsg.ContactWidgetShake", "setInstall pluginFlag install:%b  pluginFlag : %d -> %d", Boolean.valueOf(z16), Integer.valueOf(iO), Integer.valueOf(i16));
        n8.b().q().w(34, Integer.valueOf(i16));
        ((lv0.b0) n8.b().x()).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", i16, "", 0, "", 0));
        if (!z16) {
            eq3.s sVarMa = eq3.h0.ma();
            sVarMa.f223178d.i("shakeitem1", "delete from shakeitem1");
            sVarMa.doNotify();
            n9 n9VarGa = yv0.w.ga();
            n9VarGa.f183653d.delete(n9VarGa.getTableName(), null, null);
        }
        r9 r9Var = this.f152488b;
        if (r9Var != null) {
            r9Var.onNotifyChange(null, null);
        }
    }
}
