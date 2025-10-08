package l0;

import android.view.MenuItem;

/* loaded from: classes12.dex */
public class y extends f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: e */
    public final /* synthetic */ z f294993e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        super(onMenuItemClickListener);
        this.f294993e = zVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        return ((MenuItem.OnMenuItemClickListener) this.f294880d).onMenuItemClick(this.f294993e.c(menuItem));
    }
}
