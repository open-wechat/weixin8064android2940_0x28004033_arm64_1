package com.tencent.mm.app.plugin;

import android.content.DialogInterface;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class w implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vj.o f51101d;

    /* renamed from: e */
    public final /* synthetic */ String f51102e;

    /* renamed from: f */
    public final /* synthetic */ String f51103f;

    public w(URISpanHandlerSet.DeeplinkUriSpanHandler deeplinkUriSpanHandler, vj.o oVar, String str, String str2) {
        this.f51101d = oVar;
        this.f51102e = str;
        this.f51103f = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        vj.o oVar = this.f51101d;
        int i17 = oVar.field_brandFlag;
        oVar.field_brandFlag = i17 & (-2);
        m2.j("MicroMsg.URISpanHandlerSet", "receive biz msg %s, %s, old = %d, new = %d", this.f51102e, this.f51103f, Integer.valueOf(i17), Integer.valueOf(oVar.field_brandFlag));
        bu0.z.o(oVar);
    }
}
