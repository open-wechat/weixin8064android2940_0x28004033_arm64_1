package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import android.view.View;
import java.util.List;

/* loaded from: classes6.dex */
public final class u3 implements tw4.v4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f176741a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w3 f176742b;

    public u3(List list, w3 w3Var) {
        this.f176741a = list;
        this.f176742b = w3Var;
    }

    @Override // tw4.v4
    public final void a(MenuItem menuItem, View view) {
        Integer numValueOf = Integer.valueOf(menuItem.getItemId());
        List list = this.f176741a;
        if (list.contains(numValueOf)) {
            return;
        }
        list.add(Integer.valueOf(menuItem.getItemId()));
        this.f176742b.c("expose", menuItem);
    }
}
