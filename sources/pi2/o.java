package pi2;

import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.order.ui.FinderLiveOrderUI;
import tw4.t4;

/* loaded from: classes3.dex */
public final class o implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOrderUI f327495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f327496e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f327497f;

    public o(FinderLiveOrderUI finderLiveOrderUI, String str, String str2) {
        this.f327495d = finderLiveOrderUI;
        this.f327496e = str;
        this.f327497f = str2;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        FinderLiveOrderUI finderLiveOrderUI = this.f327495d;
        if (itemId == 0) {
            TextView textView = finderLiveOrderUI.f115333v;
            if (textView == null) {
                kotlin.jvm.internal.o.o("filterTitle");
                throw null;
            }
            textView.setText(finderLiveOrderUI.getContext().getResources().getString(R.string.esq));
            FinderLiveOrderUI.U6(finderLiveOrderUI, "");
            return;
        }
        if (menuItem.getItemId() == 1) {
            TextView textView2 = finderLiveOrderUI.f115333v;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("filterTitle");
                throw null;
            }
            textView2.setText(this.f327496e);
            FinderLiveOrderUI.U6(finderLiveOrderUI, this.f327497f);
        }
    }
}
