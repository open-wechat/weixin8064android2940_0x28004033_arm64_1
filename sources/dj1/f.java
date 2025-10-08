package dj1;

import android.os.Message;
import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;
import yv1.a1;
import yv1.p;

/* loaded from: classes10.dex */
public class f extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f211891a;

    public f(String str, n nVar) {
        super(str);
        this.f211891a = null;
        this.f211891a = new WeakReference(nVar);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        n nVar = (n) this.f211891a.get();
        if (nVar == null) {
            m2.s("MicroMsg.exdevice.BluetoothSDKManager", "null == BluetoothSdkManager", null);
        }
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "handleMessage Message.What = " + message.what, null);
        switch (message.what) {
            case 0:
                m mVar = (m) message.obj;
                ((p) nVar.f211907d).d(mVar.f211895a, mVar.f211896b);
                break;
            case 1:
                k kVar = (k) message.obj;
                o oVar = nVar.f211907d;
                long j16 = kVar.f211898a;
                ((p) oVar).getClass();
                m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "---onRecv--- sessionId = " + j16, null);
                Java2CExDevice.onBluetoothRecvDataV2(j16, kVar.f211899b);
                break;
            case 2:
                o oVar2 = nVar.f211907d;
                int i16 = message.arg1;
                p pVar = (p) oVar2;
                pVar.getClass();
                m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "---onScanFinished--- aBluetoothVersion =%d", Integer.valueOf(i16));
                Vector vector = pVar.f439948b;
                if (!vector.isEmpty()) {
                    Iterator it = vector.iterator();
                    while (it.hasNext()) {
                        a1 a1Var = (a1) it.next();
                        if (a1Var != null) {
                            a1Var.c(i16);
                        }
                    }
                    vector.clear();
                    break;
                } else {
                    m2.s("MicroMsg.exdevice.BluetoothSDKAdapter", "mScanCallbackList is empty", null);
                    break;
                }
            case 3:
                l lVar = (l) message.obj;
                o oVar3 = nVar.f211907d;
                String str = lVar.f211900a;
                String str2 = lVar.f211901b;
                int i17 = message.arg1;
                int i18 = lVar.f211902c;
                byte[] bArr = lVar.f211903d;
                Vector vector2 = ((p) oVar3).f439948b;
                if (!vector2.isEmpty()) {
                    Iterator it5 = vector2.iterator();
                    while (it5.hasNext()) {
                        ((a1) it5.next()).b(str, str2, i17, i18, bArr);
                    }
                    break;
                } else {
                    m2.s("MicroMsg.exdevice.BluetoothSDKAdapter", "mScanCallbackList is empty", null);
                    break;
                }
            case 4:
                i iVar = (i) message.obj;
                ((p) nVar.f211907d).c(iVar.f211895a, iVar.f211896b);
                break;
            case 5:
                j jVar = (j) message.obj;
                o oVar4 = nVar.f211907d;
                long j17 = jVar.f211897a;
                ((p) oVar4).getClass();
                Java2CExDevice.onBluetoothErrorV2(j17, 0);
                break;
            case 6:
                g gVar = (g) message.obj;
                o oVar5 = nVar.f211907d;
                long j18 = gVar.f211893b;
                long j19 = gVar.f211892a;
                long j26 = gVar.f211894c;
                p pVar2 = (p) oVar5;
                pVar2.getClass();
                m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "---onSessionCreate--- aSessionId = " + j18 + " aDeviceID = " + j19, null);
                HashMap map = pVar2.f439949c;
                nh5.a.g(null, map.containsKey(Long.valueOf(j19)));
                HashMap map2 = pVar2.f439950d;
                if (!map2.containsKey(Long.valueOf(j18))) {
                    map2.put(Long.valueOf(j18), (Integer) map.get(Long.valueOf(j19)));
                }
                Java2CExDevice.onBluetoothSessionCreatedV2(j19, j26, j18);
                break;
        }
    }
}
