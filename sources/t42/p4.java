package t42;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class p4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f361158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f361159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f361160f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f361161g;

    public p4(t4 t4Var, BaseFinderFeed baseFinderFeed, String str, View view) {
        this.f361158d = t4Var;
        this.f361159e = baseFinderFeed;
        this.f361160f = str;
        this.f361161g = view;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            s4.a(this.f361158d, this.f361159e, this.f361160f, this.f361161g);
        }
    }
}
