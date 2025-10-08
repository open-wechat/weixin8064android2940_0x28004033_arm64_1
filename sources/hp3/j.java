package hp3;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.tools.v3;
import com.tencent.mm.ui.tools.z3;
import ht4.x0;
import iw1.d0;
import iw1.e0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import lv0.b0;
import nt0.w1;
import nt0.wb;
import r53.i3;
import rg0.j1;
import rg0.m;
import s3.l1;
import s53.h0;
import tq4.lf;
import wq4.pw2;
import wq4.rw4;

@cv4.b
/* loaded from: classes7.dex */
public class j extends w {

    /* renamed from: e */
    public static List f264300e;

    /* renamed from: d */
    public final x0 f264301d = new i(this);

    public static void aa() {
        j1.u().d().x(y2.USERINFO_CROWDTEST_APPLY_EXPIRE_LONG, 0L);
        j1.u().d().x(y2.USERINFO_CROWDTEST_APPLY_LINK_STRING, "");
        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
        ke0.a.g().p(262157, false);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        m2.j("MicroMsg.SubCoreSetting", "SubCoreSetting onAccountPostReset:%s", Long.valueOf(System.currentTimeMillis()));
        int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_CROWDTEST_CLIENT_VERSION_INT, Integer.valueOf(lf.f366626g))).intValue();
        long jLongValue = ((Long) j1.u().d().m(y2.USERINFO_CROWDTEST_APPLY_EXPIRE_LONG, 0L)).longValue();
        if (iIntValue <= lf.f366626g || jLongValue < System.currentTimeMillis()) {
            aa();
        }
        m2.j("MicroMsg.SubCoreSetting", "SubCoreSetting onAccountPostReset flavorBlueCV: " + ((Integer) j1.u().d().m(y2.USERINFO_FLAVOR_BLUE_CLIENT_VERSION_INT, 0)).intValue() + ",CLIENT_VERSION:" + lf.f366626g, null);
        String str = z.f182616a;
        int iQ1 = x8.q1((Integer) j1.u().d().l(14, null));
        boolean z16 = r4.H("updateNotificationShowDetail_" + m.i()).getBoolean("notification_show_detail", false);
        m2.j("MicroMsg.SubCoreSetting", "prevCV:%s, uploadStatus:%s", Integer.valueOf(iQ1), Boolean.valueOf(z16));
        if (iQ1 == 0) {
            r4.H("updateNotificationShowDetail_" + m.i()).putBoolean("notification_show_detail", true);
        }
        if (j1.b().f345548f.f345561a) {
            j1.u().d().w(34, Integer.valueOf(w1.o() & (-1048577) & (-4194305)));
            rw4 rw4Var = new rw4();
            rw4Var.f409365d = 1048576;
            rw4Var.f409366e = 0;
            ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(39, rw4Var));
            rw4 rw4Var2 = new rw4();
            rw4Var2.f409365d = 4194304;
            rw4Var2.f409366e = 0;
            ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(39, rw4Var2));
            m2.j("MicroMsg.SubCoreSetting", "set void default open", null);
            if (!new l1(a3.f181960a).a()) {
                m2.s("MicroMsg.SubCoreSetting", "sys notification disable\uff01", null);
                g0.INSTANCE.idkeyStat(500L, 18L, 1L, false);
            }
            m2.j("MicroMsg.SubCoreSetting", "is update from %s", Integer.valueOf(j1.b().f345548f.f345562b));
            HashSet hashSet = (HashSet) wb.f314525c.e();
            if (hashSet.size() == 2) {
                String[] strArr = new String[2];
                Iterator it = hashSet.iterator();
                int i16 = 0;
                while (it.hasNext()) {
                    strArr[i16] = wb.f314525c.d((String) it.next(), "login_user_name");
                    i16++;
                }
                if (!x8.N0(strArr[0], strArr[1]) && strArr[0].equals(strArr[1])) {
                    m2.s("MicroMsg.SubCoreSetting", "old dirty data!!!", null);
                    wb wbVar = wb.f314525c;
                    wbVar.j(strArr[0]);
                    wbVar.j(strArr[1]);
                }
            }
            if (iQ1 != 0 && !z16 && w1.f() == 1) {
                boolean zA = ho.b.a();
                int iQ = w1.q();
                int i17 = !zA ? iQ | 2048 : iQ & (-2049);
                int i18 = zA ? 2 : 1;
                pw2 pw2Var = new pw2();
                pw2Var.f407714d = 10;
                pw2Var.f407715e = i18;
                ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(23, pw2Var));
                j1.u().d().w(7, Integer.valueOf(i17));
                m2.j("MicroMsg.SubCoreSetting", "upload Notification show detail: %s", Boolean.valueOf(zA));
                r4.H("updateNotificationShowDetail_" + m.i()).putBoolean("notification_show_detail", true);
            }
        } else if (iQ1 != 0 && !z16 && w1.f() == 1) {
            r4.H("updateNotificationShowDetail_" + m.i()).putBoolean("notification_show_detail", true);
        }
        if (((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("ShowTurnOnFriendVerificationSysmsgSwitch", 0) == 1 && (w1.q() & 32) == 0) {
            ((u1) ((i3) j1.s(i3.class))).fa().a(this.f264301d);
        }
        z3.f197542r = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_keyboard_version_switch, 1);
        v3.f197458b = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_keyboard_apply_windowinsets_switch, 1);
        com.tencent.mm.ui.widget.snackbar.j.f199066b = qy1.d.g().i("clicfg_open_wesnackbar_and", 1, false, true) == 1;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        m2.j("MicroMsg.SubCoreSetting", "SubCoreSetting onAccountRelease: " + System.currentTimeMillis(), null);
        ((u1) ((i3) j1.s(i3.class))).fa().e(this.f264301d);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
    }
}
