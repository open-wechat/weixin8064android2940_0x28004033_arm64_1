package sy3;

import com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f359592d;

    /* renamed from: e */
    public int f359593e;

    /* renamed from: f */
    public final /* synthetic */ SnsFakeVideoPlayUIC f359594f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(SnsFakeVideoPlayUIC snsFakeVideoPlayUIC, Continuation continuation) {
        super(2, continuation);
        this.f359594f = snsFakeVideoPlayUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$playVideo$1");
        f0 f0Var = new f0(this.f359594f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$playVideo$1");
        return f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$playVideo$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$playVideo$1");
        Object objInvokeSuspend = ((f0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$playVideo$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$playVideo$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        SnsFakeVideoPlayUIC snsFakeVideoPlayUIC;
        Object objG2;
        SnsFakeVideoPlayUIC snsFakeVideoPlayUIC2;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$playVideo$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f359593e;
        SnsFakeVideoPlayUIC snsFakeVideoPlayUIC3 = this.f359594f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            SnsMethodCalculate.markStartTimeMs("access$isPreview$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            boolean z16 = snsFakeVideoPlayUIC3.f158552g;
            SnsMethodCalculate.markEndTimeMs("access$isPreview$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            if (z16) {
                rr4.f fVar = (rr4.f) bv4.n0.c(rr4.f.class);
                SnsMethodCalculate.markStartTimeMs("access$getWorkTagId$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                String str = snsFakeVideoPlayUIC3.f158553h;
                SnsMethodCalculate.markEndTimeMs("access$getWorkTagId$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                VideoCompositionPlayView videoCompositionPlayViewB3 = SnsFakeVideoPlayUIC.B3(snsFakeVideoPlayUIC3);
                this.f359592d = snsFakeVideoPlayUIC3;
                this.f359593e = 1;
                ((oc4.x) fVar).getClass();
                mc4.g gVar = mc4.g.f303869a;
                objG2 = kotlinx.coroutines.l.g(p1.f293216c, new mc4.f(str, videoCompositionPlayViewB3, null), this);
                if (objG2 == aVar) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$playVideo$1");
                    return aVar;
                }
                snsFakeVideoPlayUIC2 = snsFakeVideoPlayUIC3;
                long jLongValue = ((Number) objG2).longValue();
                SnsMethodCalculate.markStartTimeMs("access$setPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                snsFakeVideoPlayUIC2.f158550e = jLongValue;
                SnsMethodCalculate.markEndTimeMs("access$setPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                StringBuilder sb6 = new StringBuilder("preview initViewToPlayFakeVideo >> key: ");
                SnsMethodCalculate.markStartTimeMs("access$getPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                long j16 = snsFakeVideoPlayUIC3.f158550e;
                SnsMethodCalculate.markEndTimeMs("access$getPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                sb6.append(j16);
                m2.j("MicroMsg.SnsFakeVideoPlayUIC", sb6.toString(), null);
            } else {
                rr4.f fVar2 = (rr4.f) bv4.n0.c(rr4.f.class);
                SnsMethodCalculate.markStartTimeMs("access$getSnsLocalId$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                int i17 = snsFakeVideoPlayUIC3.f158554i;
                SnsMethodCalculate.markEndTimeMs("access$getSnsLocalId$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                VideoCompositionPlayView videoCompositionPlayViewB32 = SnsFakeVideoPlayUIC.B3(snsFakeVideoPlayUIC3);
                SnsMethodCalculate.markStartTimeMs("access$getMutePlay$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                boolean z17 = snsFakeVideoPlayUIC3.f158556n;
                SnsMethodCalculate.markEndTimeMs("access$getMutePlay$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                SnsMethodCalculate.markStartTimeMs("access$getSnsCreateTime$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                int i18 = snsFakeVideoPlayUIC3.f158555m;
                SnsMethodCalculate.markEndTimeMs("access$getSnsCreateTime$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                this.f359592d = snsFakeVideoPlayUIC3;
                this.f359593e = 2;
                ((oc4.x) fVar2).getClass();
                mc4.g gVar2 = mc4.g.f303869a;
                objG = kotlinx.coroutines.l.g(p1.f293216c, new mc4.c(i17, z17, i18, videoCompositionPlayViewB32, null), this);
                if (objG == aVar) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$playVideo$1");
                    return aVar;
                }
                snsFakeVideoPlayUIC = snsFakeVideoPlayUIC3;
                long jLongValue2 = ((Number) objG).longValue();
                SnsMethodCalculate.markStartTimeMs("access$setPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                snsFakeVideoPlayUIC.f158550e = jLongValue2;
                SnsMethodCalculate.markEndTimeMs("access$setPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                StringBuilder sb7 = new StringBuilder("no preview initViewToPlayFakeVideo >> key: ");
                SnsMethodCalculate.markStartTimeMs("access$getPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                long j17 = snsFakeVideoPlayUIC3.f158550e;
                SnsMethodCalculate.markEndTimeMs("access$getPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
                sb7.append(j17);
                m2.j("MicroMsg.SnsFakeVideoPlayUIC", sb7.toString(), null);
            }
        } else if (i16 == 1) {
            snsFakeVideoPlayUIC2 = (SnsFakeVideoPlayUIC) this.f359592d;
            ResultKt.throwOnFailure(obj);
            objG2 = obj;
            long jLongValue3 = ((Number) objG2).longValue();
            SnsMethodCalculate.markStartTimeMs("access$setPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            snsFakeVideoPlayUIC2.f158550e = jLongValue3;
            SnsMethodCalculate.markEndTimeMs("access$setPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            StringBuilder sb62 = new StringBuilder("preview initViewToPlayFakeVideo >> key: ");
            SnsMethodCalculate.markStartTimeMs("access$getPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            long j162 = snsFakeVideoPlayUIC3.f158550e;
            SnsMethodCalculate.markEndTimeMs("access$getPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            sb62.append(j162);
            m2.j("MicroMsg.SnsFakeVideoPlayUIC", sb62.toString(), null);
        } else {
            if (i16 != 2) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$playVideo$1");
                throw illegalStateException;
            }
            snsFakeVideoPlayUIC = (SnsFakeVideoPlayUIC) this.f359592d;
            ResultKt.throwOnFailure(obj);
            objG = obj;
            long jLongValue22 = ((Number) objG).longValue();
            SnsMethodCalculate.markStartTimeMs("access$setPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            snsFakeVideoPlayUIC.f158550e = jLongValue22;
            SnsMethodCalculate.markEndTimeMs("access$setPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            StringBuilder sb72 = new StringBuilder("no preview initViewToPlayFakeVideo >> key: ");
            SnsMethodCalculate.markStartTimeMs("access$getPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            long j172 = snsFakeVideoPlayUIC3.f158550e;
            SnsMethodCalculate.markEndTimeMs("access$getPlayerKey$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            sb72.append(j172);
            m2.j("MicroMsg.SnsFakeVideoPlayUIC", sb72.toString(), null);
        }
        SnsMethodCalculate.markStartTimeMs("access$requestFoucs", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        boolean zD3 = snsFakeVideoPlayUIC3.D3();
        SnsMethodCalculate.markEndTimeMs("access$requestFoucs", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        if (!zD3) {
            SnsFakeVideoPlayUIC.B3(snsFakeVideoPlayUIC3).f(true);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$playVideo$1");
        return f0Var;
    }
}
