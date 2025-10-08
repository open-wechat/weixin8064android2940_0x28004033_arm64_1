package lb2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;
import xd2.z;

/* loaded from: classes.dex */
public final class g implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f297355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f297356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f297357f;

    public g(i1 i1Var, k kVar, View view) {
        this.f297355d = i1Var;
        this.f297356e = kVar;
        this.f297357f = view;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        k kVar = this.f297356e;
        this.f297355d.r((TextView) ((oh5.n) kVar.f297368i).getValue(), false);
        TextView textView = (TextView) ((oh5.n) kVar.f297368i).getValue();
        z zVar = kVar.f297367h;
        textView.setText(zVar != null ? zVar.f422787d : null);
        View view = this.f297357f;
        g4Var.d(1, view.getContext().getResources().getColor(R.color.f35895oq), view.getContext().getResources().getString(R.string.dv6));
        g4Var.f(2, view.getContext().getResources().getString(R.string.dv5));
    }
}
