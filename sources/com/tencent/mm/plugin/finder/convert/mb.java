package com.tencent.mm.plugin.finder.convert;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class mb implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeImageView f98326a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98327b;

    public mb(WeImageView weImageView, c75.s0 s0Var) {
        this.f98326a = weImageView;
        this.f98327b = s0Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new lb((Bitmap) obj, this.f98326a, this.f98327b));
    }
}
