package x15;

import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes3.dex */
public final class l implements q43.c {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f419455a;

    /* renamed from: b, reason: collision with root package name */
    public final q43.b f419456b;

    /* renamed from: c, reason: collision with root package name */
    public final List f419457c;

    /* renamed from: d, reason: collision with root package name */
    public final LifecycleScope f419458d;

    public l(AppCompatActivity activity, q43.b cacheManager) {
        o.g(activity, "activity");
        o.g(cacheManager, "cacheManager");
        this.f419455a = activity;
        this.f419456b = cacheManager;
        this.f419457c = new ArrayList();
        this.f419458d = new LifecycleScope("DiskImageLoaderImpl", activity, 1);
    }

    @Override // q43.c
    public void a(q43.f loadParam, q43.i callback) {
        o.g(loadParam, "loadParam");
        o.g(callback, "callback");
        loadParam.c();
        ((ArrayList) this.f419457c).add(us4.i.d(this.f419458d, null, new k(this, loadParam, callback, null), 1, null));
    }

    @Override // q43.c
    public Bitmap b(q43.f loadParam) {
        o.g(loadParam, "loadParam");
        loadParam.c();
        Bitmap bitmapB = this.f419456b.b(loadParam);
        if (bitmapB != null) {
            return bitmapB;
        }
        return null;
    }

    @Override // q43.c
    public void recycle() {
        Iterator it = this.f419457c.iterator();
        while (it.hasNext()) {
            o2.a((q2) it.next(), null, 1, null);
        }
    }
}
