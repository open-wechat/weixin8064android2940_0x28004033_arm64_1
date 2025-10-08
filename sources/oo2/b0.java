package oo2;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;

/* loaded from: classes4.dex */
public final class b0 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsFinderVideoBackPreview f321177a;

    public b0(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        this.f321177a = snsFinderVideoBackPreview;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        SnsFinderVideoBackPreview snsFinderVideoBackPreview = this.f321177a;
        snsFinderVideoBackPreview.getThumbView().post(new a0((Bitmap) obj, snsFinderVideoBackPreview));
    }
}
