package tn2;

import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class g implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f366004d;

    public g(n nVar) {
        this.f366004d = nVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        WeImageView weImageView = this.f366004d.f366023g;
        if (weImageView != null) {
            weImageView.s(R.raw.arrow_down_regular, R.color.abw);
        }
    }
}
