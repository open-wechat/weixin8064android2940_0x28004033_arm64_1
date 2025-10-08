package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s30 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f113114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v30 f113115e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f113116f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s30(Bitmap bitmap, v30 v30Var, di5.l lVar) {
        super(0);
        this.f113114d = bitmap;
        this.f113115e = v30Var;
        this.f113116f = lVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        di5.l lVar = this.f113116f;
        v30 v30Var = this.f113115e;
        Bitmap bitmap = this.f113114d;
        if (bitmap != null) {
            v30Var.f113380v.setLayerPaint(null);
            v30Var.f113380v.setImageBitmap(bitmap);
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(v30Var.f113376r, "updateCheerIcon resource is null!", null);
            v30Var.f113380v.setImageDrawable(com.tencent.mm.ui.gk.e(v30Var.f3734d.getContext(), R.raw.icons_filled_call_good, v30Var.H));
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
        }
        return oh5.f0.f319900a;
    }
}
