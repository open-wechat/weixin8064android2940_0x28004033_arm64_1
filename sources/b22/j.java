package b22;

import ah0.v;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes2.dex */
public final class j implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ String f11269a;

    /* renamed from: b */
    public final /* synthetic */ k f11270b;

    /* renamed from: c */
    public final /* synthetic */ ImageView f11271c;

    public j(String str, k kVar, ImageView imageView) {
        this.f11269a = str;
        this.f11270b = kVar;
        this.f11271c = imageView;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            v.V(new i(this.f11270b, this.f11271c));
            m2.j("Finder.FinderTopicCoverUIC", "[handleActivityProfileCover] [" + bitmap.getWidth() + ':' + bitmap.getHeight() + "] allocationByteCount=" + x8.e0(bitmap.getAllocationByteCount()) + " coverUrl=" + this.f11269a, null);
        }
    }
}
