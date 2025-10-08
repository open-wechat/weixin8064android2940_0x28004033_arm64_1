package mo3;

import android.os.PowerManager;
import android.os.Process;
import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import nt0.kc;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f306076d;

    /* renamed from: e */
    public final /* synthetic */ PowerManager f306077e;

    public f(h hVar, PowerManager powerManager) {
        this.f306076d = hVar;
        this.f306077e = powerManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jC = kc.c();
        int iMyPid = Process.myPid();
        boolean zIsBackground = ProcessDeepBackgroundOwner.INSTANCE.isBackground();
        boolean zIsForeground = AppUIForegroundOwner.INSTANCE.isForeground();
        boolean zS = w4.s(a3.f181960a);
        boolean zIsInteractive = this.f306077e.isInteractive();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(jC);
        sb6.append(';');
        sb6.append(iMyPid);
        sb6.append(';');
        sb6.append(zIsBackground ? 1 : 0);
        sb6.append(';');
        sb6.append(zIsForeground ? 1 : 0);
        sb6.append(';');
        sb6.append(zS ? 1 : 0);
        sb6.append(';');
        sb6.append(zIsInteractive ? 1 : 0);
        String string = sb6.toString();
        h hVar = this.f306076d;
        hVar.Fa().x("lastTickIndex", hVar.f306081o);
        hVar.Fa().A("index_" + hVar.f306081o, string);
        m2.j("MicroMsg.ProcessStatusFeatureService", "tick index_" + hVar.f306081o + ' ' + string, null);
        int i16 = hVar.f306081o + 1;
        hVar.f306081o = i16;
        if (i16 > 30) {
            hVar.f306081o = 0;
        }
    }
}
