package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuItem f96758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f96759e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f96760f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f96761g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(MenuItem menuItem, Activity activity, Bitmap bitmap, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        super(0);
        this.f96758d = menuItem;
        this.f96759e = activity;
        this.f96760f = bitmap;
        this.f96761g = i1Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f96758d.setIcon(new BitmapDrawable(this.f96759e.getResources(), this.f96760f));
        boolean z16 = false;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f96761g;
        if (i1Var != null) {
            Context context = i1Var.f198460h;
            if ((context == null || ((context instanceof Activity) && (((Activity) context).isFinishing() || ((Activity) i1Var.f198460h).isDestroyed()))) ? false : true) {
                z16 = true;
            }
        }
        if (z16) {
            i1Var.j();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "addSameStyleMenu fail,context invalid!", null);
        }
        return oh5.f0.f319900a;
    }
}
