package iz2;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegRebindUI;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.RoundCornerImageView;

/* loaded from: classes12.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegRebindUI f275202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(KidsWatchRegRebindUI kidsWatchRegRebindUI) {
        super(0);
        this.f275202d = kidsWatchRegRebindUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f275202d.findViewById(R.id.hre);
        int i16 = R.id.atb;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.atb);
        if (linearLayout != null) {
            i16 = R.id.b75;
            LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.b75);
            if (linearLayout2 != null) {
                i16 = R.id.bei;
                Button button = (Button) q5.b.a(viewFindViewById, R.id.bei);
                if (button != null) {
                    i16 = R.id.gxl;
                    KidsWatchHeadComponent kidsWatchHeadComponent = (KidsWatchHeadComponent) q5.b.a(viewFindViewById, R.id.gxl);
                    if (kidsWatchHeadComponent != null) {
                        i16 = R.id.hdb;
                        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) q5.b.a(viewFindViewById, R.id.hdb);
                        if (inputPanelLinearLayout != null) {
                            RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
                            i16 = R.id.ht2;
                            RoundCornerImageView roundCornerImageView = (RoundCornerImageView) q5.b.a(viewFindViewById, R.id.ht2);
                            if (roundCornerImageView != null) {
                                i16 = R.id.ht3;
                                TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.ht3);
                                if (textView != null) {
                                    i16 = R.id.lku;
                                    Button button2 = (Button) q5.b.a(viewFindViewById, R.id.lku);
                                    if (button2 != null) {
                                        return new fz2.j(relativeLayout, linearLayout, linearLayout2, button, kidsWatchHeadComponent, inputPanelLinearLayout, relativeLayout, roundCornerImageView, textView, button2);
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
