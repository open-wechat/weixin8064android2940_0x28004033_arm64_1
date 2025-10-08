package com.tencent.mm.plugin.finder.convert;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class lb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f98258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeImageView f98259e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98260f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb(Bitmap bitmap, WeImageView weImageView, c75.s0 s0Var) {
        super(0);
        this.f98258d = bitmap;
        this.f98259e = weImageView;
        this.f98260f = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f98258d;
        if (bitmap != null) {
            WeImageView weImageView = this.f98259e;
            weImageView.setLayerPaint(null);
            weImageView.setIconColor(0);
            weImageView.setImageBitmap(bitmap);
            weImageView.setIconColor(is4.a.d(this.f98260f.f20431e, R.color.f36083u6));
        }
        return oh5.f0.f319900a;
    }
}
