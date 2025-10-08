package la4;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import rd5.t0;

/* loaded from: classes9.dex */
public class f extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f297026a;

    public f(o oVar) {
        this.f297026a = oVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == this.f297026a.f297037d) {
            m2.j("MicroMsg.Updater.PluginUpdater", "do checkRealDoMMdiffUpdatePatchVersion", null);
            o oVar = this.f297026a;
            boolean z16 = message.arg1 == 1;
            boolean z17 = message.arg2 == 1;
            oVar.getClass();
            ((t0) t0.f344539d).g(new k(oVar, z17, z16));
        }
    }
}
