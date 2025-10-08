package com.tencent.mm.plugin.voip.model;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class t1 {

    /* renamed from: a, reason: collision with root package name */
    public static final t1 f166754a = new t1();

    /* renamed from: b, reason: collision with root package name */
    public static final String f166755b = (vj0.b.h() + "voip") + "/Models";

    /* renamed from: c, reason: collision with root package name */
    public static final Map f166756c = ph5.c1.j(new oh5.l(3, "cldnn_ns_16k.bin"), new oh5.l(4, "cldnn_ns_48k.bin"), new oh5.l(7, "rnnhowlsup_16k.bin"), new oh5.l(8, "cldnnhowlsup_16k.bin"), new oh5.l(9, "cldnnhowlsup_48k.bin"), new oh5.l(10, "channels_ns_16k.bin"), new oh5.l(11, "channels_ns_48k.bin"), new oh5.l(12, "tfunet_aec_16k.xnet"), new oh5.l(13, "cfn_ns_16k.xnet"), new oh5.l(14, "mcfusion_aec_16k.xnet"), new oh5.l(15, "mcfusion_aec_32k.xnet"));

    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<CheckResUpdateCacheFileEvent>(b0Var) { // from class: com.tencent.mm.plugin.voip.model.VoipModelResMgr$checkResUpdateCacheFileEventListener$1
            {
                this.__eventId = 905296653;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.s2 s2Var = event.f51400g;
                if (s2Var.f214046a != 112 || !s2Var.f214050e) {
                    return false;
                }
                int i16 = s2Var.f214047b;
                z7 z7VarA = z7.a(s2Var.f214048c);
                String str = z7VarA.f199965f;
                if (str != null) {
                    String strK = e8.k(str, false, false);
                    if (!str.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                    t1 t1Var = t1.f166754a;
                    t1Var.a();
                    Map map = t1.f166756c;
                    String str2 = (String) map.get(Integer.valueOf(i16));
                    if (str2 != null) {
                        String str3 = t1.f166755b + '/' + str2;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipModelResMgr", "Copying file: " + s2Var.f214048c + " to " + str3, null);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipModelResMgr", "Copy result: " + (w6.d(s2Var.f214048c, str3, false) > 0), null);
                    }
                    t1Var.a();
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        String strFa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).fa(112, iIntValue);
                        String str4 = (String) map.get(Integer.valueOf(iIntValue));
                        if (str4 != null) {
                            String str5 = t1.f166755b + '/' + str4;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipModelResMgr", "Copying model: " + strFa + " to " + str5, null);
                            long jD = w6.d(strFa, str5, false);
                            StringBuilder sb6 = new StringBuilder("Copy result: ");
                            sb6.append(jD);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipModelResMgr", sb6.toString(), null);
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoipModelResMgr", "file not exits: " + s2Var.f214048c, null);
                }
                return true;
            }
        };
    }

    public final void a() {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipModelResMgr", "Directory creation result: " + w6.v(f166755b), null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VoipModelResMgr", e16, "Failed to create model directory", new Object[0]);
        }
    }

    public final void b(StringBuilder stringBuilder) {
        kotlin.jvm.internal.o.g(stringBuilder, "stringBuilder");
        stringBuilder.append(f166755b);
    }

    public final void c(StringBuilder stringBuilder, int i16, int i17) {
        kotlin.jvm.internal.o.g(stringBuilder, "stringBuilder");
        String str = (String) f166756c.get(Integer.valueOf(i17));
        if (str == null) {
            stringBuilder.append(((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).ma(i16, i17));
            return;
        }
        u1 u1Var = v1.f166762d;
        try {
            u1Var.a();
            String strQ = w6.q(v1.f166763e + '/' + u1Var.b(u1Var.c(str)));
            if (strQ == null) {
                strQ = "";
            }
            if (strQ.length() >= 7) {
                strQ = strQ.substring(strQ.length() - 7);
                kotlin.jvm.internal.o.f(strQ, "substring(...)");
            }
            stringBuilder.append(strQ);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("VoipModelUdrMgr", "Failed to get MD5 for ".concat(str), e16);
            stringBuilder.append("");
        }
    }

    public final void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipModelResMgr", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }
}
