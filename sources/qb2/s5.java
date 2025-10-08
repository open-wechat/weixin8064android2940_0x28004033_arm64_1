package qb2;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.al2;
import wq4.jp1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class s5 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ jp1 f334898a;

    /* renamed from: b */
    public final /* synthetic */ FinderObject f334899b;

    /* renamed from: c */
    public final /* synthetic */ Context f334900c;

    /* renamed from: d */
    public final /* synthetic */ al2 f334901d;

    public s5(jp1 jp1Var, FinderObject finderObject, Context context, al2 al2Var) {
        this.f334898a = jp1Var;
        this.f334899b = finderObject;
        this.f334900c = context;
        this.f334901d = al2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        jp1 jp1Var = this.f334898a;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "[reportJoinLiveOnFeedFlow] success, liveid = " + jp1Var.getLong(0), null);
            long j16 = x5.f335111j;
            jp1 jp1Var2 = (jp1) ((v61) fVar.f66523d).getCustom(3);
            if (j16 != (jp1Var2 != null ? jp1Var2.getLong(0) : -1L)) {
                StringBuilder sb6 = new StringBuilder("[jonLiveInternal]\uff0c return \u3002enterLiveId = ");
                sb6.append(x5.f335111j);
                sb6.append(", joinLiveId = ");
                jp1 jp1Var3 = (jp1) ((v61) fVar.f66523d).getCustom(3);
                sb6.append(jp1Var3 != null ? jp1Var3.getLong(0) : -1L);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", sb6.toString(), null);
                x5 x5Var = x5.f335102a;
                x5.f335108g = null;
                x5.f335109h = null;
                x5.f335107f = 0L;
                x5.f335111j = 0L;
                x5.f335110i = null;
            } else {
                jp1 jp1Var4 = (jp1) ((v61) fVar.f66523d).getCustom(3);
                x5.f335107f = jp1Var4 != null ? jp1Var4.getLong(0) : -1L;
                FinderObject finderObject = this.f334899b;
                x5.f335108g = finderObject;
                x5 x5Var2 = x5.f335102a;
                Context context = this.f334900c;
                com.tencent.mm.protobuf.f resp = fVar.f66523d;
                kotlin.jvm.internal.o.f(resp, "resp");
                x5Var2.b(context, finderObject, (v61) resp, this.f334901d, 0L, false, null);
                x5Var2.d((v61) fVar.f66523d, this.f334899b);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "[reportJoinLiveOnFeedFlow] failed, liveid = " + jp1Var.getLong(0) + ", errCode = " + i17, null);
        }
        return oh5.f0.f319900a;
    }
}
