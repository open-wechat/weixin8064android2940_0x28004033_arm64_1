package com.tencent.mm.plugin.finder.view;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class sa implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeImageView f124995a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f124996b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f124997c;

    public sa(WeImageView weImageView, int i16, String str) {
        this.f124995a = weImageView;
        this.f124996b = i16;
        this.f124997c = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new ra((Bitmap) obj, this.f124995a, this.f124996b, this.f124997c));
    }
}
