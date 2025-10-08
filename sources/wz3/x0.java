package wz3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.m2;

/* loaded from: classes4.dex */
public interface x0 {
    static /* synthetic */ Object c(x0 x0Var, String str, FrameLayout.LayoutParams layoutParams, String str2, Continuation continuation, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("prepare$default", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IVideoControllerForBreakFrame");
        if (obj != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepare");
            SnsMethodCalculate.markEndTimeMs("prepare$default", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IVideoControllerForBreakFrame");
            throw unsupportedOperationException;
        }
        if ((i16 & 2) != 0) {
            layoutParams = null;
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        Object objA = x0Var.a(str, layoutParams, str2, continuation);
        SnsMethodCalculate.markEndTimeMs("prepare$default", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.IVideoControllerForBreakFrame");
        return objA;
    }

    Object a(String str, FrameLayout.LayoutParams layoutParams, String str2, Continuation continuation);

    void b(FrameLayout.LayoutParams layoutParams);

    Object d(long j16, boolean z16, di5.a aVar, Continuation continuation);

    m2 getCompletionFlow();

    long getCurrentPosInMills();

    long getDurationMs();

    void pause();

    void resume();

    void setFrameLayoutAlpha(float f16);

    void start();

    void stop();
}
