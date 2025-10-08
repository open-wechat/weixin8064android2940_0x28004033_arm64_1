package p42;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import wq4.zc5;

/* loaded from: classes9.dex */
public final class d0 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BitmapDrawable f324232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RenderView f324233b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f324234c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc5 f324235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f324236e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f324237f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f324238g;

    public d0(BitmapDrawable bitmapDrawable, RenderView renderView, e0 e0Var, zc5 zc5Var, WeakReference weakReference, long j16, String str) {
        this.f324232a = bitmapDrawable;
        this.f324233b = renderView;
        this.f324234c = e0Var;
        this.f324235d = zc5Var;
        this.f324236e = weakReference;
        this.f324237f = j16;
        this.f324238g = str;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        BitmapDrawable bitmapDrawable = this.f324232a;
        if (bitmapDrawable.getBitmap() == null) {
            return;
        }
        RenderView renderView = this.f324233b;
        if (bitmap == null) {
            m2.e(renderView.g(), "[asyncLoadIcon] but result is null!", null);
            return;
        }
        Canvas canvas = new Canvas(bitmapDrawable.getBitmap());
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Rect rect2 = new Rect(0, 0, bitmapDrawable.getBitmap().getWidth(), bitmapDrawable.getBitmap().getHeight());
        canvas.drawColor(renderView.f100082m, PorterDuff.Mode.CLEAR);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        canvas.drawBitmap(bitmap, rect, rect2, new Paint(3));
        ah0.v.V(new c0(this.f324234c, this.f324235d, this.f324233b, this.f324232a, this.f324236e, this.f324237f, bitmap, rect, rect2, this.f324238g));
    }
}
