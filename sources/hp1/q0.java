package hp1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.edittext.PasterEditText;
import wq4.g45;

/* loaded from: classes6.dex */
public class q0 implements ep1.w {

    /* renamed from: a */
    public final /* synthetic */ CollectMainUI f264054a;

    public q0(CollectMainUI collectMainUI) {
        this.f264054a = collectMainUI;
    }

    @Override // ep1.w
    public void a(View view, int i16) {
        CollectMainUI collectMainUI = this.f264054a;
        View view2 = collectMainUI.K1;
        if (view2 != null) {
            ((LinearLayout) collectMainUI.K1.findViewById(R.id.c3j)).setVisibility(4);
            ((LinearLayout) collectMainUI.K1.findViewById(R.id.c3h)).setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kdy, ((TextView) collectMainUI.K1.findViewById(R.id.c3m)).getText()));
        }
        ((LinearLayout) view.findViewById(R.id.c3j)).setVisibility(0);
        if (i16 == collectMainUI.M1.f413668f.size()) {
            collectMainUI.V1 = true;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.c3l);
            linearLayout.setVisibility(0);
            PasterEditText pasterEditText = (PasterEditText) linearLayout.findViewById(R.id.c3k);
            pasterEditText.postDelayed(new o0(this, pasterEditText), 50L);
            collectMainUI.J1.b(!x8.K0(pasterEditText.getText().toString()));
            if (!collectMainUI.U1) {
                collectMainUI.T1 = collectMainUI.J1.f198538g.getMeasuredHeight();
            }
        } else {
            collectMainUI.V1 = false;
            View view3 = collectMainUI.K1;
            if (view3 != null) {
                LinearLayout linearLayout2 = (LinearLayout) view3.findViewById(R.id.c3l);
                if (linearLayout2.getVisibility() == 0) {
                    linearLayout2.setVisibility(8);
                    linearLayout2.clearFocus();
                    linearLayout2.postDelayed(new p0(this), 200L);
                }
                ((LinearLayout) view.findViewById(R.id.c3h)).setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kdz, collectMainUI.O1));
            }
            collectMainUI.J1.b(true);
            collectMainUI.O1 = ((g45) collectMainUI.M1.f413668f.get(i16)).f399619d;
            if (!collectMainUI.U1) {
                collectMainUI.S1 = collectMainUI.J1.f198538g.getMeasuredHeight();
            }
        }
        collectMainUI.K1 = view;
    }
}
