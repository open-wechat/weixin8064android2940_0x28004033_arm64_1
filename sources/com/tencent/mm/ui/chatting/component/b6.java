package com.tencent.mm.ui.chatting.component;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes7.dex */
public class b6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f187035d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f187036e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f187037f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d6 f187038g;

    public b6(d6 d6Var, String str, String str2, com.tencent.mm.storage.d3 d3Var) {
        this.f187038g = d6Var;
        this.f187035d = str;
        this.f187036e = str2;
        this.f187037f = d3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f187035d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        int iD = nt0.e2.d(str, nt0.b2.f314098d);
        d6 d6Var = this.f187038g;
        d6Var.f187238t = iD;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingReportComponent", "dkchatmsg:name:%s unRead:%s entryTime:%s(%s)", str, Integer.valueOf(iD), new SimpleDateFormat("HH:mm:ss").format(new Date(d6Var.f187236r)), Long.valueOf(d6Var.f187236r));
        d6Var.f186947d.getClass();
        String str2 = this.f187036e;
        if (com.tencent.mm.storage.d3.E4(str2) || com.tencent.mm.storage.d3.h4(str2)) {
            int i16 = this.f187037f.T;
        }
    }
}
