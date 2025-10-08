package j43;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.a3;
import tw4.t4;

/* loaded from: classes7.dex */
public class w implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f276785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f276786e;

    public w(k0 k0Var, j0 j0Var) {
        this.f276786e = k0Var;
        this.f276785d = j0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            com.tencent.mm.sdk.platformtools.b0.d(a3.f181960a, this.f276786e.f276714v, this.f276785d.f276696c.getText(), null);
        }
    }
}
