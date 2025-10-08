package u34;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.LauncherUI;
import nt0.n8;
import vr.v1;

/* loaded from: classes9.dex */
public class p implements wv0.d {

    /* renamed from: d, reason: collision with root package name */
    public String f369642d = "";

    /* renamed from: e, reason: collision with root package name */
    public boolean f369643e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f369644f = false;

    /* renamed from: g, reason: collision with root package name */
    public final q3 f369645g = new q3(Looper.getMainLooper());

    /* renamed from: h, reason: collision with root package name */
    public Notification f369646h;

    /* renamed from: i, reason: collision with root package name */
    public String f369647i;

    @Override // wv0.d
    public void H1(String str, int i16, int i17) {
        this.f369643e = false;
    }

    @Override // wv0.d
    public void I2(String str, String str2) {
        if (this.f369644f) {
            return;
        }
        c();
    }

    @Override // wv0.d
    public void K0(int i16, int i17, String str) {
    }

    @Override // wv0.d
    public void N4(int i16) {
    }

    @Override // wv0.d
    public void P() {
    }

    @Override // wv0.d
    public void P2() {
    }

    @Override // wv0.d
    public void P3() {
        a();
    }

    @Override // wv0.d
    public void Q1() {
    }

    @Override // wv0.d
    public void U0(String str) {
    }

    public void a() {
        ((com.tencent.mm.booter.notification.x) n8.f()).f(100);
    }

    public final void b(String str) {
        boolean z16;
        if (x8.K0(l.ga().f369599h)) {
            m2.s("MicroMsg.TalkRoomDisplayMgr", "yy checkServer null", null);
            a();
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            this.f369647i = str;
            s3.j0 j0Var = new s3.j0(a3.f181960a, "reminder_channel_id");
            j0Var.m(str);
            j0Var.B.when = 0L;
            Notification notificationC = j0Var.c();
            this.f369646h = notificationC;
            notificationC.icon = R.drawable.bnx;
            notificationC.flags = 32;
            c();
        }
    }

    public final void c() {
        boolean z16;
        if (x8.K0(l.ga().f369599h)) {
            m2.s("MicroMsg.TalkRoomDisplayMgr", "yy checkServer null", null);
            a();
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            if (this.f369646h == null) {
                m2.e("MicroMsg.TalkRoomDisplayMgr", "yy updateNotify error no notification", null);
                return;
            }
            String strA = g0.a(a3.f181960a, l.ga().f369599h);
            String string = l.ga().f369614z ? a3.f181960a.getString(R.string.jom) : a3.f181960a.getString(R.string.joj, Integer.valueOf(l.ga().k().size()));
            ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).getClass();
            Intent intent = new Intent(a3.f181960a, (Class<?>) LauncherUI.class);
            intent.putExtra("nofification_type", "talkroom_notification");
            intent.addFlags(67108864);
            intent.putExtra("enter_chat_usrname", l.ga().f369599h);
            PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 100, intent, eo.g0.a(268435456));
            s3.j0 j0Var = new s3.j0(a3.f181960a, "reminder_channel_id");
            j0Var.m(this.f369647i);
            j0Var.B.when = 0L;
            j0Var.g(strA);
            j0Var.f(string);
            j0Var.f351597g = activity;
            Notification notificationC = j0Var.c();
            this.f369646h = notificationC;
            notificationC.icon = R.drawable.bnx;
            notificationC.flags = 32;
            ((com.tencent.mm.booter.notification.x) n8.f()).m(100, this.f369646h, false);
        }
    }

    @Override // wv0.d
    public void j3() {
    }

    @Override // wv0.d
    public void n5(String str) {
        this.f369642d = str;
    }

    @Override // wv0.d
    public void q1() {
        this.f369643e = false;
    }
}
