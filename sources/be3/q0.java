package be3;

import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.palm.ui.PalmPrintVerifyMask;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.vj;
import com.tencent.mm.view.MMPAGView;
import com.tencent.youtu.YTBizPalmRegister;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class q0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f14777d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f14778e;

    /* renamed from: f, reason: collision with root package name */
    public PalmPrintVerifyMask f14779f;

    /* renamed from: g, reason: collision with root package name */
    public ProgressBar f14780g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f14781h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f14782i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f14783m;

    /* renamed from: n, reason: collision with root package name */
    public MMPAGView f14784n;

    /* renamed from: o, reason: collision with root package name */
    public MMPAGView f14785o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f14786p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f14787q;

    /* renamed from: r, reason: collision with root package name */
    public final f0 f14788r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f14789s;

    /* renamed from: t, reason: collision with root package name */
    public int f14790t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f14777d = oh5.h.a(new o0(activity));
        this.f14778e = oh5.h.a(new p0(activity));
        this.f14786p = true;
        this.f14787q = true;
        this.f14788r = new f0(this);
        this.f14790t = YTBizPalmRegister.HandType.UNKNOWN;
    }

    public final void B3(MMPAGView mMPAGView, String str, boolean z16) {
        mMPAGView.n();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(ae3.s.f2735b.b() + "/PalmRegister/assets/pag/");
        sb6.append(str);
        String string = sb6.toString();
        if (!mMPAGView.m(string)) {
            m2.e("MicroMsg.PalmPrintPreviewUIC", "[doPlayPag] pagView set path fail, pagFilePath is %s", string);
            return;
        }
        mMPAGView.setAlpha(1.0f);
        mMPAGView.setVisibility(0);
        mMPAGView.setProgress(0.0d);
        mMPAGView.d();
        if (z16) {
            mMPAGView.g();
        }
    }

    public final boolean C3(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("style", str);
        boolean zB = vj.f197778a.b(jSONObject.toString());
        m2.j("MicroMsg.PalmPrintPreviewUIC", "[doPlayVibrate] doVibrateSuccess : " + zB, null);
        return zB;
    }

    public final MMPAGView D3() {
        MMPAGView mMPAGView = this.f14785o;
        if (mMPAGView != null) {
            return mMPAGView;
        }
        kotlin.jvm.internal.o.o("centerCirclePagView");
        throw null;
    }

    public final PalmPrintVerifyMask E3() {
        PalmPrintVerifyMask palmPrintVerifyMask = this.f14779f;
        if (palmPrintVerifyMask != null) {
            return palmPrintVerifyMask;
        }
        kotlin.jvm.internal.o.o("previewMask");
        throw null;
    }

    public final MMPAGView F3() {
        MMPAGView mMPAGView = this.f14784n;
        if (mMPAGView != null) {
            return mMPAGView;
        }
        kotlin.jvm.internal.o.o("tipsPagView");
        throw null;
    }

    public final TextView G3() {
        TextView textView = this.f14782i;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("tipsTv");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        F3().n();
        D3().n();
    }
}
