package b94;

import gf5.sz;
import vj.v9;

/* loaded from: classes2.dex */
public final class n4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public static final n4 f13481a = new n4();

    @Override // a65.a
    public Object call(Object obj) {
        sz szVar;
        v9 v9Var;
        byte[] bArr;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null || (v9Var = (v9) fVar.f66523d) == null || (bArr = v9Var.f383318d) == null) {
            szVar = null;
        } else {
            szVar = new sz();
            szVar.parseFrom(bArr);
        }
        StringBuilder sb6 = new StringBuilder("did like item:");
        sb6.append(szVar != null ? szVar.f244439g[4] ? szVar.f244438f : "" : null);
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
