package com.tencent.mm.plugin.finder.service;

import android.content.Intent;
import android.os.Parcelable;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.ui.qc;
import wq4.a72;

/* loaded from: classes.dex */
public final class o3 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f118723d;

    public o3(di5.l lVar) {
        this.f118723d = lVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        oh5.f0 f0Var;
        di5.l lVar = this.f118723d;
        if (i16 != 1100 || i17 != -1) {
            lVar.invoke(null);
            return;
        }
        Parcelable parcelableExtra = intent != null ? intent.getParcelableExtra("key_pick_addr") : null;
        Addr addr = parcelableExtra instanceof Addr ? (Addr) parcelableExtra : null;
        if (addr != null) {
            a72 a72Var = new a72();
            String strC = addr.c();
            if (strC == null) {
                strC = "";
            }
            a72Var.set(3, strC);
            String str = addr.f66776g;
            if (str == null) {
                str = "";
            }
            a72Var.set(2, str);
            a72Var.set(1, Float.valueOf(addr.f66786t));
            a72Var.set(0, Float.valueOf(addr.f66787u));
            String str2 = addr.f66773d;
            a72Var.set(4, str2 != null ? str2 : "");
            lVar.invoke(a72Var);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            lVar.invoke(null);
        }
    }
}
