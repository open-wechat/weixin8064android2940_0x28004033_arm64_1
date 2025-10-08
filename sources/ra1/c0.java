package ra1;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.h4;

/* loaded from: classes6.dex */
public final class c0 implements wt0.u {

    /* renamed from: d */
    public final /* synthetic */ h4 f343724d;

    /* renamed from: e */
    public final /* synthetic */ r0 f343725e;

    public c0(h4 h4Var, r0 r0Var) {
        this.f343724d = h4Var;
        this.f343725e = r0Var;
    }

    @Override // wt0.u
    public void b() {
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return zc1.l0.a(this);
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        if (bitmap == null) {
            m2.s("MicroMsg.AppBrand.GridBottomSheetEnhanceLogic", "onBitmapLoaded, bitmap is null", null);
        } else {
            this.f343724d.e(new BitmapDrawable(this.f343725e.d(bitmap)), 0);
        }
    }
}
