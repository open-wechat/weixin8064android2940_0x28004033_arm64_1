package m44;

import com.tencent.mm.autogen.mmdata.rpt.TeenModeAuthStruct;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.Map;

/* loaded from: classes7.dex */
public class u1 implements d4 {

    /* renamed from: d */
    public int f302573d = 0;

    /* renamed from: e */
    public final /* synthetic */ long f302574e;

    /* renamed from: f */
    public final /* synthetic */ r3 f302575f;

    /* renamed from: g */
    public final /* synthetic */ boolean f302576g;

    /* renamed from: h */
    public final /* synthetic */ v1 f302577h;

    public u1(v1 v1Var, long j16, r3 r3Var, boolean z16) {
        this.f302577h = v1Var;
        this.f302574e = j16;
        this.f302575f = r3Var;
        this.f302576g = z16;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        Map mapC;
        int i16;
        v1 v1Var = this.f302577h;
        i8 i8VarCh = sn0.g0.ch(v1Var.f302586f.h1(), this.f302574e);
        if (i8VarCh.P0() <= 0 && (i16 = this.f302573d) < 10) {
            this.f302573d = i16 + 1;
            return true;
        }
        this.f302575f.dismiss();
        if (i8VarCh.P0() > 0) {
            v1Var.f302590j.Nf(v1Var.f302588h, v1Var.f302586f.h1(), nt0.w1.s(), i8VarCh.getCreateTime(), i8VarCh.P0(), i8VarCh.j(), i8VarCh.I0(), Boolean.FALSE);
        }
        v1Var.f302590j.getClass();
        com.tencent.mm.ui.widget.dialog.h hVar = v1Var.f302589i;
        if (hVar != null) {
            hVar.a(this.f302576g);
        }
        int i17 = v1Var.f302583c;
        if (i17 != 3 || (mapC = da.c(v1Var.f302585e, "content", null)) == null || mapC.get(".content") == null) {
            return false;
        }
        rn0.q qVarU = rn0.q.u((String) mapC.get(".content"));
        TeenModeAuthStruct teenModeAuthStruct = new TeenModeAuthStruct();
        teenModeAuthStruct.f58150d = 1L;
        teenModeAuthStruct.f58151e = 1L;
        teenModeAuthStruct.f58152f = i17;
        teenModeAuthStruct.f58153g = teenModeAuthStruct.b("requestID", i8VarCh.P0() + "", true);
        teenModeAuthStruct.f58154h = teenModeAuthStruct.b("requestResource", qVarU.f347439j, true);
        teenModeAuthStruct.k();
        return false;
    }
}
