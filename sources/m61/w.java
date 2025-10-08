package m61;

import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.m5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t8 f302835d;

    /* renamed from: e */
    public final /* synthetic */ boolean f302836e;

    /* renamed from: f */
    public final /* synthetic */ p5 f302837f;

    /* renamed from: g */
    public final /* synthetic */ int f302838g;

    /* renamed from: h */
    public final /* synthetic */ int f302839h;

    /* renamed from: i */
    public final /* synthetic */ String f302840i;

    /* renamed from: m */
    public final /* synthetic */ int f302841m;

    /* renamed from: n */
    public final /* synthetic */ boolean f302842n;

    /* renamed from: o */
    public final /* synthetic */ String f302843o;

    /* renamed from: p */
    public final /* synthetic */ String f302844p;

    /* renamed from: q */
    public final /* synthetic */ x f302845q;

    public w(x xVar, t8 t8Var, boolean z16, p5 p5Var, int i16, int i17, String str, int i18, boolean z17, String str2, String str3) {
        this.f302845q = xVar;
        this.f302835d = t8Var;
        this.f302836e = z16;
        this.f302837f = p5Var;
        this.f302838g = i16;
        this.f302839h = i17;
        this.f302840i = str;
        this.f302841m = i18;
        this.f302842n = z17;
        this.f302843o = str2;
        this.f302844p = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        t8 t8Var = this.f302835d;
        Drawable drawable = null;
        if (!t8Var.isRunning()) {
            m2.s("MicroMsg.JsApiShowToast", "service is not running", null);
            return;
        }
        boolean z16 = this.f302836e;
        p5 p5Var = this.f302837f;
        View viewInflate = z16 ? LayoutInflater.from(p5Var.getF139119d()).inflate(R.layout.h1, p5Var.F, false) : LayoutInflater.from(p5Var.getF139119d()).inflate(R.layout.h2, p5Var.F, false);
        if (this.f302842n) {
            new s(this, viewInflate);
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
        String str = this.f302840i;
        if (x8.K0(str)) {
            textView.setVisibility(8);
        } else {
            textView.setLineSpacing(0.0f, 1.0f);
            textView.setSpannableFactory(new v(this, is4.a.h(textView.getContext(), R.dimen.jd)));
            textView.setText(str, TextView.BufferType.SPANNABLE);
            textView.setVisibility(0);
            textView.getViewTreeObserver().addOnGlobalLayoutListener(new t(this, textView));
            if (!z16) {
                viewInflate.findViewById(R.id.mvs).setPadding(0, is4.a.b(textView.getContext(), 27), 0, 0);
            }
        }
        if (!z16) {
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.hlr);
            ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.lbi);
            String str2 = this.f302843o;
            if (str2.equals("loading")) {
                imageView.setVisibility(8);
                progressBar.setVisibility(0);
            } else {
                imageView.setVisibility(0);
                progressBar.setVisibility(8);
                String str3 = this.f302844p;
                if (x8.K0(str3)) {
                    drawable = str2.equals("error") ? t8Var.getF139119d().getResources().getDrawable(R.drawable.bdc) : t8Var.getF139119d().getResources().getDrawable(R.drawable.bds);
                    drawable.mutate().setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
                } else {
                    Bitmap bitmapB = m5.b(t8Var.getRuntime(), str3);
                    if (bitmapB != null && !bitmapB.isRecycled()) {
                        drawable = new BitmapDrawable(imageView.getResources(), bitmapB);
                    }
                }
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
            }
        }
        int i16 = this.f302838g;
        if (i16 != -1) {
            viewInflate.setTag(Integer.valueOf(i16));
        }
        p5Var.V.b(false);
        p5Var.V.e(viewInflate, this.f302839h);
        viewInflate.post(new q(this, viewInflate));
        t8Var.a(this.f302841m, this.f302845q.o("ok"));
    }
}
