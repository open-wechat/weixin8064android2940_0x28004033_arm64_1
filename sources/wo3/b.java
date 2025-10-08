package wo3;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import gl.t9;
import qo3.q;
import wq4.s30;

/* loaded from: classes6.dex */
public final class b implements q {

    /* renamed from: a */
    public final /* synthetic */ int f394111a;

    public b(int i16) {
        this.f394111a = i16;
    }

    @Override // qo3.q
    public void a(int i16, boolean z16, t9 t9Var, com.tencent.mm.protobuf.f fVar) {
        s30 s30Var = (s30) fVar;
        m2.j("MicroMsg.RecoveryHelper", "getWithoutClear " + s30Var, null);
        v.T(500L, new a(this.f394111a, s30Var));
    }
}
