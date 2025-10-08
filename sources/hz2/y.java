package hz2;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirstChooseSceneUI;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes12.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchLoginFirstChooseSceneUI f265847d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(KidsWatchLoginFirstChooseSceneUI kidsWatchLoginFirstChooseSceneUI) {
        super(0);
        this.f265847d = kidsWatchLoginFirstChooseSceneUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f265847d.findViewById(R.id.hra);
        int i16 = R.id.a9n;
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) q5.b.a(viewFindViewById, R.id.a9n);
        if (roundCornerImageView != null) {
            i16 = R.id.atb;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.atb);
            if (linearLayout != null) {
                i16 = R.id.b75;
                LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.b75);
                if (linearLayout2 != null) {
                    i16 = R.id.d01;
                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewFindViewById, R.id.d01);
                    if (linearLayout3 != null) {
                        i16 = R.id.gxl;
                        KidsWatchHeadComponent kidsWatchHeadComponent = (KidsWatchHeadComponent) q5.b.a(viewFindViewById, R.id.gxl);
                        if (kidsWatchHeadComponent != null) {
                            i16 = R.id.hdb;
                            InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) q5.b.a(viewFindViewById, R.id.hdb);
                            if (inputPanelLinearLayout != null) {
                                RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
                                i16 = R.id.io8;
                                WeImageView weImageView = (WeImageView) q5.b.a(viewFindViewById, R.id.io8);
                                if (weImageView != null) {
                                    i16 = R.id.io9;
                                    Button button = (Button) q5.b.a(viewFindViewById, R.id.io9);
                                    if (button != null) {
                                        i16 = R.id.iob;
                                        WeImageView weImageView2 = (WeImageView) q5.b.a(viewFindViewById, R.id.iob);
                                        if (weImageView2 != null) {
                                            i16 = R.id.nuc;
                                            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.nuc);
                                            if (textView != null) {
                                                i16 = R.id.nue;
                                                CheckBox checkBox = (CheckBox) q5.b.a(viewFindViewById, R.id.nue);
                                                if (checkBox != null) {
                                                    i16 = R.id.nuf;
                                                    RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(viewFindViewById, R.id.nuf);
                                                    if (relativeLayout2 != null) {
                                                        return new fz2.g(relativeLayout, roundCornerImageView, linearLayout, linearLayout2, linearLayout3, kidsWatchHeadComponent, inputPanelLinearLayout, relativeLayout, weImageView, button, weImageView2, textView, checkBox, relativeLayout2);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
