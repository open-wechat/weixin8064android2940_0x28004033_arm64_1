package lt0;

import ah0.v;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f300297a;

    /* renamed from: b, reason: collision with root package name */
    public String f300298b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f300299c;

    /* renamed from: d, reason: collision with root package name */
    public Bitmap f300300d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f300301e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f300302f;

    public d(FrameLayout container) {
        o.g(container, "container");
        this.f300297a = container;
        this.f300298b = "MMSurfaceViewSwitchHelper";
        ImageView imageView = new ImageView(container.getContext());
        imageView.setTag("MMSurfaceViewSwitchHelper.COVER_VIEW");
        this.f300299c = imageView;
    }

    public final void a() {
        f0 f0Var;
        if (this.f300297a.findViewWithTag("MMSurfaceViewSwitchHelper.COVER_VIEW") != null) {
            v.V(new b(this));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s(b(), "dismissCoverBitmap ignore captureBitmap:" + this.f300301e + '.', null);
        }
        this.f300301e = null;
    }

    public final String b() {
        return this.f300298b + '.' + this.f300302f;
    }

    public final void c(View view, Bitmap bitmap, String str) {
        if (bitmap != null) {
            v.V(new c(this, str, bitmap, view));
            return;
        }
        m2.s(b(), "showCoverBitmapInternal " + str + " return for null.", null);
    }
}
