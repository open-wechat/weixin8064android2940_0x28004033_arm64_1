package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;
import android.widget.ListAdapter;
import com.tencent.mm.ui.base.AuthorizeItemListView;

/* loaded from: classes6.dex */
public class p6 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v6 f177333d;

    public p6(v6 v6Var) {
        this.f177333d = v6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        AuthorizeItemListView authorizeItemListView = this.f177333d.f177414c;
        if (authorizeItemListView != null) {
            authorizeItemListView.setAdapter((ListAdapter) null);
        }
    }
}
