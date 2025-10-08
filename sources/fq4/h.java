package fq4;

import android.view.MenuItem;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f232860d;

    public h(i iVar) {
        this.f232860d = iVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f232860d.getActivity().finish();
        return true;
    }
}
