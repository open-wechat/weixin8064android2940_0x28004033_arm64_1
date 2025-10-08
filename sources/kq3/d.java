package kq3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import jq3.v;
import jq3.z;
import lq3.h;
import r20.e;
import rj.k;
import s20.f;
import yy0.o0;
import yy0.r0;
import yy0.w0;

/* loaded from: classes9.dex */
public class d extends BitmapDrawable implements r0 {

    /* renamed from: m */
    public static final Paint f293631m;

    /* renamed from: n */
    public static Bitmap f293632n;

    /* renamed from: d */
    public int f293633d;

    /* renamed from: e */
    public String f293634e;

    /* renamed from: f */
    public String f293635f;

    /* renamed from: g */
    public final ImageView f293636g;

    /* renamed from: h */
    public o0 f293637h;

    /* renamed from: i */
    public final int f293638i;

    static {
        Paint paint = new Paint();
        f293631m = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
    }

    public d(ImageView imageView, String str, int i16) {
        super(imageView.getResources(), a(imageView, i16));
        this.f293638i = -1;
        this.f293636g = imageView;
        this.f293635f = str;
        this.f293638i = i16;
        invalidateSelf();
        ((e) ((f) n0.c(f.class))).aa(this);
    }

    public static Bitmap a(View view, int i16) {
        if (view == null) {
            return f293632n;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Bitmap bitmap = f293632n;
        if (bitmap == null || bitmap.getWidth() != measuredWidth) {
            try {
                if (i16 > 0) {
                    f293632n = x.G0(view.getResources().getDrawable(i16));
                } else {
                    f293632n = j.c(a3.f181960a.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null));
                }
                if (f293632n.getWidth() != measuredWidth && measuredWidth > 0 && measuredHeight > 0) {
                    f293632n = Bitmap.createScaledBitmap(f293632n, measuredWidth, measuredHeight, true);
                }
            } catch (IOException e16) {
                m2.n("MicroMsg.ShakeAvatarDrawable", e16, "", new Object[0]);
            }
        }
        return f293632n;
    }

    public static String b(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.ShakeAvatarDrawable", "getStoragePath: but url is null", null);
            return null;
        }
        String strC = v.c();
        if (!x8.K0(strC)) {
            return String.format("%s/%s", strC, k.g(str.getBytes()));
        }
        m2.s("MicroMsg.ShakeAvatarDrawable", "getStoragePath, but save dir is null", null);
        return null;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        m2.j("MicroMsg.ShakeAvatarDrawable", "type[%d] notifyKey[%s] albumUrl[%s]", Integer.valueOf(this.f293633d), str, this.f293634e);
        o0 o0Var = this.f293637h;
        if (o0Var == null || !str.equals(o0Var.d())) {
            return;
        }
        int i16 = this.f293633d;
        if (4 == i16 || (z.d(i16) && 6 != this.f293633d)) {
            this.f293636g.post(new b(this, bitmap));
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmapD;
        m2.j("MicroMsg.ShakeAvatarDrawable", "album username[%s], url[%s], type[%d], attr[%s]", this.f293635f, this.f293634e, Integer.valueOf(this.f293633d), toString());
        int i16 = this.f293633d;
        if (4 == i16 || (z.d(i16) && 6 != this.f293633d)) {
            int i17 = this.f293633d;
            if (4 == i17) {
                this.f293637h = new c(this.f293634e);
                f fVar = (f) n0.c(f.class);
                o0 o0Var = this.f293637h;
                ((e) fVar).getClass();
                bitmapD = w0.d(o0Var);
            } else if (!z.d(i17) || 6 == this.f293633d) {
                bitmapD = null;
            } else {
                this.f293637h = new h(this.f293634e);
                f fVar2 = (f) n0.c(f.class);
                o0 o0Var2 = this.f293637h;
                ((e) fVar2).getClass();
                bitmapD = w0.d(o0Var2);
            }
            if (bitmapD == null || bitmapD.isRecycled()) {
                m2.j("MicroMsg.ShakeAvatarDrawable", "bm is null or recycled, album url[%s]", this.f293634e);
                bitmapD = a(this.f293636g, this.f293638i);
            }
            if (bitmapD != null) {
                canvas.drawBitmap(bitmapD, (Rect) null, getBounds(), f293631m);
            }
        }
    }
}
