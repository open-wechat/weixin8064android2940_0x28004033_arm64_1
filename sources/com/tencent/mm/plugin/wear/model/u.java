package com.tencent.mm.plugin.wear.model;

import android.app.KeyguardManager;
import android.os.Looper;
import android.os.PowerManager;
import com.tencent.mm.autogen.events.AppActiveEvent;
import com.tencent.mm.autogen.events.NewNotificationEvent;
import com.tencent.mm.autogen.events.NotifyNewFriendRequestEvent;
import com.tencent.mm.autogen.events.OpenChattingUIEvent;
import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.autogen.events.SendMsgFailEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.autogen.events.WearActionEvent;
import com.tencent.mm.autogen.events.WearVoipControllerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import dl.ds;
import dl.fl;
import dl.g20;
import dl.h20;
import dl.ul;
import dl.x00;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import nt0.n8;
import rg0.j1;
import wq4.op6;

/* loaded from: classes10.dex */
public class u {

    /* renamed from: a */
    public final PowerManager f171417a;

    /* renamed from: b */
    public final KeyguardManager f171418b;

    /* renamed from: c */
    public final IListener f171419c;

    /* renamed from: d */
    public final IListener f171420d;

    /* renamed from: e */
    public final IListener f171421e;

    /* renamed from: f */
    public final IListener f171422f;

    /* renamed from: g */
    public final e4 f171423g;

    /* renamed from: h */
    public final IListener f171424h;

    /* renamed from: i */
    public final IListener f171425i;

    /* renamed from: j */
    public final IListener f171426j;

    /* renamed from: k */
    public final IListener f171427k;

    /* renamed from: l */
    public final s53.z f171428l;

    /* renamed from: m */
    public final IListener f171429m;

    public u() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<NewNotificationEvent> iListener = new IListener<NewNotificationEvent>(b0Var) { // from class: com.tencent.mm.plugin.wear.model.WearLogic$1
            {
                this.__eventId = -1755589409;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NewNotificationEvent newNotificationEvent = (NewNotificationEvent) iEvent;
                if (u.a(this.f171367d) && !"gh_3dfda90e39d6".equals(newNotificationEvent.f51880g.f212814a)) {
                    s53.e0 e0VarV = n8.b().v();
                    fl flVar = newNotificationEvent.f51880g;
                    i8 i8VarB6 = ((k8) e0VarV).b6(flVar.f212814a);
                    if (i8VarB6 != null && ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("WearLuckyBlock", 0) == 0 && (i8VarB6.y2() || i8VarB6.z2())) {
                        g.ya().a(new gh4.g(i8VarB6));
                        int i16 = flVar.f212815b;
                        if (i16 > 1) {
                            g.ya().a(new gh4.j(flVar.f212814a, i16, false, false));
                        }
                    } else {
                        g.ya().a(new gh4.j(flVar.f212814a, flVar.f212815b, false, true));
                    }
                }
                return false;
            }
        };
        this.f171419c = iListener;
        IListener<AppActiveEvent> iListener2 = new IListener<AppActiveEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.wear.model.WearLogic$2
            {
                this.__eventId = 2123042947;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (!((AppActiveEvent) iEvent).f51323g.f213887a) {
                    return false;
                }
                g0 g0VarYa = g.ya();
                if (g0VarYa != null) {
                    g0VarYa.a(new gh4.i(true));
                    return false;
                }
                m2.s("MicroMsg.Wear.WearLogic", "[!] WearLogic:AppActiveEvent: WearWorker is null.", null);
                return false;
            }
        };
        this.f171420d = iListener2;
        WearLogic$3 wearLogic$3 = new IListener<OpenChattingUIEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.wear.model.WearLogic$3
            public WearLogic$3(final u this, final androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -129697914;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ol.j.f320412g.a(new s(this, (OpenChattingUIEvent) iEvent));
                return false;
            }
        };
        this.f171421e = wearLogic$3;
        IListener<VoipEvent> iListener3 = new IListener<VoipEvent>(this, b0Var2) { // from class: com.tencent.mm.plugin.wear.model.WearLogic$4
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                byte[] bArr;
                op6 op6Var;
                x00 x00Var = ((VoipEvent) iEvent).f52286g;
                if (x00Var.f214525b == 3 && (bArr = x00Var.f214526c) != null && bArr.length >= 10 && bArr[0] == 1) {
                    int length = bArr.length - 1;
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(bArr, 1, bArr2, 0, length);
                    try {
                        op6Var = (op6) new op6().parseFrom(bArr2);
                    } catch (IOException unused) {
                        op6Var = null;
                    }
                    if (op6Var != null) {
                        String str = op6Var.f406725i;
                        m2.j("MicroMsg.Wear.WearLogic", "voip invite talker=%s | type=%s", str, Integer.valueOf(op6Var.f406726m));
                        g.ya().a(new gh4.l(20010, str));
                    }
                }
                return false;
            }
        };
        this.f171422f = iListener3;
        e4 e4Var = new e4(Looper.getMainLooper(), (d4) new t(this), true);
        this.f171423g = e4Var;
        IListener<WearVoipControllerEvent> iListener4 = new IListener<WearVoipControllerEvent>(this, b0Var2) { // from class: com.tencent.mm.plugin.wear.model.WearLogic$6
            {
                this.__eventId = -1744162705;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((WearVoipControllerEvent) iEvent).f52325g.f213379a;
                if (i16 == 5) {
                    g.ya().a(new gh4.l(20011, ""));
                    return false;
                }
                if (i16 != 6 && i16 != 7) {
                    return false;
                }
                g.ya().a(new gh4.l(20012, ""));
                return false;
            }
        };
        this.f171424h = iListener4;
        IListener<NotifyNewFriendRequestEvent> iListener5 = new IListener<NotifyNewFriendRequestEvent>(b0Var2) { // from class: com.tencent.mm.plugin.wear.model.WearLogic$7
            {
                this.__eventId = -645958448;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NotifyNewFriendRequestEvent notifyNewFriendRequestEvent = (NotifyNewFriendRequestEvent) iEvent;
                if (!u.a(this.f171369d)) {
                    return false;
                }
                g0 g0VarYa = g.ya();
                ul ulVar = notifyNewFriendRequestEvent.f51895g;
                g0VarYa.a(new gh4.f(ulVar.f214259a, ulVar.f214260b, ulVar.f214261c));
                return false;
            }
        };
        this.f171425i = iListener5;
        IListener<SendMsgFailEvent> iListener6 = new IListener<SendMsgFailEvent>(b0Var2) { // from class: com.tencent.mm.plugin.wear.model.WearLogic$8
            {
                this.__eventId = -1434030733;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (!u.a(this.f171370d)) {
                    return false;
                }
                g.ya().a(new gh4.e());
                return false;
            }
        };
        this.f171426j = iListener6;
        IListener<RevokeMsgEvent> iListener7 = new IListener<RevokeMsgEvent>(b0Var2) { // from class: com.tencent.mm.plugin.wear.model.WearLogic$9
            {
                this.__eventId = 675629679;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RevokeMsgEvent revokeMsgEvent = (RevokeMsgEvent) iEvent;
                if (u.a(this.f171371d)) {
                    p3 p3VarP = ((q3) n8.b().s()).p(revokeMsgEvent.f52060g.f212651c.V0());
                    if (p3VarP != null) {
                        int iG1 = p3VarP.g1();
                        b0 b0VarMa = g.ma();
                        ds dsVar = revokeMsgEvent.f52060g;
                        a0 a0VarA = b0VarMa.a(dsVar.f212651c.V0());
                        if (iG1 - a0VarA.f171376d > 0) {
                            g.ya().a(new gh4.j(dsVar.f212651c.V0(), iG1, false, false));
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(Integer.valueOf(a0VarA.f171374b));
                            g.ya().a(new gh4.i(arrayList));
                        }
                    }
                }
                return false;
            }
        };
        this.f171427k = iListener7;
        r rVar = new r(this);
        this.f171428l = rVar;
        IListener<WearActionEvent> iListener8 = new IListener<WearActionEvent>(b0Var2) { // from class: com.tencent.mm.plugin.wear.model.WearLogic$11
            {
                this.__eventId = 1141445845;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WearActionEvent wearActionEvent = (WearActionEvent) iEvent;
                int i16 = wearActionEvent.f52321g.f212897a;
                if (i16 == 2) {
                    h20 h20Var = wearActionEvent.f52322h;
                    long j16 = h20Var.f212983b;
                    long j17 = h20Var.f212982a;
                    String str = h20Var.f212984c;
                    List list = h20Var.f212985d;
                    this.f171368d.getClass();
                    g.ya().a(new gh4.h(j16, j17, str, list));
                } else if (i16 == 4 && ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("WearPayBlock", 0) == 0) {
                    g0 g0VarYa = g.ya();
                    g20 g20Var = wearActionEvent.f52321g;
                    g0VarYa.a(new gh4.k(g20Var.f212899c, g20Var.f212900d));
                }
                return false;
            }
        };
        this.f171429m = iListener8;
        m2.j("MicroMsg.Wear.WearLogic", "Create!", null);
        iListener.alive();
        iListener2.alive();
        wearLogic$3.alive();
        iListener3.alive();
        iListener4.alive();
        iListener5.alive();
        iListener6.alive();
        iListener7.alive();
        iListener8.alive();
        e4Var.c(1800000L, 1800000L);
        this.f171417a = (PowerManager) a3.f181960a.getSystemService("power");
        this.f171418b = (KeyguardManager) a3.f181960a.getSystemService("keyguard");
        ((k8) n8.b().v()).s0(rVar, null);
    }

    public static boolean a(u uVar) {
        return uVar.f171418b.inKeyguardRestrictedInputMode() || !uVar.f171417a.isScreenOn();
    }
}
