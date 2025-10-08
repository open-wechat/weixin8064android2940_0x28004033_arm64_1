package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.autogen.events.ExDeviceGetTicketEvent;
import java.util.HashMap;

/* loaded from: classes.dex */
public class o5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExDeviceGetTicketEvent f175201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175202e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175203f;

    public o5(y0 y0Var, ExDeviceGetTicketEvent exDeviceGetTicketEvent, gj4.y2 y2Var) {
        this.f175203f = y0Var;
        this.f175201d = exDeviceGetTicketEvent;
        this.f175202e = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExDeviceGetTicketEvent exDeviceGetTicketEvent = this.f175201d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "ExDeviceGetTicketEvent isOk[%s], ticket[%s]", Boolean.valueOf(exDeviceGetTicketEvent.f51488h.f212466a), exDeviceGetTicketEvent.f51488h.f212467b);
        dl.c6 c6Var = exDeviceGetTicketEvent.f51488h;
        if (c6Var.f212466a) {
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(c6Var.f212467b);
            gj4.y2 y2Var = this.f175202e;
            y0 y0Var = this.f175203f;
            if (zK0) {
                y0Var.j5(y2Var, "getWXDeviceTicket:fail", null);
                return;
            }
            HashMap map = new HashMap();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "ticket %s", exDeviceGetTicketEvent.f51488h.f212467b);
            map.put("ticket", exDeviceGetTicketEvent.f51488h.f212467b);
            y0Var.j5(y2Var, "getWXDeviceTicket:ok", map);
        }
    }
}
