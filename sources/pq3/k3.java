package pq3;

import android.content.Context;
import com.tencent.mm.plugin.sns.model.n6;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.mx5;

/* loaded from: classes4.dex */
public final class k3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f329987d;

    /* renamed from: e */
    public final /* synthetic */ int f329988e;

    /* renamed from: f */
    public final /* synthetic */ long f329989f;

    /* renamed from: g */
    public final /* synthetic */ String f329990g;

    /* renamed from: h */
    public final /* synthetic */ SnsInfo f329991h;

    /* renamed from: i */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f329992i;

    /* renamed from: m */
    public final /* synthetic */ Context f329993m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(int i16, long j16, String str, SnsInfo snsInfo, com.tencent.mm.ui.widget.dialog.r3 r3Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f329988e = i16;
        this.f329989f = j16;
        this.f329990g = str;
        this.f329991h = snsInfo;
        this.f329992i = r3Var;
        this.f329993m = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
        k3 k3Var = new k3(this.f329988e, this.f329989f, this.f329990g, this.f329991h, this.f329992i, this.f329993m, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
        return k3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
        Object objInvokeSuspend = ((k3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        SnsInfo snsInfo = this.f329991h;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f329987d;
        int i17 = this.f329988e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n6 n6Var = n6.f154757a;
            this.f329987d = 1;
            objA = n6Var.a(i17, this.f329989f, this);
            if (objA == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2 && i16 != 3) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
                oh5.f0 f0Var = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        mx5 mx5Var = (mx5) objA;
        String str = this.f329990g;
        if (mx5Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryStarHelper", "change star success " + str + ", " + i17, null);
            try {
                com.tencent.mm.protobuf.f from = new SnsObject().parseFrom(snsInfo.field_attrBuf);
                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SnsObject");
                SnsObject snsObject = (SnsObject) from;
                snsObject.InTopList = i17 == 1 ? 1 : 0;
                snsInfo.field_attrBuf = snsObject.toByteArray();
            } catch (IOException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsGalleryStarHelper", "parse obj error", null);
            }
            com.tencent.mm.plugin.sns.storage.g1.d(str, snsInfo);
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
            i3 i3Var = new i3(this.f329992i, this.f329988e, this.f329993m, this.f329991h, null);
            this.f329987d = 2;
            if (kotlinx.coroutines.l.g(f3Var, i3Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
                return aVar;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsGalleryStarHelper", "change star error " + str + ", " + i17, null);
            kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
            j3 j3Var = new j3(this.f329992i, this.f329993m, null);
            this.f329987d = 3;
            if (kotlinx.coroutines.l.g(f3Var2, j3Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
                return aVar;
            }
        }
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper$doChangeStarInternal$1");
        return f0Var2;
    }
}
