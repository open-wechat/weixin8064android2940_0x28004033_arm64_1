package ld2;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes.dex */
public final class r2 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f297782a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f297783b;

    public r2(View view, String str) {
        this.f297782a = view;
        this.f297783b = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new q2((Bitmap) obj, this.f297782a, this.f297783b));
    }
}
