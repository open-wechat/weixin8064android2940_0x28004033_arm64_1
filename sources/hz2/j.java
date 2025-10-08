package hz2;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginCardChooseUI;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchLoginCardChooseUI f265832d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(KidsWatchLoginCardChooseUI kidsWatchLoginCardChooseUI) {
        super(0);
        this.f265832d = kidsWatchLoginCardChooseUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f265832d.findViewById(R.id.hr7);
        int i16 = R.id.atb;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.atb);
        if (linearLayout != null) {
            i16 = R.id.atc;
            View viewA = q5.b.a(viewFindViewById, R.id.atc);
            if (viewA != null) {
                i16 = R.id.b75;
                LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewFindViewById, R.id.b75);
                if (linearLayout2 != null) {
                    i16 = R.id.gxl;
                    KidsWatchHeadComponent kidsWatchHeadComponent = (KidsWatchHeadComponent) q5.b.a(viewFindViewById, R.id.gxl);
                    if (kidsWatchHeadComponent != null) {
                        i16 = R.id.hdb;
                        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) q5.b.a(viewFindViewById, R.id.hdb);
                        if (inputPanelLinearLayout != null) {
                            RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
                            i16 = R.id.mc5;
                            ScrollView scrollView = (ScrollView) q5.b.a(viewFindViewById, R.id.mc5);
                            if (scrollView != null) {
                                i16 = R.id.nsx;
                                TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.nsx);
                                if (textView != null) {
                                    return new fz2.c(relativeLayout, linearLayout, viewA, linearLayout2, kidsWatchHeadComponent, inputPanelLinearLayout, relativeLayout, scrollView, textView);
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
