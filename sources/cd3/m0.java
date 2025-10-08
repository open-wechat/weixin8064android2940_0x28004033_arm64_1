package cd3;

import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.view.Display;
import com.tencent.mm.autogen.events.ReportScreenRecordInfoEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.er;
import wq4.xk4;

/* loaded from: classes11.dex */
public class m0 implements DisplayManager.DisplayListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f23095d;

    public m0(l0 l0Var) {
        this.f23095d = l0Var;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i16) {
        l0 l0Var = this.f23095d;
        try {
            Display display = l0Var.f23092e.getDisplay(i16);
            String str = "";
            String name = display != null ? display.getName() : "";
            if (TextUtils.isEmpty(name)) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (display != null) {
                try {
                    String str2 = (String) display.getClass().getMethod("getOwnerPackageName", new Class[0]).invoke(display, new Object[0]);
                    if (str2 != null) {
                        str = str2;
                    }
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SRD", th6, "[getDisplayOwnerPackage] error", new Object[0]);
                }
            }
            xk4 xk4Var = new xk4();
            xk4Var.f414426d = i16;
            xk4Var.f414427e = name;
            xk4Var.f414428f = jCurrentTimeMillis;
            xk4Var.f414429q2 = str;
            l0Var.f23091d.put(Integer.valueOf(i16), xk4Var);
            l0Var.i();
            ReportScreenRecordInfoEvent reportScreenRecordInfoEvent = new ReportScreenRecordInfoEvent();
            er erVar = reportScreenRecordInfoEvent.f52035g;
            erVar.f212736a = i16;
            erVar.f212738c = name;
            erVar.f212739d = jCurrentTimeMillis;
            erVar.f212737b = str;
            erVar.f212740e = 1;
            reportScreenRecordInfoEvent.e();
        } catch (Throwable th7) {
            m2.j("MicroMsg.SRD", th7.toString(), null);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i16) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i16) {
        l0 l0Var = this.f23095d;
        if (l0Var.f23091d.containsKey(Integer.valueOf(i16))) {
            l0Var.f23091d.remove(Integer.valueOf(i16));
            l0Var.i();
            ReportScreenRecordInfoEvent reportScreenRecordInfoEvent = new ReportScreenRecordInfoEvent();
            er erVar = reportScreenRecordInfoEvent.f52035g;
            erVar.f212736a = i16;
            erVar.f212738c = "";
            erVar.f212739d = System.currentTimeMillis() / 1000;
            erVar.f212740e = 2;
            reportScreenRecordInfoEvent.e();
        }
    }
}
