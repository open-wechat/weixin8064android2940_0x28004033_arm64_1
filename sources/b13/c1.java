package b13;

import com.tencent.mm.plugin.location.ui.VolumeMeter;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ VolumeMeter f10985d;

    public c1(VolumeMeter volumeMeter) {
        this.f10985d = volumeMeter;
    }

    @Override // java.lang.Runnable
    public void run() {
        VolumeMeter volumeMeter = this.f10985d;
        volumeMeter.f136004e = true;
        volumeMeter.f136003d = false;
        q3 q3Var = volumeMeter.f136010n;
        if (q3Var != null) {
            q3Var.getSerial().f220771b.g();
            volumeMeter.f136010n = null;
        }
    }
}
