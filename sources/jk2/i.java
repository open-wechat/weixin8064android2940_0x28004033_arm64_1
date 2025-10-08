package jk2;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class i implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeImageView f280566a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f280567b;

    public i(WeImageView weImageView, m0 m0Var) {
        this.f280566a = weImageView;
        this.f280567b = m0Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new h((Bitmap) obj, this.f280566a, this.f280567b));
    }
}
