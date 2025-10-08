package iz2;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegSuccessUI;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;

/* loaded from: classes12.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KidsWatchRegSuccessUI f275208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(KidsWatchRegSuccessUI kidsWatchRegSuccessUI) {
        super(0);
        this.f275208d = kidsWatchRegSuccessUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f275208d.findViewById(R.id.hrf);
        int i16 = R.id.atb;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.atb);
        if (linearLayout != null) {
            i16 = R.id.cu_;
            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.cu_);
            if (textView != null) {
                i16 = R.id.gsf;
                Button button = (Button) q5.b.a(viewFindViewById, R.id.gsf);
                if (button != null) {
                    i16 = R.id.gxl;
                    KidsWatchHeadComponent kidsWatchHeadComponent = (KidsWatchHeadComponent) q5.b.a(viewFindViewById, R.id.gxl);
                    if (kidsWatchHeadComponent != null) {
                        i16 = R.id.hdb;
                        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) q5.b.a(viewFindViewById, R.id.hdb);
                        if (inputPanelLinearLayout != null) {
                            RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
                            i16 = R.id.j8d;
                            LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.j8d);
                            if (linearLayout2 != null) {
                                return new fz2.k(relativeLayout, linearLayout, textView, button, kidsWatchHeadComponent, inputPanelLinearLayout, relativeLayout, linearLayout2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
