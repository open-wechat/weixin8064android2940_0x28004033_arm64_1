package com.tencent.kinda.framework.module.impl;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KCrtService;
import com.tencent.kinda.gen.KGenDigitalCrtReq;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.kinda.gen.VoidStringCallback;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.j;
import com.tencent.mm.wallet_core.model.p1;
import com.tencent.mm.wallet_core.model.r0;
import java.util.LinkedList;
import rg0.j1;
import wq4.ti6;
import wq4.us;

/* loaded from: classes10.dex */
public class KindaCrtServiceImpl implements KCrtService, u0 {
    private final String TAG = "KindaCrtServiceImpl";
    private VoidStringCallback m_deleteFailCallBack;
    private VoidCallback m_deleteSuccessCallback;
    private VoidStringCallback m_failCallback;
    private KGenDigitalCrtReq m_req;
    private VoidCallback m_successCallback;

    @Override // com.tencent.kinda.gen.KCrtService
    public void delCert() {
        this.m_deleteFailCallBack = null;
        this.m_deleteSuccessCallback = null;
        p1.c().getClass();
        String strB = p1.b();
        m2.j("KindaCrtServiceImpl", "do delete cert: %s", strB);
        p1.c().a(strB);
        j1.d().g(new r0(strB));
    }

    @Override // com.tencent.kinda.gen.KCrtService
    public String getCrtNo() {
        p1.c().getClass();
        String strB = p1.b();
        if (strB.isEmpty()) {
            m2.e("KindaCrtServiceImpl", "crt_no is empty.", null);
            return null;
        }
        Context context = KindaContext.get();
        if (context != null) {
            j.b().e(context);
        }
        if (j.b().f(strB)) {
            return strB;
        }
        m2.e("KindaCrtServiceImpl", "crt_no is not exist.", null);
        return null;
    }

    @Override // com.tencent.kinda.gen.KCrtService
    public boolean hasCrt() {
        String crtNo = getCrtNo();
        return (crtNo == null || crtNo.isEmpty()) ? false : true;
    }

    @Override // com.tencent.kinda.gen.KCrtService
    public boolean isCrtExist(String str) {
        return j.b().f(str);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.e("KindaCrtServiceImpl", "onSceneEnd. errCode: " + i17 + " errMsg: " + str, null);
        if (n1Var instanceof NetSceneKindaGenDigitalCert) {
            m2.e("KindaCrtServiceImpl", "NetSceneKindaGenDigitalCert", null);
            if (i17 == 0) {
                VoidCallback voidCallback = this.m_successCallback;
                if (voidCallback != null) {
                    voidCallback.call();
                } else {
                    m2.e("KindaCrtServiceImpl", "m_successCallback is null!!", null);
                }
            } else {
                VoidStringCallback voidStringCallback = this.m_failCallback;
                if (voidStringCallback != null) {
                    voidStringCallback.call(str);
                } else {
                    m2.e("KindaCrtServiceImpl", "m_failCallback is null!!", null);
                }
            }
            j1.n().f345592b.s(1580, this);
            return;
        }
        if (n1Var instanceof r0) {
            m2.e("KindaCrtServiceImpl", "NetSceneDeletedigitalcert", null);
            if (i17 == 0) {
                VoidCallback voidCallback2 = this.m_deleteSuccessCallback;
                if (voidCallback2 != null) {
                    voidCallback2.call();
                } else {
                    m2.e("KindaCrtServiceImpl", "m_deleteSuccessCallback is null!!", null);
                }
            } else {
                VoidStringCallback voidStringCallback2 = this.m_deleteFailCallBack;
                if (voidStringCallback2 != null) {
                    voidStringCallback2.call(str);
                } else {
                    m2.e("KindaCrtServiceImpl", "m_deleteFailCallBack is null!!", null);
                }
            }
            this.m_deleteFailCallBack = null;
            this.m_successCallback = null;
            j1.n().f345592b.s(1580, this);
        }
    }

    @Override // com.tencent.kinda.gen.KCrtService
    public String sign(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return null;
        }
        Context context = KindaContext.get();
        if (context != null) {
            j.b().e(context);
        }
        String strA = j.b().a(str, bArr);
        if (x8.K0(strA)) {
            g0.INSTANCE.c(20743, "user_identification", "pay_cert_sign", "", "", "", "", Integer.valueOf(j.b().c()));
        }
        return strA;
    }

    @Override // com.tencent.kinda.gen.KCrtService
    public void startDeleteDigitalCrtImpl(String str, VoidCallback voidCallback, VoidStringCallback voidStringCallback) {
        this.m_deleteSuccessCallback = voidCallback;
        this.m_deleteFailCallBack = voidStringCallback;
        p1.c().a(str);
        r0 r0Var = new r0(str);
        j1.n().f345592b.a(1568, this);
        j1.d().g(r0Var);
    }

    @Override // com.tencent.kinda.gen.KCrtService
    public void startGenDigitalCrtImpl(KGenDigitalCrtReq kGenDigitalCrtReq, VoidCallback voidCallback, VoidStringCallback voidStringCallback) {
        this.m_req = kGenDigitalCrtReq;
        this.m_successCallback = voidCallback;
        this.m_failCallback = voidStringCallback;
        j1.n().f345592b.a(1580, this);
        NetSceneKindaGenDigitalCert netSceneKindaGenDigitalCert = new NetSceneKindaGenDigitalCert(kGenDigitalCrtReq);
        m2.j("KindaCrtServiceImpl", "The Param of startGenDigitalCrtImpl is: " + kGenDigitalCrtReq.toString(), null);
        j1.d().g(netSceneKindaGenDigitalCert);
    }

    @Override // com.tencent.kinda.gen.KCrtService
    public String updateCurrentDeviceCertNoWithInfo(ITransmitKvData iTransmitKvData) {
        byte[] binary = iTransmitKvData.getBinary("UserCertInfo");
        ti6 ti6Var = new ti6();
        try {
            ti6Var.parseFrom(binary);
        } catch (Exception unused) {
            m2.e("KindaCrtServiceImpl", "userCertInfo parse failed", null);
        }
        if (ti6Var.f410792e == 0) {
            return "";
        }
        p1.c().getClass();
        m2.j("KindaCrtServiceImpl", "local crtNO: %s", p1.b());
        LinkedList linkedList = ti6Var.f410797m;
        m2.j("KindaCrtServiceImpl", "userCertInfo crt_list size: %d", Integer.valueOf(linkedList.size()));
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            us usVar = (us) linkedList.get(i16);
            if (usVar.f411923f != 0 && !x8.K0(usVar.f411924g)) {
                String[] strArrSplit = usVar.f411924g.split("_");
                for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                    String str = strArrSplit[i17];
                    if (x8.K0(str)) {
                        m2.e("KindaCrtServiceImpl", "crtNo.length == 0", null);
                    } else {
                        m2.j("KindaCrtServiceImpl", "svr crtNo at index %d is %s", Integer.valueOf(i17), str);
                        if (j.b().f(str)) {
                            m2.j("KindaCrtServiceImpl", "cert exists %s", str);
                            p1.c().getClass();
                            if (str.equals(p1.b())) {
                                m2.j("KindaCrtServiceImpl", "svr cert equals to local certNo %s", str);
                                return str;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        return "";
    }
}
