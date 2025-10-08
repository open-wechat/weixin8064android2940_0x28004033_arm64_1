package dz0;

import android.graphics.Bitmap;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class f8 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeImageView f217165a;

    public f8(WeImageView weImageView) {
        this.f217165a = weImageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        ah0.v.V(new e8((Bitmap) obj, this.f217165a));
    }
}
