package h03;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mm.R;

/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f257226a;

    /* renamed from: b, reason: collision with root package name */
    public Marker f257227b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f257228c;

    /* renamed from: d, reason: collision with root package name */
    public double f257229d;

    /* renamed from: e, reason: collision with root package name */
    public double f257230e;

    /* renamed from: f, reason: collision with root package name */
    public double f257231f;

    /* renamed from: g, reason: collision with root package name */
    public double f257232g;

    /* renamed from: h, reason: collision with root package name */
    public double f257233h;

    /* renamed from: i, reason: collision with root package name */
    public double f257234i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f257235j;

    public a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f257226a = context;
        ImageView imageView = new ImageView(context);
        this.f257228c = imageView;
        imageView.setImageResource(R.drawable.d5k);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }

    public final double a(double d16, double d17, double d18, double d19) {
        if (!(d16 == 0.0d)) {
            if (!(d17 == 0.0d)) {
                return (Math.atan2(d18 - d16, d19 - d17) * 180) / 3.141592d;
            }
        }
        return 0.0d;
    }
}
