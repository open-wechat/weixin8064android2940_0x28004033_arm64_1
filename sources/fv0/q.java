package fv0;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.wcdb.database.SQLiteException;
import ct4.f0;
import dv0.t1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nt0.kc;
import nt0.w1;
import r53.g3;
import r53.i3;
import rg0.j1;
import wk5.n0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lfv0/q;", "Lct4/f0;", "Lfv0/g;", "Lft4/b;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "plugin-messenger-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class q extends f0<g, ft4.b> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(ct4.z zVar, ft4.b bVar, Continuation continuation) {
        long jMa;
        i8 i8Var = ((g) bVar).f233770b;
        m2.j("MicroMsg.SendMsgPPC.SendMsgInsertStgPPC", "SendMsgInsertStgPPC: content.size=" + i8Var.j().length() + " , time=" + i8Var.getCreateTime() + " ,  pipeline:" + this.f206001a.hashCode(), null);
        try {
            jMa = ((u1) ((i3) j1.s(i3.class))).Ka().Ma(i8Var, true);
        } catch (SQLiteException e16) {
            ql3.f.INSTANCE.idkeyStat(111L, 255L, 1L, false);
            if (!n0.A(e16.toString(), "UNIQUE constraint failed", false, 2, null)) {
                throw e16;
            }
            m2.e("MicroMsg.SendMsgPPC.SendMsgInsertStgPPC", "fallback to insert", null);
            ((u1) ((i3) j1.s(i3.class))).Ka().Hb();
            jMa = ((u1) ((i3) j1.s(i3.class))).Ka().Ma(i8Var, true);
        } catch (IllegalStateException e17) {
            m2.n("MicroMsg.SendMsgPPC.SendMsgInsertStgPPC", e17, "", new Object[0]);
            jMa = 0;
        }
        if (jMa != -1) {
            g3 g3Var = (g3) bv4.n0.c(g3.class);
            Object objD = h().d("PPCKey_Params");
            kotlin.jvm.internal.o.d(objD);
            if (((dx2.e) g3Var).aa(((t1) objD).f216431b)) {
                g3 g3Var2 = (g3) bv4.n0.c(g3.class);
                Object objD2 = h().d("PPCKey_Params");
                kotlin.jvm.internal.o.d(objD2);
                String str = ((t1) objD2).f216431b;
                String strS = w1.s();
                Object objD3 = h().d("PPCKey_Params");
                kotlin.jvm.internal.o.d(objD3);
                String str2 = ((t1) objD3).f216433d;
                String strV0 = i8Var.V0();
                dx2.e eVar = (dx2.e) g3Var2;
                eVar.getClass();
                eVar.fa(str, strS, str2, jMa, kc.e(), strV0);
            }
        }
        nh5.a.g(null, jMa != -1);
        m2.j("MicroMsg.SendMsgPPC.SendMsgInsertStgPPC", "new msg inserted to db , local id = " + jMa, null);
        return new h(jMa);
    }
}
