package aw1;

import com.tencent.mm.plugin.exdevice.model.o3;
import com.tencent.mm.sdk.platformtools.m2;
import yv1.h1;
import yv1.n0;
import yv1.w;

/* loaded from: classes10.dex */
public class j extends o3 {

    /* renamed from: d, reason: collision with root package name */
    public final mv1.i f10061d;

    public j(int i16, int i17, long j16) {
        this.f10061d = new mv1.i(i16, i17, j16);
    }

    @Override // com.tencent.mm.plugin.exdevice.model.o3
    public boolean a(n0 n0Var, d dVar) {
        w wVarA = h1.a();
        mv1.i iVar = this.f10061d;
        if (wVarA.g(iVar.f307296a)) {
            return new b(iVar, dVar).b(n0Var);
        }
        m2.s("MicroMsg.exdevice.MMSwitchViewPushTaskExcuter", "push switchview event to device before it do auth, device id = %d", Long.valueOf(iVar.f307296a));
        return true;
    }
}
