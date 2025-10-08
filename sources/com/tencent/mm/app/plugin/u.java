package com.tencent.mm.app.plugin;

import android.content.DialogInterface;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.autogen.events.CloseAAUrgeNotifyEvent;
import dl.e3;

/* loaded from: classes10.dex */
public class u implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f51095d;

    /* renamed from: e */
    public final /* synthetic */ String f51096e;

    /* renamed from: f */
    public final /* synthetic */ long f51097f;

    public u(URISpanHandlerSet.AAUriSpanHandler aAUriSpanHandler, String str, String str2, long j16) {
        this.f51095d = str;
        this.f51096e = str2;
        this.f51097f = j16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        CloseAAUrgeNotifyEvent closeAAUrgeNotifyEvent = new CloseAAUrgeNotifyEvent();
        String str = this.f51095d;
        e3 e3Var = closeAAUrgeNotifyEvent.f51412g;
        e3Var.f212680a = str;
        e3Var.f212681b = this.f51096e;
        e3Var.f212682c = this.f51097f;
        closeAAUrgeNotifyEvent.e();
    }
}
