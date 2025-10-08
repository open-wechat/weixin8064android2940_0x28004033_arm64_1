package ng1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;

/* loaded from: classes14.dex */
public class o implements u0 {

    /* renamed from: d */
    public final /* synthetic */ Runnable f311115d;

    /* renamed from: e */
    public final /* synthetic */ Runnable f311116e;

    /* renamed from: f */
    public final /* synthetic */ u f311117f;

    public o(u uVar, Runnable runnable, Runnable runnable2) {
        this.f311117f = uVar;
        this.f311115d = runnable;
        this.f311116e = runnable2;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        u uVar = this.f311117f;
        if (n1Var != uVar.f311124m) {
            m2.s("MicroMsg.BakPcProcessMgr", "last canceded scene", null);
            return;
        }
        if (i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.BakPcProcessMgr", "getPcPwd OK", null);
            a.h().f444538f = ((og1.e) n1Var).f319476g;
            this.f311115d.run();
        } else {
            uVar.b(10010, new String("getPcPwd Fail"));
            m2.j("MicroMsg.BakPcProcessMgr", "getPcPwd Fail", null);
            this.f311116e.run();
        }
        n8.e().s(596, this);
    }
}
