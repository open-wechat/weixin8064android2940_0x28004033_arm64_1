package ri4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.davemorrissey.labs.subscaleview.view.ImageSource;
import com.tencent.mm.sdk.platformtools.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.WxImageView;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.q;
import oh5.f0;
import wk5.i0;

/* loaded from: classes3.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f346402d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f346403e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, k kVar) {
        super(0);
        this.f346402d = str;
        this.f346403e = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        String strC = si4.b.f356657a.c(this.f346402d);
        m2.j("MicroMsg.CircleToSearchPreviewUIC", "setImage >> ".concat(strC), null);
        boolean zK = w6.k(strC);
        k kVar = this.f346403e;
        if (zK && !i0.l(strC, ".temp", false)) {
            m2.j("MicroMsg.CircleToSearchPreviewUIC", "setImage >> is set", null);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            Bitmap bitmapD = com.tencent.mm.graphics.e.d(strC, options);
            if (bitmapD != null) {
                bitmapD.recycle();
            }
            int iA = l.a(strC);
            kVar.J3().setVisibility(0);
            kVar.J3().setOrientation(iA);
            WxImageView wxImageViewJ3 = kVar.J3();
            int i16 = options.outWidth;
            int i17 = options.outHeight;
            wxImageViewJ3.f64221h = i16;
            wxImageViewJ3.f64222i = i17;
            kVar.J3().i();
            kVar.J3().t(strC, ImageSource.uri(strC));
        } else if (i0.l(strC, ".temp", false)) {
            m2.j("MicroMsg.CircleToSearchPreviewUIC", "path: " + strC + " is error", null);
            kVar.J3().setVisibility(8);
        } else {
            m2.j("MicroMsg.CircleToSearchPreviewUIC", "path: " + strC + " is no exist", null);
            kVar.J3().setVisibility(8);
        }
        return f0.f319900a;
    }
}
