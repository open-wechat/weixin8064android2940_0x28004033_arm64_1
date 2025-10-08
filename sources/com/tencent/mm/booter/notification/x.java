package com.tencent.mm.booter.notification;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.format.Time;
import android.util.Pair;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.autogen.events.SendMsgFailNotificationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nt0.b2;
import nt0.f8;
import nt0.g9;
import nt0.n8;
import nt0.o9;
import nt0.w7;
import s3.l1;
import yy0.z0;

/* loaded from: classes9.dex */
public class x implements f8, w7 {

    /* renamed from: a */
    public String f60609a;

    /* renamed from: b */
    public String f60610b;

    /* renamed from: c */
    public String f60611c;

    /* renamed from: d */
    public i8 f60612d;

    /* renamed from: e */
    public String f60613e;

    /* renamed from: f */
    public boolean f60614f;

    /* renamed from: g */
    public boolean f60615g;

    /* renamed from: h */
    public long f60616h;

    /* renamed from: i */
    public final Context f60617i;

    /* renamed from: k */
    public final ql.e f60619k;

    /* renamed from: m */
    public boolean f60621m;

    /* renamed from: j */
    public final m0 f60618j = l0.f60595a;

    /* renamed from: l */
    public final q3 f60620l = new w(this, Looper.getMainLooper());

    public x(Context context) {
        this.f60617i = null;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<RevokeMsgEvent> iListener = new IListener<RevokeMsgEvent>(b0Var) { // from class: com.tencent.mm.booter.notification.MMNotification$2
            {
                this.__eventId = 675629679;
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r11) {
                /*
                    r10 = this;
                    com.tencent.mm.autogen.events.RevokeMsgEvent r11 = (com.tencent.mm.autogen.events.RevokeMsgEvent) r11
                    r0 = 0
                    if (r11 == 0) goto La5
                    dl.ds r11 = r11.f52060g
                    com.tencent.mm.storage.i8 r11 = r11.f212651c
                    if (r11 == 0) goto La5
                    com.tencent.mm.booter.notification.x r1 = r10.f60549d
                    r1.getClass()
                    int r2 = r11.J0()
                    r3 = 4
                    r4 = 1
                    java.lang.String r5 = "MicroMsg.MMNotification"
                    if (r2 == r4) goto L80
                    int r2 = r11.F
                    r2 = r2 & r3
                    if (r2 != r3) goto L21
                    r2 = r4
                    goto L22
                L21:
                    r2 = r0
                L22:
                    if (r2 == 0) goto L25
                    goto L80
                L25:
                    int r6 = com.tencent.mm.booter.notification.x.n(r11)
                    java.lang.String r3 = r11.j()
                    int r7 = r11.getType()
                    com.tencent.mm.booter.notification.m0 r2 = r1.f60618j
                    java.lang.String r8 = r11.V0()
                    boolean r2 = r2.a(r8, r11, r6, r4)
                    if (r2 != 0) goto L44
                    java.lang.String r11 = "[no notificaion], preNotificationCheck"
                    r1 = 0
                    com.tencent.mm.sdk.platformtools.m2.s(r5, r11, r1)
                    goto La5
                L44:
                    r1.f60612d = r11
                    java.lang.String r2 = r11.V0()
                    r1.f60609a = r2
                    java.lang.String r4 = ""
                    r1.f60613e = r4
                    long r8 = r11.P0()
                    java.lang.Long r11 = java.lang.Long.valueOf(r8)
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
                    java.lang.Integer r8 = java.lang.Integer.valueOf(r6)
                    java.lang.String r9 = com.tencent.mm.sdk.platformtools.x8.G1(r3)
                    java.lang.Object[] r11 = new java.lang.Object[]{r2, r11, r4, r8, r9}
                    java.lang.String r2 = "notifyRevorkMessage talker:%s msgid:%d type:%d tipsFlag:%d content:%s"
                    com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r11)
                    com.tencent.mm.sdk.platformtools.q3 r11 = r1.f60620l
                    java.lang.String r2 = r1.f60609a
                    r8 = 1
                    r4 = r7
                    r5 = r6
                    r6 = r8
                    android.os.Message r1 = r1.o(r2, r3, r4, r5, r6)
                    r2 = 200(0xc8, double:9.9E-322)
                    r11.sendMessageDelayed(r1, r2)
                    goto La5
                L80:
                    int r1 = r11.J0()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    int r2 = r11.F
                    r2 = r2 & r3
                    if (r2 != r3) goto L8e
                    goto L8f
                L8e:
                    r4 = r0
                L8f:
                    java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)
                    long r3 = r11.P0()
                    java.lang.Long r11 = java.lang.Long.valueOf(r3)
                    java.lang.Object[] r11 = new java.lang.Object[]{r1, r2, r11}
                    java.lang.String r1 = "notifyRevorkMessage is sender:%s, isSelfLocalRevoke:%s msgid:%d"
                    com.tencent.mm.sdk.platformtools.m2.s(r5, r1, r11)
                La5:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.booter.notification.MMNotification$2.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        IListener<SendMsgFailNotificationEvent> iListener2 = new IListener<SendMsgFailNotificationEvent>(b0Var) { // from class: com.tencent.mm.booter.notification.MMNotification$3
            {
                this.__eventId = 1082806728;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SendMsgFailNotificationEvent sendMsgFailNotificationEvent = (SendMsgFailNotificationEvent) iEvent;
                if (sendMsgFailNotificationEvent != null) {
                    sendMsgFailNotificationEvent.f52096g.getClass();
                    x xVar = this.f60550d;
                    Context context2 = xVar.f60617i;
                    try {
                        m2.s("showSendMsgFailNotification fromUserName:%s msgType:%d", null, 0);
                        if (!ChattingUI.class.getName().equals(((ActivityManager) context2.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningTasks(1).get(0).topActivity.getClassName())) {
                            Intent intent = new Intent(context2, (Class<?>) ChattingUI.class);
                            intent.putExtra("nofification_type", "pushcontent_notification");
                            intent.putExtra("Intro_Is_Muti_Talker", true);
                            intent.putExtra("Chat_User", (String) null);
                            intent.putExtra("MainUI_User_Last_Msg_Type", 0);
                            intent.addFlags(536870912);
                            intent.addFlags(67108864);
                            PendingIntent activity = PendingIntent.getActivity(context2, 35, intent, eo.g0.a(1073741824));
                            s3.j0 j0Var = new s3.j0(context2, po4.a.b());
                            j0Var.m(null);
                            j0Var.B.when = System.currentTimeMillis();
                            j0Var.g(context2.getString(R.string.xr));
                            j0Var.f(context2.getString(R.string.gv9));
                            j0Var.f351597g = activity;
                            Notification notificationC = j0Var.c();
                            notificationC.icon = R.drawable.c7v;
                            notificationC.defaults |= 1;
                            notificationC.flags |= 16;
                            xVar.m(35, notificationC, true);
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.MMNotification", e16, "", new Object[0]);
                    }
                }
                return false;
            }
        };
        this.f60621m = false;
        this.f60617i = context;
        this.f60609a = "";
        this.f60613e = "";
        this.f60610b = "";
        this.f60616h = 0L;
        this.f60615g = false;
        this.f60619k = new ql.e();
        List list = ed3.m.f220529d;
        synchronized (list) {
            if (!((ArrayList) list).contains(this)) {
                ((ArrayList) list).add(this);
            }
        }
        if (dw0.l.f216659s == null) {
            dw0.l.f216659s = this;
        }
        ol1.c.f320431g = this;
        iListener2.alive();
        iListener.alive();
    }

    /* JADX WARN: Removed duplicated region for block: B:1002:0x0a7f  */
    /* JADX WARN: Removed duplicated region for block: B:1006:0x0a9b  */
    /* JADX WARN: Removed duplicated region for block: B:1024:0x0aef  */
    /* JADX WARN: Removed duplicated region for block: B:1028:0x0afb  */
    /* JADX WARN: Removed duplicated region for block: B:1029:0x0b2e  */
    /* JADX WARN: Removed duplicated region for block: B:1036:0x0b5b  */
    /* JADX WARN: Removed duplicated region for block: B:1039:0x0b85  */
    /* JADX WARN: Removed duplicated region for block: B:1042:0x0b9b  */
    /* JADX WARN: Removed duplicated region for block: B:1043:0x0b9d  */
    /* JADX WARN: Removed duplicated region for block: B:1046:0x0bc8  */
    /* JADX WARN: Removed duplicated region for block: B:1047:0x0bca  */
    /* JADX WARN: Removed duplicated region for block: B:1050:0x0c07  */
    /* JADX WARN: Removed duplicated region for block: B:1051:0x0c0d  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:747:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:791:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:798:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:800:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:809:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:812:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:813:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:816:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:822:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:825:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:829:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:853:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:863:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:871:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:873:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:874:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:877:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:879:0x0779  */
    /* JADX WARN: Removed duplicated region for block: B:880:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:883:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:884:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:891:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:892:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:896:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:898:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:900:0x07b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:932:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:980:0x09fe  */
    /* JADX WARN: Removed duplicated region for block: B:983:0x0a0b  */
    /* JADX WARN: Removed duplicated region for block: B:986:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:987:0x0a32  */
    /* JADX WARN: Removed duplicated region for block: B:994:0x0a49 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:997:0x0a52  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(com.tencent.mm.booter.notification.x r30, java.lang.String r31, java.lang.String r32, int r33, int r34, boolean r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3181
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.booter.notification.x.d(com.tencent.mm.booter.notification.x, java.lang.String, java.lang.String, int, int, boolean):void");
    }

    public static int n(i8 i8Var) {
        Map mapC;
        int i16 = d3.i4(i8Var.V0()) ? 3 : b2.E(i8Var.V0()) ? 0 : 3;
        if (i8Var.y0() != -1 && bu0.z.f(i8Var.V0())) {
            cu0.h hVarG0 = x2.ya().G0(i8Var.y0());
            if (!hVarG0.G0() && hVarG0.y0(1)) {
                return i16;
            }
        }
        String str = i8Var.G;
        if (!x8.K0(str) && (mapC = da.c(str, "msgsource", null)) != null && !mapC.isEmpty()) {
            try {
                int iO = x8.O((String) mapC.get(".msgsource.tips"), i16);
                if ((iO & 1) != 0 || (iO & 2) == 0) {
                    return iO;
                }
                return 0;
            } catch (Exception unused) {
            }
        }
        return i16;
    }

    @Override // nt0.f8
    public void a(i8 i8Var) {
        nl.w.e("notifyFirstNotification");
        if (i8Var == null) {
            return;
        }
        if (i8Var.J0() == 1) {
            m2.s("MicroMsg.MMNotification", "notifyFirst is sender , msgid:%d ", Long.valueOf(i8Var.P0()));
            nl.w.f("isSender");
            return;
        }
        o9 o9VarW = g9.w(i8Var.G);
        if (o9VarW != null && o9VarW.f314373j == 1) {
            nl.w.f("isLbs");
            return;
        }
        int iN = n(i8Var);
        this.f60612d = i8Var;
        this.f60609a = i8Var.V0();
        String strJ = i8Var.j();
        int type = i8Var.getType();
        this.f60613e = "";
        m2.j("MicroMsg.MMNotification", "notifyFirst talker:%s msgid:%d type:%d tipsFlag:%d content:%s", this.f60609a, Long.valueOf(i8Var.P0()), Integer.valueOf(type), Integer.valueOf(iN), x8.G1(strJ));
        if (!this.f60618j.a(this.f60609a, this.f60612d, iN, false)) {
            m2.s("MicroMsg.MMNotification", "[no notificaion], preNotificationCheck", null);
        } else {
            nl.w.e("notifyMessage");
            this.f60620l.sendMessageDelayed(o(this.f60609a, strJ, type, iN, 0), 200L);
        }
    }

    @Override // nt0.f8
    public void b(int i16, String str, String str2, String str3, String str4, Bundle bundle) {
        Time time = new Time();
        time.setToNow();
        if (ho.b.n(time.hour, time.minute, a3.f181960a)) {
            try {
                Context context = a3.f181960a;
                boolean zH = ho.b.h();
                boolean zB = ho.b.b();
                if (zH) {
                    m2.j("MiroMsg.NotificationUtil", "notification.shake:  notifyEngageRemind isShake~: true", null);
                    x8.L1(context, true);
                }
                if (zB) {
                    Pair pairH = ho.l.h();
                    z0.a(context, (String) pairH.second, ((Boolean) pairH.first).booleanValue());
                }
            } catch (Exception e16) {
                m2.n("MiroMsg.NotificationUtil", e16, "", new Object[0]);
            }
        } else {
            m2.j("MiroMsg.NotificationUtil", "no shake & sound notification during background deactive time", null);
        }
        Intent intent = new Intent();
        intent.setClassName(a3.f181961b, "com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        intent.putExtra("rawUrl", str3);
        intent.putExtra("useJs", true);
        intent.putExtra("vertical_scroll", true);
        intent.setFlags(872415232);
        if (str4 != null && bundle != null) {
            intent.putExtra("bizofstartfrom", str4);
            intent.putExtra("startwebviewparams", bundle);
        }
        PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 0, intent, eo.g0.a(134217728));
        s3.j0 j0Var = new s3.j0(a3.f181960a, "reminder_channel_id");
        j0Var.m(null);
        j0Var.B.when = System.currentTimeMillis();
        j0Var.g(str);
        j0Var.f(str2);
        j0Var.f351597g = activity;
        Notification notificationC = j0Var.c();
        notificationC.icon = R.drawable.c7v;
        notificationC.flags |= 16;
        ((NotificationManager) a3.f181960a.getSystemService("notification")).notify(i16, notificationC);
    }

    @Override // nt0.f8
    public void c(List list) {
        int i16;
        i8 i8Var;
        if (list == null || list.size() <= 0) {
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(list == null ? -1 : list.size());
            boolean z16 = x8.f182599a;
            objArr[1] = new c4();
            m2.s("MicroMsg.MMNotification", "notifyOther newMsgList:%d :%s", objArr);
            return;
        }
        int size = list.size() - 1;
        int i17 = 0;
        while (true) {
            if (size < 0) {
                i16 = i17;
                i8Var = null;
                break;
            }
            i8Var = (i8) list.get(size);
            int iN = n(i8Var);
            if (this.f60618j.a(i8Var.V0(), i8Var, iN, false)) {
                i16 = iN;
                break;
            } else {
                size--;
                i17 = iN;
            }
        }
        if (i8Var == null) {
            m2.s("MicroMsg.MMNotification", "notifyOther msg == null", null);
            return;
        }
        this.f60613e = "";
        this.f60609a = i8Var.V0();
        String strJ = i8Var.j();
        int type = i8Var.getType();
        this.f60612d = i8Var;
        m2.j("MicroMsg.MMNotification", "notifyOther talker:%s msgid:%d type:%d tipsFlag:%d content:%s", this.f60609a, Long.valueOf(i8Var.P0()), Integer.valueOf(type), Integer.valueOf(i16), x8.G1(strJ));
        this.f60620l.sendMessageDelayed(o(this.f60609a, strJ, type, i16, 0), 200L);
    }

    public final void e() {
        this.f60615g = false;
        this.f60618j.f60598a.b();
    }

    public void f(int i16) {
        l0.f60595a.f60598a.getClass();
        pl.g gVar = pl.f.f328105a;
        gVar.getClass();
        gVar.d(new l1(a3.f181960a), i16);
    }

    public void g(int i16) {
        ArrayList arrayList;
        l0.f60595a.f60598a.getClass();
        if (i16 == 0) {
            return;
        }
        pl.b bVar = pl.f.f328105a.f328108f;
        synchronized (bVar) {
            if (bVar.f328103d == null) {
                bVar.g();
            }
            arrayList = new ArrayList();
            Iterator it = bVar.iterator();
            while (it.hasNext()) {
                pl.a aVar = (pl.a) it.next();
                if ((aVar.f328102i & i16) != 0 && !arrayList.contains(Integer.valueOf(aVar.f328097d))) {
                    arrayList.add(Integer.valueOf(aVar.f328097d));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        l1 l1Var = new l1(a3.f181960a);
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            pl.f.f328105a.d(l1Var, ((Integer) it5.next()).intValue());
        }
    }

    @Override // nt0.f8
    public Looper getLooper() {
        return Looper.getMainLooper();
    }

    public void h() {
        try {
            String string = a3.f181960a.getSharedPreferences("notify_newfriend_prep", 0).getString("notify_newfriend_prep", null);
            if (string != null) {
                for (String str : string.split(",")) {
                    int iD1 = x8.D1(str, 0);
                    if (iD1 > 0) {
                        ((x) n8.f()).f(iD1);
                    }
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MMNotification", e16, "try cancel notification fail: %s", e16.getMessage());
        }
    }

    public void i(String str) {
        if (this.f60615g) {
            p3 p3VarP = ((com.tencent.mm.storage.q3) n8.b().s()).p(str);
            if (p3VarP != null && p3VarP.g1() != 0) {
                e();
            } else if (com.tencent.mm.ui.conversation.q3.f195120g.b() == 0) {
                e();
            }
        }
    }

    public void j(boolean z16) {
        this.f60614f = z16;
        m2.j("MicroMsg.MMNotification", "set hideNotification: %s", Boolean.valueOf(z16));
    }

    public int k(Notification notification) {
        ql.b bVar = new ql.b();
        Context context = a3.f181960a;
        ql.e eVar = new ql.e();
        StringBuilder sb6 = new StringBuilder();
        boolean zI = ql.e.i(sb6);
        if (zI && ((zI = zI & (!eVar.g("", sb6)))) && ((zI = zI & eVar.e(3, sb6))) && ((zI = zI & (!eVar.l(false, 0L, sb6)))) && ((zI = zI & (!eVar.b("", sb6)))) && ((zI = zI & (!eVar.c("", null, sb6)))) && ((zI = zI & eVar.k(0, "", sb6)))) {
            zI = (!eVar.j()) & zI;
        }
        m2.j("MicroMsg.Notification.Silent.Handle", "[isNeedSound] conditions check detail: %s", sb6.toString());
        ql.e eVar2 = new ql.e();
        StringBuilder sb7 = new StringBuilder();
        boolean zF = ql.e.f(sb7);
        if (zF && ((zF = zF & (!eVar2.g("", sb7))))) {
            boolean zD = eVar2.d(3, sb7) & zF;
            if (zD) {
                boolean z16 = (!eVar2.l(false, 0L, sb7)) & zD;
                if (z16) {
                    boolean z17 = (!eVar2.c("", null, sb7)) & z16;
                    zF = !z17 ? z17 : (!eVar2.j()) & z17;
                } else {
                    zF = z16;
                }
            } else {
                zF = zD;
            }
        }
        m2.j("MicroMsg.Notification.Silent.Handle", "[isNeedShake] conditions check detail: %s", sb7.toString());
        bVar.a(context, zI, zF, notification, "");
        return bVar.f337857a;
    }

    public int l(Notification notification, boolean z16) {
        m0 m0Var = l0.f60595a;
        return m0Var.f60598a.a(new NotificationItem(-1, notification, z16), null);
    }

    public void m(int i16, Notification notification, boolean z16) {
        m0 m0Var = l0.f60595a;
        m0Var.f60598a.a(new NotificationItem(i16, notification, z16), null);
    }

    public final Message o(String str, String str2, int i16, int i17, int i18) {
        boolean z16 = x8.f182599a;
        c4.b(true);
        Message messageObtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putString("notification.show.talker", str);
        bundle.putString("notification.show.message.content", str2);
        bundle.putInt("notification.show.message.type", i16);
        bundle.putInt("notification.show.tipsflag", i17);
        messageObtain.setData(bundle);
        messageObtain.what = i18;
        return messageObtain;
    }
}
