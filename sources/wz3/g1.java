package wz3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ad.widget.appcompat.AdAppCompatTextView;
import com.tencent.mm.plugin.sns.storage.t2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f418400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.n1 f418401e;

    public g1(c2 c2Var, com.tencent.mm.plugin.sns.storage.n1 n1Var) {
        this.f418400d = c2Var;
        this.f418401e = n1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String strA;
        String strB;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$restartPlayJob$1$1");
        ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$restartPlayJob$1$1");
        SnsMethodCalculate.markStartTimeMs("access$setHasPrepared$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        c2 c2Var = this.f418400d;
        c2Var.f418341r = false;
        SnsMethodCalculate.markEndTimeMs("access$setHasPrepared$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        x0 x0VarF = c2Var.f();
        if (x0VarF != null) {
            x0VarF.pause();
        }
        x0 x0VarF2 = c2Var.f();
        if (x0VarF2 != null) {
            x0VarF2.stop();
        }
        SnsMethodCalculate.markStartTimeMs("getSTATE_BREAK", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getSTATE_BREAK$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("access$getSTATE_BREAK$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("getSTATE_BREAK", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
        c2.p(c2Var, 0);
        SnsMethodCalculate.markStartTimeMs("getSTATE_BREAK", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getSTATE_BREAK$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("access$getSTATE_BREAK$cp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("getSTATE_BREAK", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
        SnsMethodCalculate.markStartTimeMs("access$setLastSeekState$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        c2Var.f418340q = 0;
        SnsMethodCalculate.markEndTimeMs("access$setLastSeekState$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        t2 t2Var = (t2) ph5.n0.u0(this.f418401e.a().a(), hi5.e.f262034d);
        String str = "";
        if (t2Var == null || (strA = t2Var.a()) == null) {
            strA = "";
        }
        bv3.m.a(strA, c2.n(c2Var));
        AdAppCompatTextView adAppCompatTextViewO = c2.o(c2Var);
        if (adAppCompatTextViewO != null) {
            if (t2Var != null && (strB = t2Var.b()) != null) {
                str = strB;
            }
            adAppCompatTextViewO.setText(str);
        }
        AdAppCompatTextView adAppCompatTextViewO2 = c2.o(c2Var);
        if (adAppCompatTextViewO2 != null) {
            Context context = adAppCompatTextViewO2.getContext();
            SnsMethodCalculate.markStartTimeMs("dp2Pix", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
            int iRound = Math.round(is4.a.g(context) * 14);
            SnsMethodCalculate.markEndTimeMs("dp2Pix", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$Companion");
            androidx.core.widget.a0.b(adAppCompatTextViewO2, 1, iRound, 1, 0);
        }
        SnsMethodCalculate.markStartTimeMs("access$getVideoPlayCount$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        int i16 = c2Var.f418343t;
        SnsMethodCalculate.markEndTimeMs("access$getVideoPlayCount$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markStartTimeMs("access$setVideoPlayCount$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        c2Var.f418343t = i16 + 1;
        SnsMethodCalculate.markEndTimeMs("access$setVideoPlayCount$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController");
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$restartPlayJob$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IpInteractScheduleVideoController$startProcessCommandFlow$restartPlayJob$1$1");
        return f0Var;
    }
}
