package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.view.MenuItem;
import java.util.List;
import tw4.t4;

/* loaded from: classes.dex */
public final class t implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f89143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f89144e;

    public t(List list, di5.a aVar) {
        this.f89143d = list;
        this.f89144e = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ((a) this.f89143d.get(i16)).f88675b.invoke();
        this.f89144e.invoke();
    }
}
