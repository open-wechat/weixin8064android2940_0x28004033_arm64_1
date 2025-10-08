package x61;

import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class w extends PhoneStateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f420993a;

    public w(x xVar) {
        this.f420993a = xVar;
    }

    @Override // android.telephony.PhoneStateListener
    public void onSignalStrengthsChanged(SignalStrength signalStrength) {
        int iC;
        super.onSignalStrengthsChanged(signalStrength);
        z zVar = this.f420993a.f420999d;
        if (!zVar.f421009g.getAndSet(true)) {
            try {
                zVar.f421010h = SignalStrength.class.getMethod("getDbm", new Class[0]);
            } catch (Exception e16) {
                m2.s("MicroMsg.JsApiGetNetworkType", "getGetDbmMethod, reflect getDbm fail since " + e16, null);
                zVar.f421010h = null;
            }
        }
        Method method = zVar.f421010h;
        if (method == null) {
            iC = zVar.C(signalStrength);
        } else {
            try {
                iC = ((Integer) method.invoke(signalStrength, new Object[0])).intValue();
            } catch (Exception e17) {
                m2.s("MicroMsg.JsApiGetNetworkType", "getDbm, reflect getDbm fail since " + e17, null);
                iC = zVar.C(signalStrength);
            }
        }
        m2.j("MicroMsg.JsApiGetNetworkType", "onSignalStrengthsChanged, dbm: " + iC, null);
        this.f420993a.f420999d.f421011i = iC;
        synchronized (this.f420993a) {
            x xVar = this.f420993a;
            if (!xVar.f420997b) {
                xVar.f420997b = true;
                List list = xVar.f420998c;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((v) it.next()).a(iC);
                    }
                    this.f420993a.f420998c.clear();
                    this.f420993a.f420998c = null;
                }
            }
        }
    }
}
