package com.tencent.mm.plugin.remittance.ui;

import java.util.Iterator;
import wq4.an;
import wq4.mm0;

/* loaded from: classes10.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public mm0 f148438a = null;

    /* renamed from: b, reason: collision with root package name */
    public an f148439b;

    public void a(String str) {
        this.f148438a = null;
        if (str == null) {
            this.f148438a = null;
            return;
        }
        an anVar = this.f148439b;
        if (anVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavorInfoPicked", "error setSelectFavorComposeId currentFavorResp is null", null);
            this.f148438a = null;
            return;
        }
        Iterator it = anVar.f394908e.iterator();
        while (it.hasNext()) {
            mm0 mm0Var = (mm0) it.next();
            if (str.equals(mm0Var.f405019d)) {
                this.f148438a = mm0Var;
                return;
            }
        }
    }
}
