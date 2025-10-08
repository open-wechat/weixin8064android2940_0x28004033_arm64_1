package iz2;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegMobileVerifyUI;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegMobileVerifyUI f275228d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(KidsWatchRegMobileVerifyUI kidsWatchRegMobileVerifyUI) {
        super(0);
        this.f275228d = kidsWatchRegMobileVerifyUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f275228d.findViewById(R.id.hrd);
        int i16 = R.id.atb;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.atb);
        if (linearLayout != null) {
            i16 = R.id.auy;
            View viewA = q5.b.a(viewFindViewById, R.id.auy);
            if (viewA != null) {
                i16 = R.id.g66;
                Button button = (Button) q5.b.a(viewFindViewById, R.id.g66);
                if (button != null) {
                    i16 = R.id.gxl;
                    KidsWatchHeadComponent kidsWatchHeadComponent = (KidsWatchHeadComponent) q5.b.a(viewFindViewById, R.id.gxl);
                    if (kidsWatchHeadComponent != null) {
                        i16 = R.id.had;
                        LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.had);
                        if (linearLayout2 != null) {
                            i16 = R.id.hdb;
                            InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) q5.b.a(viewFindViewById, R.id.hdb);
                            if (inputPanelLinearLayout != null) {
                                i16 = R.id.hdc;
                                MMClearEditText mMClearEditText = (MMClearEditText) q5.b.a(viewFindViewById, R.id.hdc);
                                if (mMClearEditText != null) {
                                    RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
                                    i16 = R.id.j8d;
                                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewFindViewById, R.id.j8d);
                                    if (linearLayout3 != null) {
                                        i16 = R.id.jmq;
                                        TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.jmq);
                                        if (textView != null) {
                                            i16 = R.id.m01;
                                            Button button2 = (Button) q5.b.a(viewFindViewById, R.id.m01);
                                            if (button2 != null) {
                                                return new fz2.i(relativeLayout, linearLayout, viewA, button, kidsWatchHeadComponent, linearLayout2, inputPanelLinearLayout, mMClearEditText, relativeLayout, linearLayout3, textView, button2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
