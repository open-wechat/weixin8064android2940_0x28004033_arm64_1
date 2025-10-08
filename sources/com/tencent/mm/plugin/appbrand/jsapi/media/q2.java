package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class q2 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f77150d;

    public q2(c3 c3Var, Context context) {
        this.f77150d = context;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Context context = this.f77150d;
        contextMenu.add(0, 1, 0, context.getString(R.string.f46378u4));
        contextMenu.add(0, 2, 1, context.getString(R.string.f46386uc));
    }
}
