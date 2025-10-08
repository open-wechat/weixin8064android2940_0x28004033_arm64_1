package uy3;

import android.content.res.Resources;
import android.view.Window;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.SnsCommentFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class b implements w3 {

    /* renamed from: d */
    public final MMActivity f376908d;

    /* renamed from: e */
    public final SnsCommentFooter f376909e;

    /* renamed from: f */
    public final String f376910f;

    /* renamed from: g */
    public int f376911g;

    /* renamed from: h */
    public final boolean f376912h;

    /* renamed from: i */
    public final z3 f376913i;

    /* renamed from: m */
    public boolean f376914m;

    public b(MMActivity activity, SnsCommentFooter commentFooter) {
        o.g(activity, "activity");
        o.g(commentFooter, "commentFooter");
        this.f376908d = activity;
        this.f376909e = commentFooter;
        this.f376910f = "MicroMsg.SnsCommentAdjustNothingKeyboardStateDelegate";
        SnsMethodCalculate.markStartTimeMs("updateUseAdjustNothingConfigValue", "com.tencent.mm.plugin.sns.model.config.SnsCommentFooterConfig");
        xw3.e.f427988a = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_comment_footer_use_adjust_nothing, true);
        m2.j("MicroMsg.SnsCommentFooterConfig", "enableAdjustNothing: " + xw3.e.f427988a, null);
        SnsMethodCalculate.markEndTimeMs("updateUseAdjustNothingConfigValue", "com.tencent.mm.plugin.sns.model.config.SnsCommentFooterConfig");
        SnsMethodCalculate.markStartTimeMs("enableUseAdjustNothingConfig", "com.tencent.mm.plugin.sns.model.config.SnsCommentFooterConfig");
        boolean z16 = xw3.e.f427988a;
        SnsMethodCalculate.markEndTimeMs("enableUseAdjustNothingConfig", "com.tencent.mm.plugin.sns.model.config.SnsCommentFooterConfig");
        this.f376912h = z16;
        Window window = activity.getWindow();
        SnsMethodCalculate.markStartTimeMs("setWindowSoftInputModeToAdjustNothing", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        if (z16) {
            window.setSoftInputMode(48);
        }
        commentFooter.F = z16;
        m2.j("MicroMsg.SnsCommentFooter", "setWindowSoftInputModeToAdjustNothing: enable:%b, current mode:%d", Boolean.valueOf(z16), Integer.valueOf(window.getAttributes().softInputMode));
        SnsMethodCalculate.markEndTimeMs("setWindowSoftInputModeToAdjustNothing", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
        m2.j("MicroMsg.SnsCommentAdjustNothingKeyboardStateDelegate", "init useAdjustNothing=" + z16, null);
        if (z16) {
            z3 z3Var = new z3(activity);
            this.f376913i = z3Var;
            z3Var.f197543b = this;
        }
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("close", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
        m2.j(this.f376910f, "close: keyboardHeightProviderStarted=" + this.f376914m, null);
        z3 z3Var = this.f376913i;
        if (z3Var != null) {
            z3Var.d();
        }
        this.f376914m = false;
        SnsMethodCalculate.markEndTimeMs("close", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
    }

    public final boolean b() {
        SnsMethodCalculate.markStartTimeMs("enableDelegateKeyBoardState", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
        boolean z16 = false;
        if (this.f376912h) {
            SnsMethodCalculate.markStartTimeMs("isUseAdjustResize", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
            boolean z17 = (this.f376908d.getWindow().getAttributes().softInputMode & 240) == 16;
            SnsMethodCalculate.markEndTimeMs("isUseAdjustResize", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
            if (!z17) {
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("enableDelegateKeyBoardState", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
        return z16;
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
        m2.j(this.f376910f, "start: keyboardHeightProviderStarted=" + this.f376914m, null);
        z3 z3Var = this.f376913i;
        if (z3Var != null) {
            z3Var.e();
        }
        this.f376914m = true;
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onKeyboardHeightChanged", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
        MMActivity mMActivity = this.f376908d;
        int iMax = i16 == 0 ? 0 : Math.max(d2.h(mMActivity, i16, 0), i16);
        m2.j(this.f376910f, "onKeyboardHeightChanged: resultHeight:" + iMax + ", from provider:" + i16 + ", isResized=" + z16, null);
        if (this.f376913i != null) {
            int i17 = iMax > 0 ? 1 : 2;
            if (i17 != this.f376911g) {
                this.f376911g = i17;
                mMActivity.onKeyboardStateChanged();
            }
            SnsCommentFooter snsCommentFooter = this.f376909e;
            snsCommentFooter.getClass();
            SnsMethodCalculate.markStartTimeMs("notifyKeyBoardChangeOnAdjustNothing", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            m2.j("MicroMsg.SnsCommentFooter", "notifyKeyBoardChange: keyboardHeight: %d, isResized: %s", Integer.valueOf(iMax), Boolean.valueOf(z16));
            SnsMethodCalculate.markStartTimeMs("enableWindowSoftInputModeAdjustNothing", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            boolean z17 = snsCommentFooter.F;
            SnsMethodCalculate.markEndTimeMs("enableWindowSoftInputModeAdjustNothing", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            if (z17) {
                boolean z18 = iMax > 0;
                snsCommentFooter.T(z18, iMax);
                if (snsCommentFooter.f157350q != null) {
                    if (!z18 && !snsCommentFooter.u() && !snsCommentFooter.t()) {
                        m2.j("MicroMsg.SnsCommentFooter", "notifyKeyBoardChange: footer need down, SmileyPanel Gone", null);
                        snsCommentFooter.l();
                        snsCommentFooter.F(false);
                        snsCommentFooter.f157353r1 = false;
                    }
                    if (z18 && snsCommentFooter.f157350q.getVisibility() == 8) {
                        m2.j("MicroMsg.SnsCommentFooter", "notifyKeyBoardChange: footer need up", null);
                        snsCommentFooter.m(false);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("notifyKeyBoardChangeOnAdjustNothing", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            } else {
                m2.j("MicroMsg.SnsCommentFooter", "notifyKeyBoardChange: should use adjustNothing!", null);
                SnsMethodCalculate.markEndTimeMs("notifyKeyBoardChangeOnAdjustNothing", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onKeyboardHeightChanged", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
    }
}
