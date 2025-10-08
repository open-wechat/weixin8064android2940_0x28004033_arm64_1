package nm3;

import android.bluetooth.BluetoothSocket;
import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.wechat.rtos.WeChatApi;
import gl.d4;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import om3.r;
import om3.s;
import ph5.v;
import sm3.w;
import sm3.x;

/* loaded from: classes10.dex */
public final class c extends q3 {

    /* renamed from: a */
    public final WeakReference f312741a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d channel) {
        super("MicroMsg.Rtos.RtosBCChannel");
        o.g(channel, "channel");
        this.f312741a = new WeakReference(channel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        f fVar;
        k kVar;
        x xVar;
        a aVar;
        a aVar2;
        o.g(msg, "msg");
        d dVar = (d) this.f312741a.get();
        if (dVar != null) {
            BluetoothSocket bluetoothSocket = null;
            m2.j("MicroMsg.Rtos.RtosBCChannel", "handleMessage " + msg.what, null);
            switch (msg.what) {
                case 1:
                    if (!dVar.f312750i) {
                        m2.s("MicroMsg.Rtos.RtosBCChannel", "not connecting,ignore cancel", null);
                        return;
                    }
                    j jVar = dVar.f312744c;
                    if (jVar == null || (fVar = jVar.f312771b) == null) {
                        return;
                    }
                    try {
                        try {
                            try {
                                m2.j("MicroMsg.Rtos.RtosBluetoothThreads", "cancel connect", null);
                                BluetoothSocket bluetoothSocket2 = fVar.f312756c;
                                if (bluetoothSocket2 != null) {
                                    bluetoothSocket2.close();
                                }
                            } catch (NullPointerException e16) {
                                m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "Close socket null!!! (" + e16 + ')', null);
                            }
                        } catch (IOException e17) {
                            m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "socket close failed (%s)", e17.toString());
                        }
                        return;
                    } finally {
                        fVar.f312756c = null;
                    }
                case 2:
                    if (dVar.f312745d.length() > 0) {
                        dVar.d();
                        return;
                    }
                    return;
                case 3:
                    k kVar2 = dVar.f312746e;
                    if (kVar2 != null) {
                        m2.j("MicroMsg.Rtos.RtosWatchService", "onIsDeviceBonded ...false", null);
                        m2.s("MicroMsg.Rtos.RtosWatchService", "bt is unbond! clear and close everything", null);
                        x xVar2 = ((w) kVar2).f357530a;
                        WeChatApi weChatApi = xVar2.f357534b;
                        if (weChatApi != null) {
                            weChatApi.logout();
                        }
                        d0.f(z9.f182649a, new IPCVoid(), r.class);
                        xVar2.a();
                        return;
                    }
                    return;
                case 4:
                    byte[] bArr = (byte[]) msg.obj;
                    if (bArr == null || (kVar = dVar.f312746e) == null) {
                        return;
                    }
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    v.h(bArr, bArr2, 0, 0, length);
                    x xVar3 = ((w) kVar).f357530a;
                    a aVar3 = xVar3.f357533a;
                    if (aVar3 != null) {
                        long j16 = ((d) aVar3).f312747f;
                        WeChatApi weChatApi2 = xVar3.f357534b;
                        if (weChatApi2 != null) {
                            weChatApi2.notifyChannelData(j16, bArr2);
                            return;
                        }
                        return;
                    }
                    return;
                case 5:
                    k kVar3 = dVar.f312746e;
                    if (kVar3 == null || (aVar = (xVar = ((w) kVar3).f357530a).f357533a) == null) {
                        return;
                    }
                    long j17 = ((d) aVar).f312747f;
                    WeChatApi weChatApi3 = xVar.f357534b;
                    if (weChatApi3 != null) {
                        weChatApi3.notifyNewChannelConnected(j17, 512);
                        return;
                    }
                    return;
                case 6:
                    k kVar4 = dVar.f312746e;
                    if (kVar4 != null) {
                        x xVar4 = ((w) kVar4).f357530a;
                        a aVar4 = xVar4.f357533a;
                        if (aVar4 != null) {
                            long j18 = ((d) aVar4).f312747f;
                            WeChatApi weChatApi4 = xVar4.f357534b;
                            if (weChatApi4 != null) {
                                weChatApi4.notifyChannelDisconnected(j18);
                            }
                        }
                        xVar4.f357537e = false;
                        return;
                    }
                    return;
                case 7:
                    k kVar5 = dVar.f312746e;
                    if (kVar5 != null) {
                        w wVar = (w) kVar5;
                        m2.j("MicroMsg.Rtos.RtosWatchService", "onBluetoothOn", null);
                        Bundle bundle = (Bundle) d0.f(z9.f182649a, new IPCVoid(), s.class);
                        String string = bundle != null ? bundle.getString(TPDownloadProxyEnum.USER_MAC, "") : null;
                        String string2 = bundle != null ? bundle.getString(d4.COL_USERNAME, "") : null;
                        m2.j("MicroMsg.Rtos.RtosWatchService", "onBluetoothOn storeMac:" + string + ", storeUsername:" + string2, null);
                        if ((string == null || string.length() == 0) == true) {
                            return;
                        }
                        x xVar5 = wVar.f357530a;
                        a aVar5 = xVar5.f357533a;
                        String strC = aVar5 != null ? ((d) aVar5).c(string) : null;
                        a aVar6 = xVar5.f357533a;
                        if (aVar6 != null) {
                            o.d(strC);
                            ((d) aVar6).f(strC);
                        }
                        a aVar7 = xVar5.f357533a;
                        if ((aVar7 != null && ((d) aVar7).g()) != false && (aVar2 = xVar5.f357533a) != null) {
                            ((d) aVar2).d();
                        }
                        if (string2 != null) {
                            if ((string2.length() == 0) == false) {
                                z = false;
                            }
                        }
                        xVar5.f357542j = z;
                        return;
                    }
                    return;
                case 8:
                    if (dVar.f312746e != null) {
                        m2.j("MicroMsg.Rtos.RtosWatchService", "onBluetoothOff", null);
                    }
                    j jVar2 = dVar.f312744c;
                    if (jVar2 != null) {
                        jVar2.a();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }
}
