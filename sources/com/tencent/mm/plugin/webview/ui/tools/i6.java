package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import android.view.View;
import java.util.List;

/* loaded from: classes6.dex */
public class i6 implements tw4.v4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f174783a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f174784b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f174785c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a6 f174786d;

    public i6(a6 a6Var, List list, int i16, int i17) {
        this.f174786d = a6Var;
        this.f174783a = list;
        this.f174784b = i16;
        this.f174785c = i17;
    }

    @Override // tw4.v4
    public void a(MenuItem menuItem, View view) {
        Integer numValueOf = Integer.valueOf(menuItem.getItemId());
        List list = this.f174783a;
        if (list.contains(numValueOf)) {
            return;
        }
        int i16 = this.f174784b + 1;
        this.f174786d.Y(menuItem.getItemId(), this.f174785c, i16, com.tencent.mm.plugin.webview.model.n5.EXPOSE);
        list.add(Integer.valueOf(menuItem.getItemId()));
    }
}
