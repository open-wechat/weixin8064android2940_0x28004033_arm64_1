package v73;

import android.util.Base64;
import bv4.n0;
import com.tencent.mm.autogen.events.VoipCheckIsDeviceUsingEvent;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.plugin.multitalk.ilinkservice.g0;
import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.model.t1;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import nt0.ac;
import nt0.w1;
import wq4.an6;
import wq4.b4;
import wq4.nn6;
import wq4.on6;
import wq4.zm6;
import yy0.j1;

/* loaded from: classes13.dex */
public class u implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        if (e3.da().f141140n == null) {
            e3.da().f141140n = new t1();
        }
        e3.da().f141140n.getClass();
        String strG = j1.g(p0Var.f66635a.f395287h);
        Map mapC = da.c(strG, "sysmsg", null);
        if (((String) mapC.get(".sysmsg.multivoip.notfriendnotifydata")) != null) {
            m2.j("MicroMsg.SubCoreMultiTalk.MultiTalkMsgRecevie", "receive notfriendnotifydata msg:" + strG, null);
            return;
        }
        String str = (String) mapC.get(".sysmsg.voipmt.invite");
        b4 b4Var = p0Var.f66635a;
        int i16 = 2;
        if (str != null) {
            boolean z16 = x8.f182599a;
            byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
            VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = new VoipCheckIsDeviceUsingEvent();
            voipCheckIsDeviceUsingEvent.e();
            boolean z17 = voipCheckIsDeviceUsingEvent.f52284g.f214313c || gp.b.E();
            boolean zA1 = ((s95.m) n0.c(s95.m.class)).a1();
            boolean zFa = p5.fa();
            if (zFa) {
                i16 = 1;
            } else if (!z17 || zA1) {
                i16 = 0;
            }
            m2.j("MicroMsg.SubCoreMultiTalk.MultiTalkMsgRecevie", "parseMTInvite inVoIP %b inIlinkVoip %b inSystemCall %b", Boolean.valueOf(z17), Boolean.valueOf(zA1), Boolean.valueOf(zFa));
            if (z17) {
                if (((s95.o) n0.c(s95.o.class)).E8()) {
                    ((s95.o) n0.c(s95.o.class)).x5("voipmt", strG, b4Var.f395291o, b4Var.f395284e.f406577d, de4.b.CONF_NOTIFY_FROM_NEW_SYNC);
                    return;
                } else {
                    ((s95.m) n0.c(s95.m.class)).q7(bArrDecode, false, i16, true);
                    return;
                }
            }
            m2.j("MicroMsg.SubCoreMultiTalk.MultiTalkMsgRecevie", "receive invite " + j1.g(b4Var.f395287h) + " buffer len " + bArrDecode.length, null);
            i4 i4Var = i4.INSTANCE;
            i4Var.L((long) x8.q1((Integer) rg0.j1.u().f345454a.a(1)), w1.s());
            i4Var.I(bArrDecode, bArrDecode.length);
            return;
        }
        String str2 = (String) mapC.get(".sysmsg.voipmt.cancelinvite");
        if (str2 != null) {
            m2.j("MicroMsg.SubCoreMultiTalk.MultiTalkMsgRecevie", "parseMTCancelInvite", null);
            boolean z18 = x8.f182599a;
            byte[] bArrDecode2 = Base64.decode(str2.getBytes(), 0);
            i4 i4Var2 = i4.INSTANCE;
            int length = bArrDecode2.length;
            i4Var2.getClass();
            an6 an6Var = new an6();
            try {
                an6Var.parseFrom(bArrDecode2);
                if (an6Var.f394926d == 0 && an6Var.f394927e == null) {
                    m2.e("MicroMsg.Multitalk.ILinkService", "invalid cancelInviteMsg, ignore", null);
                    return;
                } else {
                    byte[] bArr = an6Var.f394927e.f181696a;
                    g0.f140784c.RecvNotify(bArr, bArr.length, i4Var2.f140840r1);
                    return;
                }
            } catch (IOException e16) {
                m2.n("MicroMsg.Multitalk.ILinkService", e16, "hy: unable to parse from data", new Object[0]);
                return;
            }
        }
        String str3 = (String) mapC.get(".sysmsg.voipmt.banner");
        if (str3 != null) {
            boolean z19 = x8.f182599a;
            byte[] bArrDecode3 = Base64.decode(str3.getBytes(), 0);
            m2.j("MicroMsg.SubCoreMultiTalk.MultiTalkMsgRecevie", "receive banner " + j1.g(b4Var.f395287h) + " buffer len " + bArrDecode3.length, null);
            i4 i4Var3 = i4.INSTANCE;
            i4Var3.L((long) x8.q1((Integer) rg0.j1.u().f345454a.a(1)), w1.s());
            zm6 zm6Var = new zm6();
            try {
                zm6Var.parseFrom(bArrDecode3);
                m2.j("MicroMsg.Multitalk.ILinkService", "got banner msg from wxgroupid %s sdkgroupid %s roomid %d seq %d status %d", zm6Var.f416223d, zm6Var.f416225f, Long.valueOf(zm6Var.f416224e), Long.valueOf(zm6Var.f416227h), Integer.valueOf(zm6Var.f416228i));
                String str4 = zm6Var.f416225f;
                if ((str4 == null || str4.equals("")) && zm6Var.f416228i != 0) {
                    return;
                }
                Iterator it = zm6Var.f416226g.iterator();
                while (it.hasNext()) {
                    nn6 nn6Var = ((on6) it.next()).f406691d;
                    i4Var3.f140822f.f(nn6Var.f405853d, nn6Var.f405854e, 0);
                }
                e3.sa().O(zm6Var.f416223d, 2);
                i4Var3.Y.d(zm6Var);
            } catch (IOException e17) {
                m2.n("MicroMsg.Multitalk.ILinkService", e17, "hy: unable to parse from data", new Object[0]);
            }
        }
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
