package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.autogen.events.WebViewKeyActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.widget.MMWebView;
import dl.r20;
import wq4.ev3;

/* loaded from: classes6.dex */
public final class c4 {

    /* renamed from: g */
    public static final v3 f172774g = new v3(null);

    /* renamed from: h */
    public static Boolean f172775h;

    /* renamed from: a */
    public final z3 f172776a;

    /* renamed from: b */
    public final WebViewEventReporter$webViewActionEventListener$1 f172777b;

    /* renamed from: c */
    public MMWebView f172778c;

    /* renamed from: d */
    public r3 f172779d;

    /* renamed from: e */
    public long f172780e;

    /* renamed from: f */
    public boolean f172781f;

    /* JADX WARN: Type inference failed for: r2v0, types: [com.tencent.mm.plugin.webview.model.WebViewEventReporter$webViewActionEventListener$1, com.tencent.mm.sdk.event.IListener] */
    public c4() {
        z3 z3Var = new z3(this);
        this.f172776a = z3Var;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        ?? r26 = new IListener<WebViewKeyActionEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.model.WebViewEventReporter$webViewActionEventListener$1
            {
                this.__eventId = -2000303506;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WebViewKeyActionEvent event = (WebViewKeyActionEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                r20 r20Var = event.f52332g;
                int i16 = r20Var.f213976a;
                vk4.a0 a0Var = vk4.a0.f383974i;
                c4 c4Var = this.f172702d;
                if (i16 == 6) {
                    c4Var.c(a0Var);
                    return true;
                }
                vk4.a0 a0Var2 = vk4.a0.f383975m;
                if (i16 == 7) {
                    c4Var.c(a0Var2);
                    return true;
                }
                vk4.a0 a0Var3 = vk4.a0.f383973h;
                if (i16 == 4) {
                    ev3 ev3Var = new ev3();
                    ev3Var.f398529d = r20Var.f213977b;
                    c4Var.d(a0Var3, ev3Var);
                    return true;
                }
                vk4.a0 a0Var4 = vk4.a0.f383976n;
                if (i16 != 8) {
                    return true;
                }
                c4Var.c(a0Var4);
                return true;
            }
        };
        this.f172777b = r26;
        this.f172780e = -1L;
        r26.alive();
        z3Var.alive();
    }

    public static final void a(vk4.a0 a0Var) {
        f172774g.a(a0Var);
    }

    public static final void b(String str) {
        if (kotlin.jvm.internal.o.b(f172775h, Boolean.TRUE)) {
            WebViewKeyActionEvent webViewKeyActionEvent = new WebViewKeyActionEvent();
            vk4.a0 a0Var = vk4.a0.f383970e;
            r20 r20Var = webViewKeyActionEvent.f52332g;
            r20Var.f213976a = 4;
            if (str == null) {
                str = "";
            }
            r20Var.f213977b = str;
            webViewKeyActionEvent.e();
            return;
        }
        WebViewEventReporter$Companion$IPCWebViewEventData webViewEventReporter$Companion$IPCWebViewEventData = new WebViewEventReporter$Companion$IPCWebViewEventData();
        vk4.a0 a0Var2 = vk4.a0.f383970e;
        webViewEventReporter$Companion$IPCWebViewEventData.f172699d = 4;
        if (str == null) {
            str = "";
        }
        webViewEventReporter$Companion$IPCWebViewEventData.f172700e = str;
        String PROCESS_TOOLS = z9.f182651c;
        kotlin.jvm.internal.o.f(PROCESS_TOOLS, "PROCESS_TOOLS");
        com.tencent.mm.ipcinvoker.f.a(PROCESS_TOOLS, webViewEventReporter$Companion$IPCWebViewEventData, t3.f173054d, null);
    }

    public final void c(vk4.a0 eventType) {
        kotlin.jvm.internal.o.g(eventType, "eventType");
        d(eventType, null);
    }

    public final void d(vk4.a0 eventType, ev3 ev3Var) {
        kotlin.jvm.internal.o.g(eventType, "eventType");
        if (!oq4.l.f()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewEventReporter", "reportEvent has not login", null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).p(new b4(this, eventType, ev3Var));
    }
}
