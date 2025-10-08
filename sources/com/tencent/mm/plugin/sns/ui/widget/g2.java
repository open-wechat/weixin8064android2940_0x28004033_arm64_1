package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.tools.j3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class g2 implements j3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsCommentEmoticonDetailUI f161283a;

    public g2(SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI) {
        this.f161283a = snsCommentEmoticonDetailUI;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$runExitAnimation$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$runExitAnimation$1");
    }

    @Override // com.tencent.mm.ui.tools.j3
    public void b(float f16) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$runExitAnimation$1");
        View viewL6 = SnsCommentEmoticonDetailUI.L6(this.f161283a);
        float f17 = 1 - f16;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f17));
        Collections.reverse(arrayList);
        ie0.a.d(viewL6, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/widget/SnsCommentEmoticonDetailUI$runExitAnimation$1", "onAnimationUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewL6.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewL6, "com/tencent/mm/plugin/sns/ui/widget/SnsCommentEmoticonDetailUI$runExitAnimation$1", "onAnimationUpdate", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$runExitAnimation$1");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$runExitAnimation$1");
        this.f161283a.finish();
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$runExitAnimation$1");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$runExitAnimation$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$runExitAnimation$1");
    }
}
