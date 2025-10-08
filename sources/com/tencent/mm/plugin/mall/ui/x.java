package com.tencent.mm.plugin.mall.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;

/* loaded from: classes10.dex */
public class x implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallFunction f139734d;

    public x(y yVar, MallFunction mallFunction) {
        this.f139734d = mallFunction;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "onFunctionItemClick: onCancel", null);
        sf4.c.b(this.f139734d.f169789d);
    }
}
