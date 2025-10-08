package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.MenuItem;
import android.widget.ImageView;
import java.util.List;

/* loaded from: classes3.dex */
public class t2 implements tw4.j4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f174613a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x2 f174614b;

    public t2(x2 x2Var, List list) {
        this.f174614b = x2Var;
        this.f174613a = list;
    }

    @Override // tw4.j4
    public void a(ImageView imageView, ImageView imageView2, MenuItem menuItem) {
        vu0.a.b().h(((mh4.c2) this.f174613a.get(menuItem.getItemId())).f305051a, imageView, this.f174614b.f174662b);
    }
}
