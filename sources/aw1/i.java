package aw1;

import com.tencent.mm.plugin.exdevice.model.o3;
import com.tencent.mm.sdk.platformtools.m2;
import yv1.h1;
import yv1.n0;
import yv1.w;

/* loaded from: classes10.dex */
public class i extends o3 {

    /* renamed from: d, reason: collision with root package name */
    public final mv1.h f10060d;

    public i(int i16) {
        this.f10060d = new mv1.h(i16);
    }

    @Override // com.tencent.mm.plugin.exdevice.model.o3
    public boolean a(n0 n0Var, d dVar) {
        w wVarA = h1.a();
        mv1.h hVar = this.f10060d;
        if (wVarA.g(hVar.f307296a)) {
            return new a(hVar, dVar).b(n0Var);
        }
        m2.s("MicroMsg.exdevice.MMSwitchBackGroudTaskExcuter", "push switch backgroud event to device before it do auth, device id = %d", Long.valueOf(hVar.f307296a));
        return true;
    }
}
