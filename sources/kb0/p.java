package kb0;

import android.content.Context;
import bv4.w;
import com.tencent.mm.plugin.voip.model.i2;
import com.tencent.mm.sdk.platformtools.m2;
import vd4.p1;
import yc4.v;

@cv4.b
/* loaded from: classes13.dex */
public class p extends w implements lb0.m {
    public void aa() {
        i2 i2VarFa = v.fa();
        i2VarFa.getClass();
        m2.j("MicroMsg.Voip.VoipService", "onForegroundServiceStart", null);
        p1 p1Var = i2VarFa.E;
        if (p1Var == null || !i2VarFa.f166591r) {
            return;
        }
        if (!p1Var.f381088b && !p1Var.f381104r) {
            m2.j("MicroMsg.VoIPRenderMgr", "onCameraAllowLaunch succ ", null);
            p1Var.f381088b = true;
            p1Var.m();
        } else {
            m2.j("MicroMsg.VoIPRenderMgr", "onCameraAllowLaunch failed " + p1Var.f381088b + " and " + p1Var.f381104r + ' ', null);
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
    }
}
