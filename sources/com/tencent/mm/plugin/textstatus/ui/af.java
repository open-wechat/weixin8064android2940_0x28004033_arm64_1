package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes7.dex */
public final class af implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t54.k f163787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusRecentStatusView f163788e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f163789f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f163790g;

    public af(t54.k kVar, TextStatusRecentStatusView textStatusRecentStatusView, int i16, RecyclerView recyclerView) {
        this.f163787d = kVar;
        this.f163788e = textStatusRecentStatusView;
        this.f163789f = i16;
        this.f163790g = recyclerView;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        di5.a onRemoveListener;
        p64.r.f325408a.a(this.f163787d);
        TextStatusRecentStatusView textStatusRecentStatusView = this.f163788e;
        textStatusRecentStatusView.f163750g.remove(this.f163789f);
        androidx.recyclerview.widget.c2 adapter = this.f163790g.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        if (textStatusRecentStatusView.f163750g.isEmpty() && (onRemoveListener = textStatusRecentStatusView.getOnRemoveListener()) != null) {
            onRemoveListener.invoke();
        }
        o55.r rVar = textStatusRecentStatusView.f163753m;
        if (rVar != null) {
            rVar.a();
        }
    }
}
