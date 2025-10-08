package jk2;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class k implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeImageView f280578a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m0 f280579b;

    public k(WeImageView weImageView, m0 m0Var) {
        this.f280578a = weImageView;
        this.f280579b = m0Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new j((Bitmap) obj, this.f280578a, this.f280579b));
    }
}
