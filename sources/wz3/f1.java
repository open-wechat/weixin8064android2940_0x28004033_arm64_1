package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes4.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418382d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f418383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.m1 f418384f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c2 f418385g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f418386h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h2 f418387i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(com.tencent.mm.plugin.sns.storage.m1 m1Var, c2 c2Var, int i16, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f418384f = m1Var;
        this.f418385g = c2Var;
        this.f418386h = i16;
        this.f418387i = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        f1 f1Var = new f1(this.f418384f, this.f418385g, this.f418386h, this.f418387i, continuation);
        f1Var.f418383e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        return f1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        Object objInvokeSuspend = ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        c2 c2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        kotlinx.coroutines.x0 x0Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418382d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        c2 c2Var2 = this.f418385g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var2 = (kotlinx.coroutines.x0) this.f418383e;
            com.tencent.mm.plugin.sns.storage.m1 m1Var = this.f418384f;
            if (m1Var == null) {
                SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
                SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
                SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
                SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
                m2.s("IpInteractScheduleVideoController", "reseekBreakVideo playState is null!!! currentState = " + c2.m(c2Var2), null);
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
                return f0Var;
            }
            c2 c2Var3 = this.f418385g;
            e1 e1Var = new e1(c2Var3);
            m1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getSectionEnd", "com.tencent.mm.plugin.sns.storage.PlayState");
            SnsMethodCalculate.markEndTimeMs("getSectionEnd", "com.tencent.mm.plugin.sns.storage.PlayState");
            long j16 = (long) m1Var.f156324c;
            this.f418383e = x0Var2;
            this.f418382d = 1;
            c2Var = c2Var2;
            str = "IpInteractScheduleVideoController";
            str2 = "getTAG";
            str3 = "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion";
            str4 = "access$getTAG$cp";
            str5 = "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController";
            if (b.c(c2Var3, e1Var, j16, 50L, 0, 5, 0, this, 40, null) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
                return aVar;
            }
            x0Var = x0Var2;
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
                    return f0Var;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
                throw illegalStateException;
            }
            x0Var = (kotlinx.coroutines.x0) this.f418383e;
            ResultKt.throwOnFailure(obj);
            c2Var = c2Var2;
            str = "IpInteractScheduleVideoController";
            str2 = "getTAG";
            str3 = "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion";
            str4 = "access$getTAG$cp";
            str5 = "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController";
        }
        String str6 = str2;
        String str7 = str3;
        SnsMethodCalculate.markStartTimeMs(str6, str7);
        String str8 = str4;
        SnsMethodCalculate.markStartTimeMs(str8, str5);
        SnsMethodCalculate.markEndTimeMs(str8, str5);
        SnsMethodCalculate.markEndTimeMs(str6, str7);
        StringBuilder sb6 = new StringBuilder("reseekBreakVideo delay end ");
        sb6.append(kotlinx.coroutines.y0.h(x0Var));
        sb6.append(' ');
        int i17 = this.f418386h;
        sb6.append(i17);
        sb6.append(' ');
        sb6.append(c2.m(c2Var));
        m2.j(str, sb6.toString(), null);
        if (i17 == c2.m(c2Var)) {
            Boolean bool = Boolean.TRUE;
            this.f418383e = null;
            this.f418382d = 2;
            if (this.f418387i.emit(bool, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
                return aVar;
            }
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$reseekBreakVideo$1");
        return f0Var;
    }
}
