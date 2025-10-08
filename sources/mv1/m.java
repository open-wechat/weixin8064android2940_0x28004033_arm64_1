package mv1;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.plugin.exdevice.model.p2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import rg0.j1;
import wq4.mm5;
import yv1.h1;

/* loaded from: classes10.dex */
public class m extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f307303a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s sVar, Looper looper) {
        super(looper);
        this.f307303a = sVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        m2.j("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "handleMessage msg.what = %d", Integer.valueOf(message.what));
        int i16 = message.what;
        s sVar = this.f307303a;
        if (i16 == 0) {
            long jLongValue = ((Long) message.obj).longValue();
            q qVar = (q) sVar.f307317d.get(Long.valueOf(jLongValue));
            if (qVar == null) {
                m2.s("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "Cannot find SendDataToManufacturerCmdContext in the map by SessionId(%d), or response has been send", Long.valueOf(jLongValue));
                return;
            }
            nh5.a.d(null, qVar.f307312a);
            qVar.f307312a.e(-1, "", null);
            nh5.a.d(null, qVar.f307312a);
            h1.c().b(new aw1.h(qVar.f307312a));
            sVar.f307317d.remove(Long.valueOf(jLongValue));
            return;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 3) {
                    m2.f("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "unknown message type = %d", Integer.valueOf(i16));
                    return;
                }
                o oVar = (o) message.obj;
                q qVar2 = (q) sVar.f307317d.get(Long.valueOf(oVar.f307308a));
                if (qVar2 == null) {
                    m2.s("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "Cannot find SendDataToManufacturerCmdContext in the map by SessionId = %d", Long.valueOf(oVar.f307308a));
                    return;
                }
                qVar2.f307312a.e(0, "", oVar.f307309b);
                nh5.a.d(null, qVar2.f307312a);
                h1.c().b(new aw1.h(qVar2.f307312a));
                q3 q3Var = sVar.f307318e;
                nh5.a.d(null, qVar2.f307313b);
                q3Var.removeCallbacks(qVar2.f307313b);
                sVar.f307317d.remove(Long.valueOf(oVar.f307308a));
                return;
            }
            n nVar = (n) message.obj;
            if (nVar.f307305b == 0 && nVar.f307304a == 0) {
                return;
            }
            com.tencent.mm.modelbase.o oVar2 = ((p2) nVar.f307307d).f93497d;
            nh5.a.d(null, oVar2);
            long j16 = ((mm5) oVar2.f66620a.f66594a).f405030e.f414453d;
            q qVar3 = (q) sVar.f307317d.get(Long.valueOf(j16));
            if (qVar3 == null) {
                m2.e("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "Cannot find SendDataToManufacturerCmdContext in the map by SessionId = %d", Long.valueOf(j16));
                return;
            }
            nh5.a.d(null, qVar3.f307312a);
            qVar3.f307312a.e(nVar.f307304a == -417 ? -5 : -1, nVar.f307306c, null);
            nh5.a.d(null, qVar3.f307312a);
            h1.c().b(new aw1.h(qVar3.f307312a));
            q3 q3Var2 = sVar.f307318e;
            nh5.a.d(null, qVar3.f307313b);
            q3Var2.removeCallbacks(qVar3.f307313b);
            sVar.f307317d.remove(Long.valueOf(j16));
            return;
        }
        g gVar = (g) message.obj;
        if (!h1.a().g(gVar.f307296a)) {
            m2.e("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "This device send other cmd before do auth, device id = %d", Long.valueOf(gVar.f307296a));
            gVar.e(-2, "", new byte[0]);
            h1.c().b(new aw1.h(gVar));
            return;
        }
        int i17 = message.arg1;
        if (-5 == i17 || -3 == i17 || -4 == i17) {
            m2.e("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "Error Code = %d, reply errorcode to device and close channel", Integer.valueOf(i17));
            gVar.e(-1, "", new byte[0]);
            h1.c().b(new aw1.h(gVar));
            return;
        }
        zv1.b bVarG1 = l3.ya().g1(gVar.f307296a + "");
        if (bVarG1 == null) {
            m2.e("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "SubCoreExDevice.getHardDeviceInfoStorage().getByDeviceId Failed!!!", null);
            return;
        }
        if (System.currentTimeMillis() / 1000 < bVarG1.f248195v) {
            m2.e("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "device has been blocked", null);
            gVar.e(-5, "Device Is Block", null);
            h1.c().b(new aw1.h(gVar));
            return;
        }
        long jA = r.a();
        sv1.k kVar = (sv1.k) gVar.f307300e;
        if (kVar == null) {
            m2.e("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "SendDataToManufacturerSvr Request parse failed!!!, Tell device before stop this task", null);
            gVar.e(-4, "Decode failed", null);
            h1.c().b(new aw1.h(gVar));
            return;
        }
        Integer num = (Integer) sVar.f307319f.get(bVarG1.field_deviceID);
        if (num == null) {
            num = 0;
        }
        m2.j("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "SendDataDirection = %s", num);
        int iIntValue = num.intValue();
        HashMap map = sVar.f307317d;
        q3 q3Var3 = sVar.f307318e;
        if (iIntValue == 0) {
            if (kVar.f359344f == 10001) {
                l3.ga().p(bVarG1.field_deviceID, bVarG1.field_brandName, kVar.f359343e.g());
                return;
            }
            j1.n().f345592b.g(new p2(gVar.f307296a, bVarG1.field_deviceType, bVarG1.field_deviceID, jA, System.currentTimeMillis(), kVar.f359343e.g(), kVar.f359344f));
            p pVar = new p(sVar, jA);
            q3Var3.postDelayed(pVar, 30000L);
            q qVar4 = new q(null);
            nh5.a.d(null, gVar);
            qVar4.f307312a = gVar;
            nh5.a.d(null, pVar);
            qVar4.f307313b = pVar;
            map.put(Long.valueOf(jA), qVar4);
            return;
        }
        if ((1 & num.intValue()) != 0) {
            l3.ga().p(bVarG1.field_deviceID, bVarG1.field_brandName, kVar.f359343e.g());
        }
        if ((num.intValue() & 2) != 0) {
            j1.n().f345592b.g(new p2(gVar.f307296a, bVarG1.field_deviceType, bVarG1.field_deviceID, jA, System.currentTimeMillis(), kVar.f359343e.g(), kVar.f359344f));
            p pVar2 = new p(sVar, jA);
            q3Var3.postDelayed(pVar2, 30000L);
            q qVar5 = new q(null);
            nh5.a.d(null, gVar);
            qVar5.f307312a = gVar;
            nh5.a.d(null, pVar2);
            qVar5.f307313b = pVar2;
            map.put(Long.valueOf(jA), qVar5);
        }
    }
}
