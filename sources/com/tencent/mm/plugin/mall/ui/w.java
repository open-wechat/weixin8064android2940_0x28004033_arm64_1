package com.tencent.mm.plugin.mall.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;

/* loaded from: classes10.dex */
public class w implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallFunction f139729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f139730e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f139731f;

    public w(y yVar, MallFunction mallFunction, int i16) {
        this.f139731f = yVar;
        this.f139729d = mallFunction;
        this.f139730e = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "onFunctionItemClick: onClick", null);
        MallFunction mallFunction = this.f139729d;
        sf4.c.b(mallFunction.f169789d);
        this.f139731f.f139738a.P6(mallFunction, this.f139730e);
    }
}
