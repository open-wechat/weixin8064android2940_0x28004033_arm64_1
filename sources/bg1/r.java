package bg1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class r implements uh1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f15466a;

    public r(e eVar) {
        this.f15466a = eVar;
    }

    @Override // uh1.a
    public void a(String str, String str2) {
        e eVar = this.f15466a;
        m2.j("MicroMsg.BackupMoveRecoverServer", "setConnectListener ip:%s, port:%d, tryCount:", str, Integer.valueOf(eVar.M), Integer.valueOf(e.Z));
        if (str == null) {
            eVar.l(eVar.L, eVar.M);
        } else {
            e.Z--;
            eVar.l(str, eVar.M);
        }
    }
}
