package jk2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class w implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BitmapDrawable f280620a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f280621b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f280622c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f280623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f280624e;

    public w(BitmapDrawable bitmapDrawable, boolean z16, int i16, m0 m0Var, di5.a aVar) {
        this.f280620a = bitmapDrawable;
        this.f280621b = z16;
        this.f280622c = i16;
        this.f280623d = m0Var;
        this.f280624e = aVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        m2.j("Finder.DynamicIconResService", "[getIconSpan] successfully load resource=[" + bitmap.getWidth() + ':' + bitmap.getHeight() + ']', null);
        BitmapDrawable bitmapDrawable = this.f280620a;
        Canvas canvas = new Canvas(bitmapDrawable.getBitmap());
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Rect rect2 = new Rect(0, 0, bitmapDrawable.getBitmap().getWidth(), bitmapDrawable.getBitmap().getHeight());
        if (this.f280621b) {
            canvas.drawBitmap(bitmap, rect, rect2, new Paint(3));
        } else {
            PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
            int i16 = this.f280622c;
            canvas.drawColor(i16, mode);
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            canvas.drawBitmap(bitmap, rect, rect2, new Paint(3));
            this.f280623d.Ka(bitmapDrawable, i16);
        }
        ah0.v.V(new v(bitmapDrawable, this.f280624e));
    }
}
