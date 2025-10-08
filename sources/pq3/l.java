package pq3;

import com.tencent.mm.plugin.sns.model.n6;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.mx5;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f329995d;

    /* renamed from: e */
    public final /* synthetic */ int f329996e;

    /* renamed from: f */
    public final /* synthetic */ long f329997f;

    /* renamed from: g */
    public final /* synthetic */ String f329998g;

    /* renamed from: h */
    public final /* synthetic */ SnsInfo f329999h;

    /* renamed from: i */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f330000i;

    /* renamed from: m */
    public final /* synthetic */ p f330001m;

    /* renamed from: n */
    public final /* synthetic */ int f330002n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(int i16, long j16, String str, SnsInfo snsInfo, com.tencent.mm.ui.widget.dialog.r3 r3Var, p pVar, int i17, Continuation continuation) {
        super(2, continuation);
        this.f329996e = i16;
        this.f329997f = j16;
        this.f329998g = str;
        this.f329999h = snsInfo;
        this.f330000i = r3Var;
        this.f330001m = pVar;
        this.f330002n = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
        l lVar = new l(this.f329996e, this.f329997f, this.f329998g, this.f329999h, this.f330000i, this.f330001m, this.f330002n, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
        Object objInvokeSuspend = ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        SnsInfo snsInfo = this.f329999h;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f329995d;
        int i17 = this.f329996e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n6 n6Var = n6.f154757a;
            this.f329995d = 1;
            objA = n6Var.a(i17, this.f329997f, this);
            if (objA == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2 && i16 != 3) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
                oh5.f0 f0Var = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        mx5 mx5Var = (mx5) objA;
        String str = this.f329998g;
        if (mx5Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommentDetailStarHelper", "change star success " + str + ", " + i17, null);
            try {
                com.tencent.mm.protobuf.f from = new SnsObject().parseFrom(snsInfo.field_attrBuf);
                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SnsObject");
                SnsObject snsObject = (SnsObject) from;
                snsObject.InTopList = i17 == 1 ? 1 : 0;
                snsInfo.field_attrBuf = snsObject.toByteArray();
            } catch (IOException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommentDetailStarHelper", "parse obj error", null);
            }
            com.tencent.mm.plugin.sns.storage.g1.d(snsInfo.getSnsId(), snsInfo);
            cy3.e eVar = cy3.e.f206849a;
            if (i17 == 1) {
                cy3.e.i(eVar, snsInfo, false, 2, null);
            } else {
                String field_userName = snsInfo.field_userName;
                kotlin.jvm.internal.o.f(field_userName, "field_userName");
                cy3.e.b(eVar, field_userName, snsInfo.field_snsId, false, 4, null);
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            j jVar = new j(this.f330000i, this.f329996e, this.f330001m, this.f330002n, this.f329999h, null);
            this.f329995d = 2;
            if (kotlinx.coroutines.l.g(f3Var, jVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
                return aVar;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommentDetailStarHelper", "change star error " + str + ", " + i17, null);
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
            k kVar = new k(this.f330000i, this.f330001m, null);
            this.f329995d = 3;
            if (kotlinx.coroutines.l.g(f3Var2, kVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
                return aVar;
            }
        }
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doChangeStarInternal$1");
        return f0Var2;
    }
}
