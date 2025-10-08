package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class j4 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MenuItem f96787a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f96788b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f96789c;

    public j4(MenuItem menuItem, Activity activity, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f96787a = menuItem;
        this.f96788b = activity;
        this.f96789c = i1Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ah0.v.V(new i4(this.f96787a, this.f96788b, bitmap, this.f96789c));
        }
    }
}
