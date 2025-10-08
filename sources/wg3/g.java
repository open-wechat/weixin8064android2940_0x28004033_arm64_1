package wg3;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import xg3.d1;

/* loaded from: classes4.dex */
public class g implements com.tencent.mm.ipcinvoker.j, u0 {

    /* renamed from: d, reason: collision with root package name */
    public r f391898d;

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        this.f391898d = rVar;
        j1.d().a(12213, this);
        j1.d().g(new zg3.b());
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.GetUnreadMailCountTask", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        j1.d().s(12213, this);
        r rVar = this.f391898d;
        if (rVar != null) {
            rVar.a(new IPCInteger(((d1) ((zg3.b) n1Var).f444702d.f66621b.f66604a).f423423d));
        }
    }
}
