package hz2;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchLoginFirstChooseHelpUI;

/* loaded from: classes12.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchLoginFirstChooseHelpUI f265840d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(KidsWatchLoginFirstChooseHelpUI kidsWatchLoginFirstChooseHelpUI) {
        super(0);
        this.f265840d = kidsWatchLoginFirstChooseHelpUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f265840d.findViewById(R.id.hr_);
        int i16 = R.id.b75;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.b75);
        if (linearLayout != null) {
            i16 = R.id.gxl;
            KidsWatchHeadComponent kidsWatchHeadComponent = (KidsWatchHeadComponent) q5.b.a(viewFindViewById, R.id.gxl);
            if (kidsWatchHeadComponent != null) {
                RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
                i16 = R.id.o00;
                TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.o00);
                if (textView != null) {
                    return new fz2.f(relativeLayout, linearLayout, kidsWatchHeadComponent, relativeLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
