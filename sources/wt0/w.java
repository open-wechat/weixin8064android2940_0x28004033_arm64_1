package wt0;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public abstract class w implements u {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f417043d;

    /* renamed from: e, reason: collision with root package name */
    public final b f417044e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f417046g = false;

    /* renamed from: f, reason: collision with root package name */
    public final String f417045f = "ImageView";

    public w(ImageView imageView, b bVar, String str, e0 e0Var, c cVar) {
        this.f417043d = new WeakReference(imageView);
        this.f417044e = bVar;
    }

    @Override // wt0.u
    public void b() {
        ImageView imageView = (ImageView) this.f417043d.get();
        if (imageView != null) {
            ((ConcurrentHashMap) this.f417044e.f416996c).remove(Integer.valueOf(imageView.hashCode()));
        }
    }

    @Override // wt0.i0
    public String key() {
        return this.f417045f;
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        WeakReference weakReference = this.f417043d;
        ImageView imageView = (ImageView) weakReference.get();
        if (imageView != null) {
            ((ConcurrentHashMap) this.f417044e.f416996c).remove(Integer.valueOf(imageView.hashCode()));
        }
        ImageView imageView2 = (ImageView) weakReference.get();
        this.f417046g = true;
        if (imageView2 != null) {
            if (!x3.e()) {
                m2.m("Luggage.AppBrandSimpleImageLoader", "onBitmapLoaded invoke in non-main thread!!!", new Object[0]);
            }
            imageView2.setImageDrawable(new p0(imageView2.getResources(), bitmap));
        }
    }
}
