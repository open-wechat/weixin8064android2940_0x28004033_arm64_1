package com.tencent.mm.app.plugin;

import android.content.DialogInterface;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class v implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vj.o f51098d;

    /* renamed from: e */
    public final /* synthetic */ String f51099e;

    /* renamed from: f */
    public final /* synthetic */ String f51100f;

    public v(URISpanHandlerSet.DeeplinkUriSpanHandler deeplinkUriSpanHandler, vj.o oVar, String str, String str2) {
        this.f51098d = oVar;
        this.f51099e = str;
        this.f51100f = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vj.o oVar = this.f51098d;
        int i17 = oVar.field_brandFlag;
        oVar.field_brandFlag = i17 | 1;
        m2.j("MicroMsg.URISpanHandlerSet", "shield biz msg %s, %s, old = %d, new = %d", this.f51099e, this.f51100f, Integer.valueOf(i17), Integer.valueOf(oVar.field_brandFlag));
        bu0.z.o(oVar);
    }
}
