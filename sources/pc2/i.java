package pc2;

import ah0.v;
import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import mj0.n;

/* loaded from: classes.dex */
public final class i implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeImageView f326532a;

    public i(WeImageView weImageView) {
        this.f326532a = weImageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, n nVar, Object obj) {
        v.V(new h((Bitmap) obj, this.f326532a));
    }
}
