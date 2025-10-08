package qz3;

import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.PopupWindow;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f341241d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(boolean z16) {
        super(0);
        this.f341241d = z16;
    }

    @Override // di5.a
    public Object invoke() {
        View contentView;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$dismissCommentWindow$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$dismissCommentWindow$1");
        if (this.f341241d) {
            SnsMethodCalculate.markStartTimeMs("getWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
            PopupWindow popupWindow = w.f341255d;
            SnsMethodCalculate.markEndTimeMs("getWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
            if (popupWindow != null && (contentView = popupWindow.getContentView()) != null) {
                SnsMethodCalculate.markStartTimeMs("access$getCommentOutAnim$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
                TranslateAnimation translateAnimation = w.f341254c;
                SnsMethodCalculate.markEndTimeMs("access$getCommentOutAnim$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
                contentView.startAnimation(translateAnimation);
            }
        } else {
            SnsMethodCalculate.markStartTimeMs("getWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
            PopupWindow popupWindow2 = w.f341255d;
            SnsMethodCalculate.markEndTimeMs("getWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
            if (popupWindow2 != null) {
                popupWindow2.dismiss();
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$dismissCommentWindow$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil$dismissCommentWindow$1");
        return f0Var;
    }
}
