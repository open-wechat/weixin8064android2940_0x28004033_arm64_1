package s54;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageView f351981d;

    /* renamed from: e */
    public final /* synthetic */ int f351982e;

    /* renamed from: f */
    public final /* synthetic */ Bitmap f351983f;

    /* renamed from: g */
    public final /* synthetic */ b64.f f351984g;

    /* renamed from: h */
    public final /* synthetic */ WeakReference f351985h;

    /* renamed from: i */
    public final /* synthetic */ String f351986i;

    /* renamed from: m */
    public final /* synthetic */ a f351987m;

    public c(ImageView imageView, int i16, Bitmap bitmap, b64.f fVar, WeakReference weakReference, String str, a aVar) {
        this.f351981d = imageView;
        this.f351982e = i16;
        this.f351983f = bitmap;
        this.f351984g = fVar;
        this.f351985h = weakReference;
        this.f351986i = str;
        this.f351987m = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (kotlin.jvm.internal.o.b(this.f351981d.getTag(R.id.d41), Integer.valueOf(this.f351982e))) {
            u.i(u.f352096a, this.f351981d, this.f351983f, this.f351984g.J0(), (Context) this.f351985h.get(), 0.0f, this.f351986i, 16, null);
            a aVar = this.f351987m;
            if (aVar != null) {
                ((h) aVar).a();
            }
        }
    }
}
