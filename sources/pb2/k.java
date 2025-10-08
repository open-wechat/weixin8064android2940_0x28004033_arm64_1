package pb2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.MMPAGView;
import d72.c0;
import kotlin.jvm.internal.q;
import oh5.f0;
import y62.ok;
import zd2.n4;

/* loaded from: classes3.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f326366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n4 f326367e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f326368f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f326369g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f326370h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(boolean z16, n4 n4Var, o oVar, boolean z17, boolean z18) {
        super(0);
        this.f326366d = z16;
        this.f326367e = n4Var;
        this.f326368f = oVar;
        this.f326369g = z17;
        this.f326370h = z18;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f326366d) {
            n4 n4Var = this.f326367e;
            int i16 = n4Var.f443955a;
            o oVar = this.f326368f;
            boolean z16 = this.f326369g;
            if (i16 == 1) {
                mb2.b bVarO3 = oVar.O3();
                if (bVarO3 != null) {
                    bVarO3.f303750c.setVisibility(8);
                }
                mb2.c cVarP3 = oVar.P3();
                if (cVarP3 != null) {
                    cVarP3.f303754f.setVisibility(0);
                }
                c0 c0Var = oVar.f326384r;
                if (c0Var != null) {
                    c0Var.c(0);
                }
                if (z16) {
                    mb2.c cVarP32 = oVar.P3();
                    if (cVarP32 != null) {
                        m2.j("LiveMilestoneBubbleWidget", "startBubbleAnimateShow", null);
                        cVarP32.f303754f.setVisibility(0);
                        cVarP32.f303755g.setVisibility(8);
                        MMPAGView mMPAGView = cVarP32.f303757i;
                        mMPAGView.setProgress(0.0d);
                        mMPAGView.g();
                    }
                } else {
                    mb2.c cVarP33 = oVar.P3();
                    if (cVarP33 != null) {
                        String strA = xi0.l.a(xi0.m.f423963a, n4Var.f443956b, ":", false, false, false, 24, null);
                        m2.j("LiveMilestoneBubbleWidget", "updateCountDown remainTime:".concat(strA), null);
                        TextView textView = cVarP33.f303755g;
                        if (textView != null) {
                            textView.setText(strA);
                        }
                        MMPAGView mMPAGView2 = cVarP33.f303757i;
                        if (mMPAGView2 != null) {
                            mMPAGView2.setProgress(1.0d);
                        }
                        if (textView != null) {
                            textView.setVisibility(0);
                        }
                    }
                }
            } else if (i16 == 2) {
                mb2.c cVarP34 = oVar.P3();
                if (cVarP34 != null) {
                    cVarP34.f303754f.setVisibility(0);
                }
                c0 c0Var2 = oVar.f326384r;
                if (c0Var2 != null) {
                    c0Var2.c(0);
                }
                mb2.c cVarP35 = oVar.P3();
                if (cVarP35 != null) {
                    m2.j("LiveMilestoneBubbleWidget", "showLotteryComputing", null);
                    MMPAGView mMPAGView3 = cVarP35.f303757i;
                    if (mMPAGView3 != null) {
                        mMPAGView3.setProgress(1.0d);
                    }
                    TextView textView2 = cVarP35.f303755g;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    if (textView2 != null) {
                        textView2.setText(cVarP35.f303752d.getContext().getResources().getString(R.string.dou));
                    }
                }
            } else if (i16 == 3 && !this.f326370h && !z16) {
                if (!oVar.I3() || oVar.Q3() || oj.a0()) {
                    oVar.S3(ok.f431422d, n4Var.f443958d, null);
                } else {
                    oVar.K3(new j(oVar, n4Var));
                }
            }
        }
        return f0.f319900a;
    }
}
