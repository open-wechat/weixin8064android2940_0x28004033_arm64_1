package et3;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import ht4.o0;
import ht4.u0;
import mx0.b0;
import ox0.i2;

/* loaded from: classes4.dex */
public final class l extends j implements o0 {
    public LinearLayout A;
    public LinearLayout B;
    public View C;

    /* renamed from: r */
    public AdJumpKefuConfirmInfo f223920r;

    /* renamed from: s */
    public String f223921s;

    /* renamed from: t */
    public View f223922t;

    /* renamed from: u */
    public TextView f223923u;

    /* renamed from: v */
    public TextView f223924v;

    /* renamed from: w */
    public MMRoundCornerImageView f223925w;

    /* renamed from: x */
    public TextView f223926x;

    /* renamed from: y */
    public TextView f223927y;

    /* renamed from: z */
    public Button f223928z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f223921s = "";
    }

    public final void G3(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("updateOpenIMDescWording", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
        if (!(str2 == null || str2.length() == 0)) {
            if (kotlin.jvm.internal.o.b("3552365301", str)) {
                str2 = "@" + str2;
            }
            TextView textView = this.f223927y;
            if (textView != null) {
                textView.setText(str2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateOpenIMDescWording", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
    }

    /* JADX WARN: Removed duplicated region for block: B:209:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x01ff  */
    @Override // et3.e, com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: et3.l.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
        ((i2) ((b0) n0.c(b0.class))).getClass();
        ((lx0.l) n0.c(lx0.l.class)).ya().remove(this);
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
        if (str == null || str.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
            return;
        }
        if (u0Var == null) {
            SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
            return;
        }
        b0 b0Var = (b0) n0.c(b0.class);
        AdJumpKefuConfirmInfo adJumpKefuConfirmInfo = this.f223920r;
        String strB = adJumpKefuConfirmInfo != null ? adJumpKefuConfirmInfo.b() : null;
        AdJumpKefuConfirmInfo adJumpKefuConfirmInfo2 = this.f223920r;
        String strDa = ((i2) b0Var).da(u0Var, strB, adJumpKefuConfirmInfo2 != null ? adJumpKefuConfirmInfo2.c() : null);
        AdJumpKefuConfirmInfo adJumpKefuConfirmInfo3 = this.f223920r;
        G3(adJumpKefuConfirmInfo3 != null ? adJumpKefuConfirmInfo3.b() : null, strDa);
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdKefuBottomComponentUIC");
    }
}
