package v70;

import android.graphics.Bitmap;
import bv4.n0;
import bv4.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.g;
import com.tencent.mm.pluginsdk.ui.t1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import rj.l;
import rt.a0;
import rt.c0;
import rt.e0;

@cv4.b
/* loaded from: classes7.dex */
public final class e extends w implements w70.e {

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f379578d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f379579e;

    /* renamed from: f, reason: collision with root package name */
    public final l f379580f = new l(15);

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap A6() {
        if (this.f379578d == null) {
            try {
                this.f379578d = j.c(a3.f181960a.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null));
            } catch (IOException e16) {
                m2.n("MicroMsg.RadarAvatarBitmapLoaderService", e16, "", new Object[0]);
            }
        }
        return this.f379578d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.pluginsdk.ui.p1
    public void Q4(t1 drawable) {
        o.g(drawable, "drawable");
        if (drawable instanceof e0) {
            ((com.tencent.mm.feature.avatar.w) ((a0) n0.c(a0.class))).getClass();
            b1.da().a((e0) drawable);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e0(String tag) {
        o.g(tag, "tag");
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e9(String tag, int i16, int i17, int i18) {
        o.g(tag, "tag");
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap loadBitmap(String tag) {
        o.g(tag, "tag");
        l lVar = this.f379580f;
        WeakReference weakReference = (WeakReference) lVar.get(tag);
        if (weakReference != null && weakReference.get() != null) {
            Object obj = weakReference.get();
            o.e(obj, "null cannot be cast to non-null type android.graphics.Bitmap");
            if (!((Bitmap) obj).isRecycled() && o.b(weakReference.get(), A6())) {
                return (Bitmap) weakReference.get();
            }
        }
        ((com.tencent.mm.feature.avatar.w) ((c0) n0.c(c0.class))).getClass();
        Bitmap bitmapA = g.a(tag);
        if (bitmapA != null && !bitmapA.isRecycled()) {
            Bitmap bitmapO0 = x.o0(bitmapA, false, bitmapA.getWidth() / 2);
            lVar.j(tag, new WeakReference(bitmapO0));
            return bitmapO0;
        }
        if (this.f379579e == null && A6() != null) {
            try {
                Bitmap bitmap = this.f379578d;
                o.d(bitmap);
                this.f379579e = x.o0(bitmap, false, bitmap.getWidth() / 2);
            } catch (Exception e16) {
                m2.n("MicroMsg.RadarAvatarBitmapLoaderService", e16, "", new Object[0]);
            }
        }
        return this.f379579e;
    }
}
