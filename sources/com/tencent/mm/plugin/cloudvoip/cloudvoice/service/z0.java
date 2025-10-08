package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import com.tencent.mm.plugin.appbrand.utils.u3;
import java.io.IOException;
import java.util.HashMap;
import wq4.m40;

/* loaded from: classes13.dex */
public class z0 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f90723a;

    public z0(o2 o2Var) {
        this.f90723a = o2Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object a(int i16, Object obj) {
        final m40 m40Var = (m40) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: on receive cmd msg", null);
        this.f90723a.m(new Runnable() { // from class: com.tencent.mm.plugin.cloudvoip.cloudvoice.service.z0$$a
            @Override // java.lang.Runnable
            public final void run() {
                o2 o2Var = this.f90724d.f90723a;
                if (o2Var.F != null) {
                    HashMap map = new HashMap();
                    m40 m40Var2 = m40Var;
                    map.put("data", u3.e(m40Var2.f404641d.g()));
                    map.put("from_member_id", Integer.valueOf(m40Var2.f404642e));
                    o2Var.F.a(0, 0, "", map);
                }
            }
        });
        return "";
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object b(byte[] bArr) {
        m40 m40Var = new m40();
        try {
            m40Var.parseFrom(bArr);
            return m40Var;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenVoice.OpenVoiceService", e16, "hy: unable to parse from data", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public byte[] c(Object obj) {
        return new byte[0];
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public boolean d() {
        return true;
    }
}
