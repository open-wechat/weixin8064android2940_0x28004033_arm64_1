package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
class k0 implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d */
    public static String f90490d;

    /* renamed from: e */
    public static final com.tencent.mm.network.s0 f90491e = new j0();

    public static class a implements com.tencent.mm.ipcinvoker.j {
        private a() {
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            int i16 = ((Bundle) obj).getInt("newState", 0);
            String strC = w4.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNetworkMgr", "hy: %s on network changed: %d (%s)", com.tencent.mm.app.z.f51272c, Integer.valueOf(i16), strC);
            if ("NON_NETWORK".equals(strC)) {
                o2.INSTANCE.getClass();
                g0.f90470c.OnNetworkChange(0, null);
            } else if ("2G".equals(strC)) {
                o2.INSTANCE.getClass();
                g0.f90470c.OnNetworkChange(1, null);
            } else if ("3G".equals(strC)) {
                o2.INSTANCE.getClass();
                g0.f90470c.OnNetworkChange(3, null);
            } else if ("WIFI".equals(strC)) {
                o2.INSTANCE.getClass();
                g0.f90470c.OnNetworkChange(4, null);
            } else if ("4G".equals(strC)) {
                o2.INSTANCE.getClass();
                g0.f90470c.OnNetworkChange(5, null);
            }
            if (rVar != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("err_code", 0);
                bundle.putString("err_desc", oa.b.SUCCESS);
                rVar.a(bundle);
            }
        }
    }

    private k0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        String str;
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("from_process", "");
        f90490d = string;
        int i16 = -1;
        if (x8.K0(string) || !f90490d.startsWith("com.tencent.mm")) {
            str = "invalid package name " + f90490d;
        } else {
            int i17 = bundle.getInt("opcode", -1);
            com.tencent.mm.network.s0 s0Var = f90491e;
            if (i17 == 0) {
                rg0.j1.n().a(s0Var);
            } else if (i17 == 1) {
                rg0.j1.n().d(s0Var);
            } else {
                i16 = -2;
                str = "not valid op code";
            }
            i16 = 0;
            str = oa.b.SUCCESS;
        }
        if (rVar != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("err_code", i16);
            bundle2.putString("err_desc", str);
            rVar.a(bundle2);
        }
    }
}
