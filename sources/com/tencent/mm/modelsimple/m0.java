package com.tencent.mm.modelsimple;

import android.os.SystemClock;
import com.tencent.mm.autogen.events.BroadcastEvent;
import com.tencent.mm.autogen.events.LoginDisasterEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.hj;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f67227d;

    /* renamed from: e */
    public final /* synthetic */ boolean f67228e;

    /* renamed from: f */
    public final /* synthetic */ n0 f67229f;

    public m0(n0 n0Var, String str, boolean z16) {
        this.f67229f = n0Var;
        this.f67227d = str;
        this.f67228e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr = new Object[2];
        String str = this.f67227d;
        objArr[0] = Integer.valueOf(str == null ? -1 : str.length());
        boolean z16 = this.f67228e;
        objArr[1] = Boolean.valueOf(z16);
        m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdiz NetSceneGetDisasterInfo broadcastEvent content len[%d], cache[%b]", objArr);
        BroadcastEvent broadcastEvent = new BroadcastEvent();
        dl.e1 e1Var = broadcastEvent.f51360g;
        e1Var.f212672a = 5;
        e1Var.f212673b = str;
        broadcastEvent.e();
        dl.f1 f1Var = broadcastEvent.f51361h;
        String str2 = f1Var.f212774f;
        int i16 = f1Var.f212775g;
        int i17 = f1Var.f212772d;
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i16);
        n0 n0Var = this.f67229f;
        Boolean boolValueOf = Boolean.valueOf(n0Var.f67237f);
        Map map = n0.f67233h;
        m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdiz NetSceneGetDisasterInfo onGYNetEnd event.result.Actionp[%d] noticeId[%s], position[%d], manualauthSucc[%b], noticeidTickMap[%s]", numValueOf, str2, numValueOf2, boolValueOf, map);
        if (i16 != 1 || i17 != 6) {
            if (i17 == 2) {
                if (z16) {
                    n0.K(n0Var, str2, str);
                }
                boolean z17 = x8.f182599a;
                ((HashMap) map).put(str2, Long.valueOf(SystemClock.elapsedRealtime()));
                return;
            }
            return;
        }
        if (z16) {
            n0.K(n0Var, str2, str);
        }
        if (n0Var.f67237f) {
            String str3 = f1Var.f212771c;
            String str4 = f1Var.f212770b;
            m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdize NetSceneGetDisasterInfo onGYNetEnd manualauthSucc showtony after init[%b]", Boolean.valueOf(a3.f181962c));
            if (n0Var.f67238g == null) {
                n0Var.f67238g = new NetSceneGetDisasterInfo$1$1(this, com.tencent.mm.app.b0.f50648d, str3, str4);
            }
            n0Var.f67238g.alive();
        } else {
            LoginDisasterEvent loginDisasterEvent = new LoginDisasterEvent();
            String str5 = f1Var.f212771c;
            hj hjVar = loginDisasterEvent.f51830g;
            hjVar.f213040a = str5;
            hjVar.f213041b = f1Var.f212770b;
            loginDisasterEvent.e();
        }
        boolean z18 = x8.f182599a;
        ((HashMap) map).put(str2, Long.valueOf(SystemClock.elapsedRealtime()));
    }
}
