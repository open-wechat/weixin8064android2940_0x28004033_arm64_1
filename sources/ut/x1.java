package ut;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.Map;
import nt0.ac;

/* loaded from: classes9.dex */
public final class x1 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        Long lH;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StaticBackupMigrateToPcOnDemandEventListener", "onRecieveMsg", null);
        if (p0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StaticBackupMigrateToPcOnDemandEventListener", "onRecieveMsg, addMsgInfo is null, return", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StaticBackupMigrateToPcOnDemandEventListener", "onRecieveMsg, content = " + p0Var.f66635a.f395287h, null);
        Map mapC = da.c(yy0.j1.g(p0Var.f66635a.f395287h), "sysmsg", null);
        String str = (String) mapC.get(".sysmsg.chatrecordstartexport.DeviceName");
        String str2 = (String) mapC.get(".sysmsg.chatrecordstartexport.ContactName");
        String str3 = (String) mapC.get(".sysmsg.chatrecordstartexport.NickName");
        String str4 = (String) mapC.get(".sysmsg.chatrecordstartexport.CreateTime");
        if (str == null || str2 == null || str3 == null) {
            return;
        }
        long jA = fp.d.a();
        if (str4 == null || (lH = wk5.h0.h(str4)) == null) {
            return;
        }
        long jLongValue = lH.longValue() * 1000;
        if (jA - jLongValue > 60000) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StaticBackupMigrateToPcOnDemandEventListener", "msg too old, createTimeLong=" + jLongValue + ", now=" + jA, null);
            return;
        }
        if (!((sg1.s1) ((tt.v) bv4.n0.c(tt.v.class))).da()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.StaticBackupMigrateToPcOnDemandEventListener", "New migration is not enable", null);
            return;
        }
        String str5 = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        if (com.tencent.matrix.lifecycle.owners.f0.f34152u) {
            Context launcherUI = LauncherUI.getInstance();
            if (launcherUI == null) {
                launcherUI = com.tencent.mm.sdk.platformtools.a3.f181960a;
            }
            Context context = launcherUI;
            if (context == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StaticBackupMigrateToPcOnDemandEventListener", "context is null, return", null);
                return;
            } else {
                ((sg1.s1) ((tt.v) bv4.n0.c(tt.v.class))).Ba(context, str, str2, str3, jLongValue);
                return;
            }
        }
        long j16 = (CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL + jA) - jLongValue;
        long j17 = j16 <= 60000 ? j16 : 60000L;
        if (j17 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.StaticBackupMigrateToPcOnDemandEventListener", "Invalid time, remainMs=" + j17 + ", now=" + jA + ", createTime=" + jLongValue, null);
            return;
        }
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Intent intent = new Intent(context2, (Class<?>) LauncherUI.class);
        intent.putExtra("deviceName", str);
        intent.putExtra("contactName", str2);
        intent.putExtra("nickName", str3);
        intent.putExtra("msgCreateTime", jLongValue);
        intent.putExtra("nofification_type", "single_migration_to_pc_notification");
        intent.setFlags(268468224);
        PendingIntent activity = PendingIntent.getActivity(context2, 0, intent, 201326592);
        s3.j0 j0Var = new s3.j0(context2, po4.a.a());
        j0Var.B.when = jLongValue;
        j0Var.f351615y = j17;
        j0Var.h(16, true);
        j0Var.g(context2.getString(R.string.wp));
        j0Var.f(context2.getString(R.string.o09));
        j0Var.f351600j = 1;
        j0Var.f351608r = "event";
        Notification notification = j0Var.B;
        notification.defaults = -1;
        notification.flags |= 1;
        j0Var.f351597g = activity;
        notification.icon = R.drawable.c7v;
        Notification notificationC = j0Var.c();
        kotlin.jvm.internal.o.f(notificationC, "build(...)");
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).l(notificationC, true);
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StaticBackupMigrateToPcOnDemandEventListener", "onDeleteMsg", null);
    }
}
