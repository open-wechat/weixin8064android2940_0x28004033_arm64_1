package hz2;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirst;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KidsWatchLoginFirst f265838d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(KidsWatchLoginFirst kidsWatchLoginFirst) {
        super(0);
        this.f265838d = kidsWatchLoginFirst;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f265838d.findViewById(R.id.hr9);
        int i16 = R.id.f40243b75;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.f40243b75);
        if (linearLayout != null) {
            i16 = R.id.gxl;
            KidsWatchHeadComponent kidsWatchHeadComponent = (KidsWatchHeadComponent) q5.b.a(viewFindViewById, R.id.gxl);
            if (kidsWatchHeadComponent != null) {
                i16 = R.id.hdb;
                InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) q5.b.a(viewFindViewById, R.id.hdb);
                if (inputPanelLinearLayout != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
                    i16 = R.id.io9;
                    Button button = (Button) q5.b.a(viewFindViewById, R.id.io9);
                    if (button != null) {
                        i16 = R.id.lre;
                        LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.lre);
                        if (linearLayout2 != null) {
                            i16 = R.id.lrg;
                            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.lrg);
                            if (textView != null) {
                                i16 = R.id.f43537of2;
                                View viewA = q5.b.a(viewFindViewById, R.id.f43537of2);
                                if (viewA != null) {
                                    return new fz2.e(relativeLayout, linearLayout, kidsWatchHeadComponent, inputPanelLinearLayout, relativeLayout, button, linearLayout2, textView, viewA);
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
