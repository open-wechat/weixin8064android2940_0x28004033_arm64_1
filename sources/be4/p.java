package be4;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import eo.g0;
import s3.j0;

/* loaded from: classes8.dex */
public class p implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoipCSMainUI f14839d;

    public p(VoipCSMainUI voipCSMainUI) {
        this.f14839d = voipCSMainUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 44, new Intent(a3.f181960a, (Class<?>) VoipCSMainUI.class), g0.a(134217728));
        j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
        VoipCSMainUI voipCSMainUI = this.f14839d;
        j0Var.m(voipCSMainUI.f167228v);
        j0Var.g(voipCSMainUI.f167229w);
        j0Var.f(voipCSMainUI.f167227u);
        j0Var.f351597g = activity;
        j0Var.h(2, true);
        Notification notificationC = j0Var.c();
        notificationC.icon = R.drawable.c7v;
        notificationC.flags |= 32;
        ((x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).m(44, notificationC, false);
        return true;
    }
}
