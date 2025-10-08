package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f107050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n6 f107051e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(Bitmap bitmap, n6 n6Var) {
        super(0);
        this.f107050d = bitmap;
        this.f107051e = n6Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        n6 n6Var = this.f107051e;
        Bitmap bitmap = this.f107050d;
        if (bitmap != null) {
            n6Var.f107519q.setLayerPaint(null);
            n6Var.f107519q.setImageBitmap(bitmap);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(n6Var.f107518p, "updateCheerIcon resource is null!", null);
            n6Var.A = null;
            ViewGroup viewGroup = n6Var.f3734d;
            Drawable drawable = viewGroup.getContext().getResources().getDrawable(R.raw.icons_filled_call_good);
            com.tencent.mm.ui.gk.f(drawable, viewGroup.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            n6Var.f107519q.setImageDrawable(drawable);
        }
        return oh5.f0.f319900a;
    }
}
