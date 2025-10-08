package sm1;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;
import tw4.t4;

/* loaded from: classes4.dex */
public final class h1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f357356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f357357f;

    public h1(HistoryCardListUI historyCardListUI, a aVar, int i16) {
        this.f357355d = historyCardListUI;
        this.f357356e = aVar;
        this.f357357f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        int i17 = HistoryCardListUI.f90041s;
        HistoryCardListUI historyCardListUI = this.f357355d;
        historyCardListUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) historyCardListUI.getContext(), 1, true);
        TextView textView = new TextView(historyCardListUI.getContext());
        textView.setText(historyCardListUI.getString(R.string.asv));
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(historyCardListUI.getResources().getColor(R.color.t_));
        textView.setGravity(17);
        int dimensionPixelSize = historyCardListUI.getResources().getDimensionPixelSize(R.dimen.f36550dv);
        int dimensionPixelSize2 = historyCardListUI.getResources().getDimensionPixelSize(R.dimen.f36506cn);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        i1Var.r(textView, false);
        i1Var.f198461i = new d1(historyCardListUI);
        i1Var.f198469q = new e1(historyCardListUI, this.f357356e, this.f357357f);
        i1Var.u();
    }
}
