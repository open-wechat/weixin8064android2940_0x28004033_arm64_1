package gf0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.text.SpannableString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class o extends hf0.a implements h {
    public final w55.l G;
    public final int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f237963J;
    public boolean K;
    public SpannableString L;

    public o(Context context, Matrix matrix, String str, Rect rect, Rect rect2, SpannableString spannableString, int i16, int i17, String str2, boolean z16, boolean z17) {
        super(context, matrix, str, rect, rect2, z16, z17);
        this.H = -1;
        this.I = -65536;
        this.f237963J = false;
        this.K = true;
        w55.k kVar = new w55.k(context);
        this.G = kVar;
        kotlin.jvm.internal.o.g(str2, "<set-?>");
        kVar.f389089c = str2;
        this.H = i16;
        this.L = spannableString;
        this.I = i17;
    }

    @Override // hf0.a
    public float B(float f16) {
        if (f16 <= 0.0f) {
            return 1.0f;
        }
        return f16;
    }

    @Override // hf0.a
    public String H() {
        return "MicroMsg.StickerTextItem-" + hashCode();
    }

    @Override // hf0.a
    public boolean J() {
        if (this.L != null) {
            return !x8.K0(r0.toString());
        }
        return false;
    }

    public void K(Bitmap bitmap, String str) {
        int width;
        int height;
        if (bitmap == null) {
            m2.j(H(), "replaceBitmap: new bitmap null", null);
            return;
        }
        Bitmap bitmap2 = this.f237917g;
        if (bitmap2 != null) {
            width = bitmap2.getWidth();
            height = this.f237917g.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        m2.j(H(), "replaceBitmap: old size[%d,%d], new size[%d,%d], text=%s", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), str);
        this.f237917g = bitmap;
        this.L = new SpannableString(str);
    }

    @Override // gf0.h
    public q a() {
        return new q(this.H, this.I, this.f237963J, this.K, this.L);
    }

    @Override // gf0.h
    public void b(int i16) {
        this.G.f389090d = i16;
    }

    @Override // gf0.h
    public void c(boolean z16) {
        this.f237963J = z16;
    }

    @Override // gf0.f
    public void clear() {
        m2.j(H(), "clear", null);
        super.clear();
        this.L = new SpannableString("");
    }

    @Override // gf0.h
    public void d(boolean z16) {
        this.K = z16;
    }

    @Override // gf0.h
    public boolean e() {
        return false;
    }

    @Override // gf0.f
    public Bitmap r() {
        return this.G.c(this.L, this.H, this.I, this.f237963J, this.K);
    }

    @Override // gf0.h
    public void setTextSize(float f16) {
        H();
        this.G.f389088b = f16;
    }
}
