package jw1;

import android.os.Process;
import com.tencent.mm.autogen.events.KillSelfEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import nl.g0;
import ph5.b0;

/* loaded from: classes6.dex */
public class d implements ie0.b {
    @Override // ie0.b
    public void a(String str, String str2, String str3, String str4, String str5, Object obj, Object obj2) {
        KillSelfEvent killSelfEvent = new KillSelfEvent();
        killSelfEvent.f51800g.f212607a = 1;
        killSelfEvent.e();
    }

    @Override // ie0.b
    public void b(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        m2.s("MicroMsg.KillselfMonitor", "on kill proc: " + str4 + ", args=" + Arrays.toString(objArr), null);
        if (str4.equals("exit")) {
            g0.f312543a.d(b0.c(Integer.valueOf(Process.myPid())));
        }
        if (str4.equals("killProcess") && objArr != null && objArr.length >= 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof Integer) {
                g0.f312543a.d(b0.c(Integer.valueOf(((Integer) obj2).intValue())));
            }
        }
        KillSelfEvent killSelfEvent = new KillSelfEvent();
        killSelfEvent.f51800g.f212607a = 0;
        killSelfEvent.e();
    }
}
