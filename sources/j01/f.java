package j01;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import tw4.t4;

/* loaded from: classes9.dex */
public final class f implements t4 {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f275269d;

    public f(AppCompatActivity appCompatActivity) {
        this.f275269d = appCompatActivity;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        h.a(h.f275271a, this.f275269d, menuItem.getItemId());
    }
}
