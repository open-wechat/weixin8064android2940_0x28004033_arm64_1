package p64;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes9.dex */
public final class u0 extends y45.n {

    /* renamed from: s, reason: collision with root package name */
    public static final int f325454s = is4.a.b(a3.f181960a, 4);

    /* renamed from: e, reason: collision with root package name */
    public Drawable f325455e;

    /* renamed from: f, reason: collision with root package name */
    public final String f325456f;

    /* renamed from: g, reason: collision with root package name */
    public final b64.f f325457g;

    /* renamed from: h, reason: collision with root package name */
    public final s44.c f325458h;

    /* renamed from: i, reason: collision with root package name */
    public final s44.d f325459i;

    /* renamed from: m, reason: collision with root package name */
    public final s44.b f325460m;

    /* renamed from: n, reason: collision with root package name */
    public final int f325461n;

    /* renamed from: o, reason: collision with root package name */
    public final int f325462o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f325463p;

    /* renamed from: q, reason: collision with root package name */
    public WeakReference f325464q;

    /* renamed from: r, reason: collision with root package name */
    public final String f325465r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(View view, Drawable drawable, String str, int i16, b64.f fVar, s44.c cVar, s44.d iconType, s44.b iconColor, int i17, int i18) {
        super(drawable, i16);
        kotlin.jvm.internal.o.g(iconType, "iconType");
        kotlin.jvm.internal.o.g(iconColor, "iconColor");
        this.f325455e = drawable;
        this.f325456f = str;
        this.f325457g = fVar;
        this.f325458h = cVar;
        this.f325459i = iconType;
        this.f325460m = iconColor;
        this.f325461n = i17;
        this.f325462o = i18;
        this.f325465r = "MicroMsg.TextStatus.TSIconSpan2@" + hashCode();
        a(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(View view) {
        s44.j0 s0Var = view instanceof s44.j0 ? (s44.j0) view : ((view instanceof TextView) || (view instanceof NoMeasuredTextView)) ? new s0(view) : null;
        if (s0Var != null) {
            View view2 = s0Var.getView();
            Object tag = view2 != null ? view2.getTag(R.id.nwm) : null;
            Set hashSet = kotlin.jvm.internal.m0.i(tag) ? (Set) tag : null;
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            hashSet.add(this.f325456f);
            View view3 = s0Var.getView();
            if (view3 != null) {
                view3.setTag(R.id.nwm, hashSet);
            }
        }
        this.f325464q = new WeakReference(s0Var);
    }

    public final Bitmap b(Bitmap bitmap, int i16, int i17) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i16 / width, i17 / height);
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(Boolean.TRUE);
        aVar.c(matrix);
        aVar.c(Integer.valueOf(height));
        aVar.c(Integer.valueOf(width));
        aVar.c(0);
        aVar.c(0);
        aVar.c(bitmap);
        Object obj = new Object();
        ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/textstatus/util/TextStatusIconSpanV2", "zoomImg", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/textstatus/util/TextStatusIconSpanV2", "zoomImg", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    @Override // y45.n, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(paint, "paint");
        super.draw(canvas, charSequence, i16, i17, f16 + this.f325462o, i18, i19, i26, paint);
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        e64.g0 g0VarH;
        LinkedList linkedList;
        try {
            if (!this.f325463p) {
                String str = this.f325456f;
                boolean z16 = true;
                if (!(str == null || wk5.n0.K(str))) {
                    f0 f0Var = f0.f325331a;
                    e64.o1 o1VarJ = f0Var.j(str);
                    if (o1VarJ == null || (g0VarH = g0.g(o1VarJ)) == null) {
                        b64.f fVar = this.f325457g;
                        g0VarH = (fVar == null || (linkedList = ja0.i0.x(fVar, false, 1, null).f219269m) == null) ? null : g0.h(linkedList);
                    }
                    String str2 = g0VarH != null ? g0VarH.f219089d : null;
                    if (str2 != null && !wk5.n0.K(str2)) {
                        z16 = false;
                    }
                    if (!z16 && o1VarJ != null) {
                        f0Var.Z(str2, new t0(this, str2, o1VarJ, g0VarH));
                    }
                }
            }
        } catch (Throwable th6) {
            m2.n(this.f325465r, th6, "getDrawable err", new Object[0]);
        }
        return this.f325455e;
    }

    @Override // y45.n, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i16, int i17, Paint.FontMetricsInt fontMetricsInt) {
        kotlin.jvm.internal.o.g(paint, "paint");
        return super.getSize(paint, charSequence, i16, i17, fontMetricsInt) + this.f325462o;
    }

    @Override // y45.n
    public void onClick(View view) {
        s44.c cVar;
        b64.f fVar = this.f325457g;
        if (fVar == null || (cVar = this.f325458h) == null || cVar != s44.c.SNS_FEED || !kotlin.jvm.internal.o.b(fVar.field_IconID, "2021")) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", fVar.field_UserName);
        oq4.l.j(view != null ? view.getContext() : null, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }
}
