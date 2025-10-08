package com.tencent.mm.plugin.nearby.ui;

import android.os.Message;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.x7;
import com.tencent.mm.ui.r9;
import nt0.w1;
import r53.i3;

/* loaded from: classes7.dex */
public class i extends q3 {

    /* renamed from: a */
    public final /* synthetic */ boolean f143317a;

    /* renamed from: b */
    public final /* synthetic */ r9 f143318b;

    public i(boolean z16, r9 r9Var) {
        this.f143317a = z16;
        this.f143318b = r9Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int iO = w1.o();
        boolean z16 = this.f143317a;
        int i16 = z16 ? iO & (-513) : iO | 512;
        rg0.j1.u().d().w(34, Integer.valueOf(i16));
        ((lv0.b0) ((u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", i16, "", 0, "", 0));
        if (!z16) {
            rg0.j1.b().c();
            x7 x7Var = (x7) ((u1) ((i3) rg0.j1.s(i3.class))).Ca();
            x7Var.f183896d.delete(x7Var.getTableName(), null, null);
            rg0.j1.d().g(new sb3.f(2, 0.0f, 0.0f, 0, 0, "", ""));
        }
        r9 r9Var = this.f143318b;
        if (r9Var != null) {
            r9Var.onNotifyChange(null, null);
        }
    }
}
