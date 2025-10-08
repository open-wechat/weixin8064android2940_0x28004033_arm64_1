package com.tencent.mm.plugin.webview.ui.tools;

import android.view.ContextMenu;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class n6 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f175794d;

    public n6(a6 a6Var, ArrayList arrayList) {
        this.f175794d = arrayList;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Iterator it = this.f175794d.iterator();
        while (it.hasNext()) {
            contextMenu.add((String) it.next());
        }
    }
}
