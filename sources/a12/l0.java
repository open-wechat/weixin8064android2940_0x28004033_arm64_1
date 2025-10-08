package a12;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.MaxHeightFrameLayout;
import com.tencent.mm.plugin.fav.ui.o7;
import com.tencent.mm.plugin.fav.ui.q7;
import com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class l0 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ View.OnFocusChangeListener f474d;

    /* renamed from: e */
    public final /* synthetic */ FavTopTagPanel f475e;

    public l0(View.OnFocusChangeListener onFocusChangeListener, FavTopTagPanel favTopTagPanel) {
        this.f474d = onFocusChangeListener;
        this.f475e = favTopTagPanel;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        View.OnFocusChangeListener onFocusChangeListener = this.f474d;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
        StringBuilder sb6 = new StringBuilder("core editTextView onFocus change = ");
        sb6.append(z16);
        sb6.append(", panelChange = ");
        FavTopTagPanel favTopTagPanel = this.f475e;
        sb6.append(favTopTagPanel.f95877p1);
        m2.j("MicroMsg.FavTopTagPanel", sb6.toString(), null);
        if (z16) {
            if (!favTopTagPanel.f95877p1) {
                favTopTagPanel.getEditTextView().setCursorVisible(true);
            }
            favTopTagPanel.f95877p1 = false;
        } else {
            favTopTagPanel.f();
        }
        b0 b0Var = favTopTagPanel.T;
        if (b0Var != null) {
            m2.j("MicroMsg.FavTopFilter", "[onFocusChange] hasFocus = " + z16, null);
            q7 q7Var = ((o7) b0Var).f95633a;
            if (!z16) {
                q7Var.c();
                return;
            }
            if (q7Var.f95684k.getVisibility() == 0) {
                MaxHeightFrameLayout maxHeightFrameLayout = q7Var.f95686m;
                if (maxHeightFrameLayout != null) {
                    maxHeightFrameLayout.startAnimation(q7.b(q7Var));
                } else {
                    kotlin.jvm.internal.o.o("mFlRvContains");
                    throw null;
                }
            }
        }
    }
}
