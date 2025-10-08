package wz3;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.d2;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.i2;
import wq4.q84;

/* loaded from: classes4.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.model.i1 f418477e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q84 f418478f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w6 f418479g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f418480h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q84 f418481i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r f418482m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ MMPinProgressBtn f418483n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ h2 f418484o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ ImageView f418485p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(com.tencent.mm.plugin.sns.model.i1 i1Var, q84 q84Var, w6 w6Var, SnsInfo snsInfo, q84 q84Var2, r rVar, MMPinProgressBtn mMPinProgressBtn, h2 h2Var, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f418477e = i1Var;
        this.f418478f = q84Var;
        this.f418479g = w6Var;
        this.f418480h = snsInfo;
        this.f418481i = q84Var2;
        this.f418482m = rVar;
        this.f418483n = mMPinProgressBtn;
        this.f418484o = h2Var;
        this.f418485p = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1");
        o oVar = new o(this.f418477e, this.f418478f, this.f418479g, this.f418480h, this.f418481i, this.f418482m, this.f418483n, this.f418484o, this.f418485p, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1");
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1");
        Object objInvokeSuspend = ((o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.j qVar;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418476d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qu3.h0 h0Var = qu3.h0.f340312a;
            com.tencent.mm.plugin.sns.model.i1 i1Var = this.f418477e;
            q84 q84Var = this.f418478f;
            w6 w6Var = this.f418479g;
            SnsMethodCalculate.markStartTimeMs("getThumbDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            if (q84Var == null) {
                qVar = new kotlinx.coroutines.flow.p(new qu3.z[0]);
                SnsMethodCalculate.markEndTimeMs("getThumbDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            } else if (i1Var == null) {
                qVar = new kotlinx.coroutines.flow.p(new qu3.z[0]);
                SnsMethodCalculate.markEndTimeMs("getThumbDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
            } else {
                String strY = pw3.x0.y(1, q84Var.f408099d);
                Set set = qu3.h0.f340315d;
                synchronized (set) {
                    try {
                        set.add(strY == null ? "" : strY);
                    } catch (Throwable th6) {
                        SnsMethodCalculate.markEndTimeMs("getThumbDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
                        throw th6;
                    }
                }
                String strD = f6.d(l4.ga(), q84Var.f408099d);
                kotlin.jvm.internal.o.f(strD, "getMediaFilePath(...)");
                if (!com.tencent.mm.vfs.w6.k(strD + pw3.x0.W(q84Var))) {
                    kotlin.jvm.internal.o.d(strY);
                    ((g3) qu3.h0.b(strY)).i(null);
                    pw3.q0 q0Var = new pw3.q0(q84Var);
                    q0Var.d(1);
                    q0Var.e(q84Var.f408099d);
                    l4.Zb().d(q84Var, q84Var.f408100e == 6 ? 5 : 1, q0Var, w6Var);
                }
                com.tencent.mm.memory.r rVarK = i1Var.k(strY, q84Var.f408099d);
                if (pw3.x0.g(rVarK)) {
                    String Id = q84Var.f408099d;
                    kotlin.jvm.internal.o.f(Id, "Id");
                    qVar = new kotlinx.coroutines.flow.q(new qu3.z(Id, new WeakReference(rVarK), qu3.y.f340401f));
                    SnsMethodCalculate.markEndTimeMs("getThumbDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
                } else {
                    SnsMethodCalculate.markStartTimeMs("isHashSetContainsKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    boolean zContains = ((HashSet) i1Var.f154506x).contains(strY);
                    SnsMethodCalculate.markEndTimeMs("isHashSetContainsKey", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                    if (!zContains) {
                        i1Var.J(1, q84Var, w6Var, null);
                    }
                    String Id2 = q84Var.f408099d;
                    kotlin.jvm.internal.o.f(Id2, "Id");
                    kotlinx.coroutines.flow.h0 h0Var2 = new kotlinx.coroutines.flow.h0(new kotlinx.coroutines.flow.q(new qu3.z(Id2, null, qu3.y.f340399d)), new qu3.f0(strY, null));
                    SnsMethodCalculate.markEndTimeMs("getThumbDownloadFlow", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdMediaDownloadHelper");
                    qVar = h0Var2;
                }
            }
            kotlinx.coroutines.flow.j jVarA = h0Var.a(this.f418480h, this.f418477e, this.f418478f, this.f418479g);
            kotlinx.coroutines.flow.j jVarA2 = h0Var.a(this.f418480h, this.f418477e, this.f418481i, this.f418479g);
            i2 i2VarD = this.f418482m.d();
            r rVar = this.f418482m;
            SnsMethodCalculate.markStartTimeMs("access$getPlayStateFlow$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
            i2 i2Var = rVar.f418512l;
            SnsMethodCalculate.markEndTimeMs("access$getPlayStateFlow$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
            kotlinx.coroutines.flow.j jVarH = kotlinx.coroutines.flow.l.h(new d2(new kotlinx.coroutines.flow.j[]{qVar, jVarA, jVarA2, i2VarD, i2Var}, new l(null)));
            n nVar = new n(this.f418482m, this.f418483n, this.f418484o, this.f418477e, this.f418478f, this.f418485p);
            this.f418476d = 1;
            if (jVarH.a(nVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1");
        return f0Var;
    }
}
