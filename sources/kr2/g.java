package kr2;

import aw0.t2;
import com.tencent.mm.flutter.plugin.proto.n0;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import di5.p;
import gb0.e1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.q84;

/* loaded from: classes4.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f293754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f293755e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.f293754d = hVar;
        this.f293755e = bArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f293754d, this.f293755e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strD;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            n0 n0Var = new n0();
            n0Var.parseFrom(this.f293755e);
            String str = n0Var.f64062i;
            SnsInfo snsInfoJ1 = l4.ic().J1(str);
            o.d(snsInfoJ1);
            q84 q84Var = (q84) snsInfoJ1.getTimeLine().ContentObj.f408750h.getFirst();
            boolean zV = w6.v(d7.n(q84Var.f408099d));
            String strP = d7.p(q84Var);
            t2 t2VarK = d7.k(str, q84Var.f408099d, q84Var.Y);
            if (t2VarK == null) {
                d7.u(str, q84Var.f408099d, 30, q84Var.Y);
            } else {
                d7.y(t2VarK, q84Var.f408099d, 30);
            }
            this.f293754d.getClass();
            Object[] objArr = new Object[2];
            objArr[0] = strP;
            objArr[1] = Boolean.valueOf(zV);
            m2.j("MicroMsg.SnsCdnTaskFactory", "prepare stream download sns video %s mkDir %b", objArr);
            String strG = (t2VarK == null || (strD = t2VarK.d()) == null) ? d7.g(str, q84Var) : strD;
            com.tencent.mm.storage.w6 w6VarC = com.tencent.mm.storage.w6.c();
            w6VarC.f183871b = snsInfoJ1.getCreateTime();
            ((e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
            return aw0.m2.ga().i(w6VarC, q84Var.f408102g, strP, strG, 1, false, q84Var.f408099d, q84Var.D, q84Var.E, q84Var.U, q84Var);
        } catch (Exception unused) {
            return null;
        }
    }
}
