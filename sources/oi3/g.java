package oi3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.filter.PhotoFilterPlugin;

/* loaded from: classes6.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PhotoFilterPlugin f319990d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f319991e;

    public g(PhotoFilterPlugin photoFilterPlugin, Bitmap bitmap) {
        this.f319990d = photoFilterPlugin;
        this.f319991e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        PhotoFilterPlugin photoFilterPlugin = this.f319990d;
        for (d dVar : photoFilterPlugin.getItemViews()) {
            if (!dVar.f319986f) {
                yd0.c cVar = yd0.c.f434831a;
                Bitmap bitmap = this.f319991e;
                cVar.d(bitmap);
                int iF = is4.a.f(photoFilterPlugin.getContext(), R.dimen.dn);
                int iF2 = is4.a.f(photoFilterPlugin.getContext(), R.dimen.dn);
                if (bitmap.getWidth() > bitmap.getHeight()) {
                    iF = (int) ((bitmap.getWidth() / bitmap.getHeight()) * iF2);
                } else if (bitmap.getWidth() < bitmap.getHeight()) {
                    iF2 = (int) ((bitmap.getHeight() / bitmap.getWidth()) * iF);
                }
                photoFilterPlugin.post(new f(dVar, cVar.b(bitmap, dVar.f319982b, iF, iF2, photoFilterPlugin.getDefaultWeight())));
            }
        }
    }
}
