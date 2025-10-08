package qw4;

import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import tw4.g4;

/* loaded from: classes8.dex */
public class w extends t {

    /* renamed from: b */
    public final /* synthetic */ z f340770b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar) {
        super(zVar);
        this.f340770b = zVar;
    }

    @Override // qw4.t, qw4.y
    public View a() {
        z zVar = this.f340770b;
        View viewInflate = ad.b(zVar.f340773b).inflate(R.layout.st, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.a37)).setText(zVar.f340773b.getString(R.string.qn));
        return viewInflate;
    }

    @Override // qw4.y
    public void onCreateMMMenu(g4 g4Var) {
        g4Var.f(5, this.f340770b.f340773b.getString(R.string.nm));
    }

    @Override // qw4.t, qw4.y
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        super.onMMMenuItemSelected(menuItem, i16);
    }
}
