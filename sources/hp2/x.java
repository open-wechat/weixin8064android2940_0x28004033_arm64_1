package hp2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f264278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f264279e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f264280f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f264281g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bitmap f264282h;

    public x(y yVar, String str, boolean z16, Bitmap bitmap, Bitmap bitmap2) {
        this.f264278d = yVar;
        this.f264279e = str;
        this.f264280f = z16;
        this.f264281g = bitmap;
        this.f264282h = bitmap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y yVar = this.f264278d;
        yVar.f264291x.add(this.f264279e);
        m2.j("Finder.PostMixMediaWidget", "add thumb file", null);
        if (this.f264280f) {
            im2.e0 e0Var = im2.e0.f270956a;
            Bitmap bitmap = this.f264281g;
            Integer numValueOf = Integer.valueOf(ImageView.ScaleType.FIT_XY.ordinal());
            int i16 = im2.e0.f270962g;
            Integer numValueOf2 = Integer.valueOf(i16);
            Integer numValueOf3 = Integer.valueOf((int) (i16 * ((bitmap.getHeight() * 1.0f) / bitmap.getWidth())));
            yVar.n().getLayoutParams().width = numValueOf2.intValue();
            yVar.n().getLayoutParams().height = numValueOf3.intValue();
            yVar.n().setScaleType(ImageView.ScaleType.values()[numValueOf.intValue()]);
            yVar.n().requestLayout();
            yVar.n().post(new v(yVar, this.f264282h));
            yVar.n().setOnClickListener(new w(yVar));
        }
    }
}
