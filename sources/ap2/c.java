package ap2;

import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.t4;

/* loaded from: classes6.dex */
public final class c implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f8494d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8495e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f8496f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f8497g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i1 f8498h;

    public c(w wVar, int i16, TextView textView, View view, i1 i1Var) {
        this.f8494d = wVar;
        this.f8495e = i16;
        this.f8496f = textView;
        this.f8497g = view;
        this.f8498h = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        w wVar = this.f8494d;
        int i17 = wVar.f8570i;
        i1 i1Var = this.f8498h;
        View view = this.f8497g;
        TextView textView = this.f8496f;
        int i18 = this.f8495e;
        if (itemId == i17) {
            ((r) wVar.f8566e.get(i18)).f8557b.f8559a = true;
            textView.setText(view.getContext().getResources().getString(R.string.ejt));
            i1Var.t();
        } else if (itemId == wVar.f8571m) {
            ((r) wVar.f8566e.get(i18)).f8557b.f8559a = false;
            textView.setText(view.getContext().getResources().getString(R.string.ejr));
            i1Var.t();
        }
    }
}
