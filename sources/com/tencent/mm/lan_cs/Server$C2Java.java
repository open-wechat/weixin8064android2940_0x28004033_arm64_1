package com.tencent.mm.lan_cs;

import ag1.f;
import ag1.g;
import com.tencent.mars.cdn.CdnLogic;
import dh0.c;
import dh0.d;
import hg1.i;
import java.io.IOException;

/* loaded from: classes14.dex */
public class Server$C2Java {
    public static void onConnect(String str, int i16) {
        c cVar = d.f211485a;
        if (cVar != null) {
            g gVar = ((f) cVar).f3008a;
            gVar.f3016b = str;
            gVar.f3017c = i16;
        }
    }

    public static void onDisconnect(String str, int i16) {
        c cVar = d.f211485a;
        if (cVar != null) {
            f fVar = (f) cVar;
            fVar.getClass();
            fVar.f3008a.d(true, 0, CdnLogic.kMediaTypeBeatificFile, "listen server onDisconnect".getBytes());
        }
    }

    public static void onRecv(String str, int i16, byte[] bArr) {
        c cVar = d.f211485a;
        if (cVar != null) {
            g gVar = ((f) cVar).f3008a;
            gVar.f3016b = str;
            gVar.f3017c = i16;
            try {
                g.c(gVar, bArr);
            } catch (IOException e16) {
                gVar.d(true, 0, 10006, ("server readErr:" + e16.toString()).getBytes());
            }
        }
    }

    public static void onSend(String str, int i16, int i17) {
        c cVar = d.f211485a;
        if (cVar == null || ((f) cVar).f3008a.f3015a.get() != 1) {
            return;
        }
        i.K(i17);
    }
}
