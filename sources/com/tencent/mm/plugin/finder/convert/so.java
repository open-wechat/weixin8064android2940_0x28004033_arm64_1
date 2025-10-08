package com.tencent.mm.plugin.finder.convert;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class so implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeImageView f98847a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98848b;

    public so(WeImageView weImageView, c75.s0 s0Var) {
        this.f98847a = weImageView;
        this.f98848b = s0Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new ro((Bitmap) obj, this.f98847a, this.f98848b));
    }
}
