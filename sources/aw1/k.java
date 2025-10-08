package aw1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.bluetooth.h0;
import com.tencent.mm.plugin.exdevice.model.l2;
import com.tencent.mm.plugin.exdevice.model.o3;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import yv1.n0;

/* loaded from: classes10.dex */
public class k extends o3 implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f10062d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10063e;

    /* renamed from: f, reason: collision with root package name */
    public final String f10064f;

    /* renamed from: g, reason: collision with root package name */
    public final int f10065g;

    public k(String str, String str2, String str3, int i16) {
        this.f10062d = null;
        this.f10063e = null;
        this.f10064f = null;
        this.f10065g = -1;
        this.f10062d = str;
        this.f10063e = str2;
        this.f10064f = str3;
        this.f10065g = i16;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.o3
    public boolean a(n0 n0Var, d dVar) {
        StringBuilder sb6 = new StringBuilder("execute MMWifiStatusSubscribeTaskExcuter. brandName=");
        String str = this.f10062d;
        sb6.append(str);
        sb6.append(",deviceType=");
        String str2 = this.f10063e;
        sb6.append(str2);
        sb6.append(",deviceId=");
        String str3 = this.f10064f;
        sb6.append(str3);
        sb6.append(",reqType=");
        int i16 = this.f10065g;
        sb6.append(i16);
        m2.j("MicroMsg.exdevice.MMWifiStatusSubscribeTaskExcuter", sb6.toString(), null);
        j1.n().f345592b.a(h0.CTRL_INDEX, this);
        j1.n().f345592b.g(new l2(str, str2, str3, i16));
        return false;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.exdevice.MMWifiStatusSubscribeTaskExcuter", "onSceneEnd. errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        j1.n().f345592b.s(h0.CTRL_INDEX, this);
    }
}
