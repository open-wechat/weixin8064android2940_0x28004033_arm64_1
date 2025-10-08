package wz3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f418290a;

    /* renamed from: b, reason: collision with root package name */
    public final w0 f418291b;

    /* renamed from: c, reason: collision with root package name */
    public final x0 f418292c;

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f418293d;

    /* renamed from: e, reason: collision with root package name */
    public final h2 f418294e;

    /* renamed from: f, reason: collision with root package name */
    public final h2 f418295f;

    /* renamed from: g, reason: collision with root package name */
    public final SnsInfo f418296g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.q f418297h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.storage.w0 f418298i;

    /* renamed from: j, reason: collision with root package name */
    public final q84 f418299j;

    /* renamed from: k, reason: collision with root package name */
    public final mt3.a1 f418300k;

    /* renamed from: l, reason: collision with root package name */
    public Object f418301l;

    public b(x0 x0Var, w0 w0Var, x0 x0Var2, kotlinx.coroutines.x0 x0Var3, h2 restartPlayFlow, h2 playCommandFlow, SnsInfo snsInfo, di5.q setClickArea, com.tencent.mm.plugin.sns.storage.w0 w0Var2, q84 q84Var, mt3.a1 a1Var, Object obj) {
        kotlin.jvm.internal.o.g(restartPlayFlow, "restartPlayFlow");
        kotlin.jvm.internal.o.g(playCommandFlow, "playCommandFlow");
        kotlin.jvm.internal.o.g(setClickArea, "setClickArea");
        this.f418290a = x0Var;
        this.f418291b = w0Var;
        this.f418292c = x0Var2;
        this.f418293d = x0Var3;
        this.f418294e = restartPlayFlow;
        this.f418295f = playCommandFlow;
        this.f418296g = snsInfo;
        this.f418297h = setClickArea;
        this.f418298i = w0Var2;
        this.f418299j = q84Var;
        this.f418300k = a1Var;
        this.f418301l = obj;
    }

    public static /* synthetic */ Object c(b bVar, di5.a aVar, long j16, long j17, int i16, int i17, int i18, Continuation continuation, int i19, Object obj) {
        SnsMethodCalculate.markStartTimeMs("delayForAdjust$default", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        if (obj == null) {
            Object objB = bVar.b(aVar, j16, (i19 & 4) != 0 ? 0L : j17, (i19 & 8) != 0 ? 0 : i16, (i19 & 16) != 0 ? 4 : i17, (i19 & 32) != 0 ? 50 : i18, continuation);
            SnsMethodCalculate.markEndTimeMs("delayForAdjust$default", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
            return objB;
        }
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delayForAdjust");
        SnsMethodCalculate.markEndTimeMs("delayForAdjust$default", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        throw unsupportedOperationException;
    }

    public abstract void a(com.tencent.mm.plugin.sns.storage.w0 w0Var);

    /* JADX WARN: Removed duplicated region for block: B:25:0x00fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0123 -> B:31:0x0128). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(di5.a r21, long r22, long r24, int r26, int r27, int r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wz3.b.b(di5.a, long, long, int, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final com.tencent.mm.plugin.sns.storage.w0 d() {
        SnsMethodCalculate.markStartTimeMs("getAlphaVideoInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("getAlphaVideoInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        return this.f418298i;
    }

    public final kotlinx.coroutines.x0 e() {
        SnsMethodCalculate.markStartTimeMs("getBizScope", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("getBizScope", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        return this.f418293d;
    }

    public final x0 f() {
        SnsMethodCalculate.markStartTimeMs("getBreakVideoControl", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("getBreakVideoControl", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        return this.f418290a;
    }

    public final x0 g() {
        SnsMethodCalculate.markStartTimeMs("getFullCardVideoControl", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("getFullCardVideoControl", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        return this.f418292c;
    }

    public final mt3.a1 h() {
        SnsMethodCalculate.markStartTimeMs("getMSnsAdstatistic", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("getMSnsAdstatistic", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        return this.f418300k;
    }

    public final SnsInfo i() {
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController");
        return this.f418296g;
    }

    public abstract void j();

    public abstract void k(SnsInfo snsInfo);

    public abstract void l();
}
