package fg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hg1.o0;

/* loaded from: classes14.dex */
public class w implements hg1.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f229037a;

    public w(x xVar) {
        this.f229037a = xVar;
    }

    public void a(boolean z16) {
        if (z16) {
            m2.j("MicroMsg.BackupPcServer", "onBackupPcServerNotify resendSceneMap finish", null);
            o0 o0Var = hg1.i.f261359r;
            if (o0Var != null) {
                o0Var.f261401b = 0;
                return;
            }
            return;
        }
        c0 c0Var = this.f229037a.f229038d;
        zf1.g gVarE = c.i().e();
        gVarE.getClass();
        boolean z17 = x8.f182599a;
        c0Var.g(gVarE.f444539a);
    }
}
