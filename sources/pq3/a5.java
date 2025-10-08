package pq3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.model.n6;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.mx5;

/* loaded from: classes4.dex */
public final class a5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f329889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f329890e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f329891f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f329892g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f329893h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f329894i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f329895m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c5 f329896n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ View f329897o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(int i16, long j16, String str, SnsInfo snsInfo, com.tencent.mm.ui.widget.dialog.r3 r3Var, Context context, c5 c5Var, View view, Continuation continuation) {
        super(2, continuation);
        this.f329890e = i16;
        this.f329891f = j16;
        this.f329892g = str;
        this.f329893h = snsInfo;
        this.f329894i = r3Var;
        this.f329895m = context;
        this.f329896n = c5Var;
        this.f329897o = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
        a5 a5Var = new a5(this.f329890e, this.f329891f, this.f329892g, this.f329893h, this.f329894i, this.f329895m, this.f329896n, this.f329897o, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
        return a5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
        Object objInvokeSuspend = ((a5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsInfo snsInfo = this.f329893h;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f329889d;
        int i17 = this.f329890e;
        int i18 = 1;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n6 n6Var = n6.f154757a;
            this.f329889d = 1;
            obj = n6Var.a(i17, this.f329891f, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2 && i16 != 3) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
                oh5.f0 f0Var = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        mx5 mx5Var = (mx5) obj;
        String str = this.f329892g;
        if (mx5Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimelineStarHelper", "change star success " + str + ", " + i17, null);
            try {
                com.tencent.mm.protobuf.f from = new SnsObject().parseFrom(snsInfo.field_attrBuf);
                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SnsObject");
                SnsObject snsObject = (SnsObject) from;
                if (i17 != 1) {
                    i18 = 0;
                }
                snsObject.InTopList = i18;
                snsInfo.field_attrBuf = snsObject.toByteArray();
            } catch (IOException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineStarHelper", "parse obj error", null);
            }
            com.tencent.mm.plugin.sns.storage.g1.d(snsInfo.getSnsId(), snsInfo);
            cy3.e eVar = cy3.e.f206849a;
            String field_userName = snsInfo.field_userName;
            kotlin.jvm.internal.o.f(field_userName, "field_userName");
            cy3.e.b(eVar, field_userName, snsInfo.field_snsId, false, 4, null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            y4 y4Var = new y4(this.f329894i, this.f329895m, this.f329896n, this.f329897o, this.f329893h, null);
            this.f329889d = 2;
            if (kotlinx.coroutines.l.g(f3Var, y4Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
                return aVar;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineStarHelper", "change star error " + str + ", " + i17, null);
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
            z4 z4Var = new z4(this.f329894i, this.f329895m, null);
            this.f329889d = 3;
            if (kotlinx.coroutines.l.g(f3Var2, z4Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
                return aVar;
            }
        }
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.TimelineStarHelper$doChangeStarInternal$1");
        return f0Var2;
    }
}
