package fg1;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class e implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f228996d;

    public e(d dVar) {
        this.f228996d = dVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        d dVar = this.f228996d;
        if (dVar.f228979h) {
            return true;
        }
        m2.e("MicroMsg.BackupPcProcessMgr", "tryConnect overtime failed.", null);
        e4 e4Var = dVar.f228982k;
        if (e4Var != null) {
            e4Var.d();
        }
        d.a(dVar);
        rg1.d.a("Status", 3);
        return true;
    }
}
