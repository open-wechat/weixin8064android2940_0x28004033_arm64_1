package tw4;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.MaxHeightScrollView;

/* loaded from: classes6.dex */
public class g3 extends com.tencent.mm.ui.widget.dialog.o3 {
    public final TextView L;
    public final TextView M;
    public final Button N;
    public final Button P;
    public final TextView Q;
    public final ImageView R;
    public final ImageView S;
    public boolean T;

    public g3(Context context) {
        super(context);
        this.T = false;
        i(R.layout.biv);
        this.L = (TextView) this.f198538g.findViewById(R.id.f43510ob2);
        this.M = (TextView) this.f198538g.findViewById(R.id.oad);
        this.N = (Button) this.f198538g.findViewById(R.id.kao);
        this.P = (Button) this.f198538g.findViewById(R.id.b5i);
        this.Q = (TextView) this.f198538g.findViewById(R.id.oae);
        MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) this.f198538g.findViewById(R.id.f43012mc2);
        this.S = (ImageView) this.f198538g.findViewById(R.id.ocb);
        if (maxHeightScrollView != null) {
            maxHeightScrollView.setVisibility(0);
            if (maxHeightScrollView.getContext() instanceof Activity) {
                DisplayMetrics displayMetrics = maxHeightScrollView.getContext().getResources().getDisplayMetrics();
                if (displayMetrics != null) {
                    maxHeightScrollView.setMaxHeight((int) (displayMetrics.heightPixels * 0.45f));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMHalfBottomTipsDoubleBtnDialog", "displayMetrics.heightPixels = " + displayMetrics.heightPixels, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMHalfBottomTipsDoubleBtnDialog", "displayMetrics is null", null);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMHalfBottomTipsDoubleBtnDialog", "display is null", null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMHalfBottomTipsDoubleBtnDialog", "scroll is null", null);
        }
        this.R = (ImageView) this.f198538g.findViewById(R.id.d9m);
    }
}
