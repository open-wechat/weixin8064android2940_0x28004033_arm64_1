package qa2;

import android.view.MenuItem;
import com.tencent.mm.ui.widget.dialog.i1;
import kotlin.jvm.internal.h0;
import tw4.t4;

/* loaded from: classes3.dex */
public final class h implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f334066d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f334067e;

    public h(int i16, h0 h0Var, di5.a aVar) {
        this.f334066d = h0Var;
        this.f334067e = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            i1 i1Var = (i1) this.f334066d.f292782d;
            if (i1Var != null) {
                i1Var.t();
            }
            this.f334067e.invoke();
        }
    }
}
