package com.tencent.mm.plugin.sport.model;

import com.tencent.mm.autogen.events.UpdateDeviceStepReqEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.sdk.platformtools.m2;
import dl.rz;
import java.util.Date;
import java.util.TimeZone;
import tw4.d5;
import wq4.qg6;
import wq4.rg6;

/* loaded from: classes8.dex */
public class j extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f161905d = null;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f161906e;

    public j(String str, String str2, int i16, int i17, int i18, String str3, int i19) {
        this.f161906e = null;
        m2.j("MicroMsg.Sport.NetSceneUploadDeviceStep", "NetSceneUploadDeviceStep %s, %s, %s, %s, %s", str, str2, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qg6();
        lVar.f66575b = new rg6();
        lVar.f66576c = "/cgi-bin/mmoc-bin/hardware/uploaddevicestep";
        lVar.f66577d = 1261;
        int i26 = 0;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f161906e = oVarA;
        qg6 qg6Var = (qg6) oVarA.f66620a.f66594a;
        qg6Var.f408256d = str;
        qg6Var.f408257e = str2;
        qg6Var.f408258f = i16;
        qg6Var.f408259g = i17;
        qg6Var.f408260h = i18;
        d5 d5Var = c0.f161885a;
        TimeZone timeZone = TimeZone.getDefault();
        int rawOffset = timeZone.getRawOffset() / 1000;
        if (timeZone.useDaylightTime() && timeZone.inDaylightTime(new Date(System.currentTimeMillis()))) {
            i26 = 1;
        }
        qg6Var.f408261i = String.valueOf((rawOffset / 3600) + i26);
        qg6Var.f408265p = str3;
        qg6Var.f408268s = i19;
        UpdateDeviceStepReqEvent updateDeviceStepReqEvent = new UpdateDeviceStepReqEvent();
        int i27 = qg6Var.f408260h;
        rz rzVar = updateDeviceStepReqEvent.f52254g;
        rzVar.f214030a = i27;
        rzVar.f214031b = qg6Var.f408268s;
        updateDeviceStepReqEvent.e();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f161905d = u0Var;
        return dispatch(sVar, this.f161906e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1261;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Sport.NetSceneUploadDeviceStep", "NetSceneUploadDeviceStep end: errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        c1.e(10, 12);
        this.f161905d.onSceneEnd(i17, i18, str, this);
    }
}
