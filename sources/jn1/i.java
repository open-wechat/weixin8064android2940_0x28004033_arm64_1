package jn1;

import android.view.MenuItem;
import com.tencent.mm.plugin.cast.ui.ScreenCastActivity;
import tw4.t4;

/* loaded from: classes3.dex */
public final class i implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScreenCastActivity f281396d;

    public i(ScreenCastActivity screenCastActivity) {
        this.f281396d = screenCastActivity;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            int i17 = ScreenCastActivity.f90106r;
            ScreenCastActivity screenCastActivity = this.f281396d;
            screenCastActivity.N6();
            screenCastActivity.initView();
        }
    }
}
