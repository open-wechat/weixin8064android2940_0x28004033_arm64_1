package ii3;

import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.k2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import org.json.JSONObject;
import wq4.bm6;
import wq4.la;

/* loaded from: classes12.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f270428d;

    /* renamed from: e */
    public final /* synthetic */ z0 f270429e;

    /* renamed from: f */
    public final /* synthetic */ boolean f270430f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(z0 z0Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f270429e = z0Var;
        this.f270430f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f270429e, this.f270430f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        q2 q2Var;
        byte[] bArrC;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f270428d;
        z0 z0Var = this.f270429e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var2 = z0Var.F;
            if ((q2Var2 != null && q2Var2.a()) && (q2Var = z0Var.F) != null) {
                this.f270428d = 1;
                if (((b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        m2.j(z0Var.f270321e, "getMusicListResultCgi: classifyResultDatas.size=" + ((ArrayList) z0Var.E).size(), null);
        b1 b1Var = z0Var.C;
        List<bm6> list = z0Var.E;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (bm6 bm6Var : list) {
            la laVar = new la();
            if (bm6Var == null || (bArrC = ah0.v.C(bm6Var)) == null) {
                bArrC = new byte[0];
            }
            laVar.f403884e = new com.tencent.mm.protobuf.g(bArrC, 0, bArrC.length);
            arrayList.add(laVar);
        }
        LinkedList linkedList = new LinkedList(arrayList);
        boolean z16 = this.f270430f;
        if (z16) {
            b1Var.f270306f = null;
        } else {
            b1Var.getClass();
        }
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        FinderFeedReportObject finderFeedReportObject = k2.f230403b;
        int enterScene = finderFeedReportObject != null ? finderFeedReportObject.getEnterScene() : 0;
        StringBuilder sb6 = new StringBuilder("GetListenVideoBgmList: type:");
        sb6.append(b1Var.f270304d);
        sb6.append(" loadFirstPage:");
        sb6.append(z16);
        sb6.append(", enterScene:");
        sb6.append(enterScene);
        sb6.append(" templateId:");
        sb6.append(b1Var.f270307g);
        sb6.append(" cgiSessionBuffer:");
        sb6.append(b1Var.f270306f != null);
        sb6.append(" idList:");
        sb6.append((Object) null);
        m2.j("MicroMsg.NewLifeGetListenVideoBgmListHelper", sb6.toString(), null);
        JSONObject jSONObject = new JSONObject();
        try {
            Result.Companion companion = Result.INSTANCE;
            jSONObject.put("enter_scene", enterScene);
            Result.m311constructorimpl(jSONObject.put("template_id", b1Var.f270307g));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        ma5.g gVarJ = new tj3.a(b1Var.f270304d, b1Var.f270302b, b1Var.f270306f, b1Var.f270303c, null, linkedList, null, jSONObject.toString(), null, 272, null).j();
        if (gVarJ != null) {
            gVarJ.m(b1Var.f270301a);
            gVarJ.s(new a1(b1Var, z16));
        }
        return oh5.f0.f319900a;
    }
}
