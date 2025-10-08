package com.tencent.mm.lan_cs;

import ag1.g;
import com.tencent.mars.cdn.CdnLogic;
import dh0.a;
import dh0.b;
import java.io.IOException;

/* loaded from: classes14.dex */
public class Client$C2Java {
    public static void onDisconnect(String str, int i16) {
        a aVar = b.f211484a;
        if (aVar != null) {
            ag1.a aVar2 = (ag1.a) aVar;
            aVar2.getClass();
            aVar2.f2969a.d(true, 0, CdnLogic.kMediaTypeBeatificFile, "client onDisconnect".getBytes());
        }
    }

    public static void onRecv(String str, int i16, byte[] bArr) {
        a aVar = b.f211484a;
        if (aVar != null) {
            g gVar = ((ag1.a) aVar).f2969a;
            gVar.f3016b = str;
            gVar.f3017c = i16;
            try {
                g.c(gVar, bArr);
            } catch (IOException e16) {
                gVar.d(true, 0, 10006, ("client readErr:" + e16.toString()).getBytes());
            }
        }
    }
}
