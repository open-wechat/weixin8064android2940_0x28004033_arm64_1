package bg1;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class m implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f15461d;

    public m(e eVar) {
        this.f15461d = eVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        if (e.Y) {
            return true;
        }
        m2.e("MicroMsg.BackupMoveRecoverServer", "try connect overtime failed.", null);
        e eVar = this.f15461d;
        e4 e4Var = eVar.N;
        if (e4Var != null) {
            e4Var.d();
        }
        eVar.m();
        return true;
    }
}
