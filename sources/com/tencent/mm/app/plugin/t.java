package com.tencent.mm.app.plugin;

import android.content.DialogInterface;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.autogen.events.CloseAAEvent;
import dl.d3;

/* loaded from: classes4.dex */
public class t implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f51092d;

    /* renamed from: e */
    public final /* synthetic */ String f51093e;

    /* renamed from: f */
    public final /* synthetic */ long f51094f;

    public t(URISpanHandlerSet.AAUriSpanHandler aAUriSpanHandler, String str, String str2, long j16) {
        this.f51092d = str;
        this.f51093e = str2;
        this.f51094f = j16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        CloseAAEvent closeAAEvent = new CloseAAEvent();
        String str = this.f51092d;
        d3 d3Var = closeAAEvent.f51411g;
        d3Var.f212550a = str;
        d3Var.f212551b = this.f51093e;
        d3Var.f212552c = this.f51094f;
        closeAAEvent.e();
    }
}
