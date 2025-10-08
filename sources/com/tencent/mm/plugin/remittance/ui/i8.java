package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;
import com.tencent.kinda.gen.ITransmitKvData;
import java.io.IOException;
import wq4.jh5;

/* loaded from: classes4.dex */
public class i8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jh5 f148449d;

    public i8(j8 j8Var, jh5 jh5Var) {
        this.f148449d = jh5Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceUI", "onMenuItemClick", null);
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        try {
            iTransmitKvDataCreate.putBinary("route_info", this.f148449d.toByteArray());
            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("commonRoute", iTransmitKvDataCreate, new h8(this));
            return true;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceUI", "exception: %s", e16);
            return true;
        }
    }
}
