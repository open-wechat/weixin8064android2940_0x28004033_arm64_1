package hz2;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchEntranceUI;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;

/* loaded from: classes12.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchEntranceUI f265822d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(KidsWatchEntranceUI kidsWatchEntranceUI) {
        super(0);
        this.f265822d = kidsWatchEntranceUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f265822d.findViewById(R.id.hr8);
        int i16 = R.id.gxl;
        KidsWatchHeadComponent kidsWatchHeadComponent = (KidsWatchHeadComponent) q5.b.a(viewFindViewById, R.id.gxl);
        if (kidsWatchHeadComponent != null) {
            RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
            ProgressBar progressBar = (ProgressBar) q5.b.a(viewFindViewById, R.id.l69);
            if (progressBar != null) {
                return new fz2.d(relativeLayout, kidsWatchHeadComponent, relativeLayout, progressBar);
            }
            i16 = R.id.l69;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
