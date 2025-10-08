package bu3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r3;
import rd5.t0;
import rg0.j1;
import tw4.e1;
import wq4.ne3;

/* loaded from: classes4.dex */
public class f implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f18098d;

    /* renamed from: e, reason: collision with root package name */
    public final SnsInfo f18099e;

    /* renamed from: f, reason: collision with root package name */
    public i1 f18100f;

    /* renamed from: g, reason: collision with root package name */
    public View f18101g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f18102h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f18103i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f18104m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f18105n;

    /* renamed from: o, reason: collision with root package name */
    public r3 f18106o = null;

    /* renamed from: p, reason: collision with root package name */
    public AdClickActionInfo f18107p;

    public f(Context context, SnsInfo snsInfo) {
        this.f18098d = context;
        this.f18099e = snsInfo;
    }

    public static /* synthetic */ i1 a(f fVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
        i1 i1Var = fVar.f18100f;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
        return i1Var;
    }

    public static /* synthetic */ Context b(f fVar) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
        Context context = fVar.f18098d;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
        return context;
    }

    public void c(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("sendRequest", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
        if (adClickActionInfo != null) {
            ot3.p pVar = new ot3.p(adClickActionInfo.R, adClickActionInfo.S, this.f18099e.getUxinfo(), "");
            j1.d().a(4743, this);
            j1.d().g(pVar);
            r3 r3Var = this.f18106o;
            if (r3Var == null) {
                Context context = this.f18098d;
                this.f18106o = e1.P(context, "", context.getString(R.string.gga), true, true, null);
            } else if (!r3Var.isShowing()) {
                this.f18106o.show();
            }
        }
        SnsMethodCalculate.markEndTimeMs("sendRequest", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
        try {
            ((t0) t0.f344539d).B(new d(this));
            j1.d().s(4743, this);
            String str2 = "";
            int i18 = -1;
            if (i16 == 0 && i17 == 0 && (n1Var instanceof ot3.p)) {
                ne3 ne3Var = (ne3) ((ot3.p) n1Var).L();
                if (ne3Var != null) {
                    i18 = ne3Var.f405609d;
                    String str3 = ne3Var.f405610e;
                    boolean z16 = x8.f182599a;
                    if (str3 != null) {
                        str2 = str3;
                    }
                }
            } else {
                m2.s("SnsAd.AdCoupon", "the coupon errType is " + i16 + ", errCode is " + i17, null);
            }
            ((t0) t0.f344539d).B(new e(this, i18, str2));
            bv3.t0.a(new a(this.f18099e, i18, str2, this.f18107p));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdCouponActionButtonClick$AdCouponHalfScreenPrompt");
    }
}
