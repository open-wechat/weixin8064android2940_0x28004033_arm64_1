package nj0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x;
import fj0.h;
import mj0.n;
import rj0.g;

/* loaded from: classes10.dex */
public class e extends d {

    /* renamed from: d */
    public final boolean f311843d;

    /* renamed from: e */
    public final float f311844e;

    public e(boolean z16, float f16) {
        this.f311843d = z16;
        this.f311844e = f16;
    }

    @Override // jj0.k
    public g a(n nVar, h hVar, g gVar) {
        Bitmap bitmapO0 = (Bitmap) gVar.f346459a;
        if (this.f311843d) {
            int width = bitmapO0.getWidth();
            int height = bitmapO0.getHeight();
            float f16 = this.f311844e;
            if (width == height) {
                bitmapO0 = x.o0(bitmapO0, false, bitmapO0.getWidth() * f16);
            } else {
                int iMin = Math.min(bitmapO0.getWidth(), bitmapO0.getHeight());
                if (iMin <= 0) {
                    iMin = Math.max(bitmapO0.getWidth(), bitmapO0.getHeight());
                }
                bitmapO0 = x.o0(x.f0(bitmapO0, iMin, iMin, true), false, iMin * f16);
            }
        }
        return new g(bitmapO0);
    }

    @Override // jj0.k
    public String b(String str) {
        return "_round_" + this.f311844e + "_";
    }
}
