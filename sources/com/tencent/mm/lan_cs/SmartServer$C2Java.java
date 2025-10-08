package com.tencent.mm.lan_cs;

import com.tencent.mm.sdk.platformtools.m2;
import dh0.e;
import dh0.f;
import ep4.i;

/* loaded from: classes6.dex */
public class SmartServer$C2Java {
    public static void onSendFail(String str, int i16) {
        e eVar = f.f211486a;
        if (eVar != null) {
            ((i) eVar).getClass();
            m2.s("MicroMsg.FileSmartServerMgr", "onSendFail " + str + ", " + i16, null);
            ql3.f.INSTANCE.idkeyStat(1680L, 4L, 1L, false);
        }
    }

    public static void onSendProgressChange(String str, long j16, long j17) {
        e eVar = f.f211486a;
        if (eVar != null) {
            ((i) eVar).getClass();
            m2.s("MicroMsg.FileSmartServerMgr", "onSendProgressChange " + str + ' ' + j16 + ' ' + j17, null);
        }
    }

    public static void onSendSucc(String str) {
        e eVar = f.f211486a;
        if (eVar != null) {
            ((i) eVar).getClass();
            m2.s("MicroMsg.FileSmartServerMgr", "onSendSucc " + str, null);
            ql3.f.INSTANCE.idkeyStat(1680L, 3L, 1L, false);
        }
    }
}
