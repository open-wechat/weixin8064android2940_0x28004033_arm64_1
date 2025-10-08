package r51;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class a3 extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f342075d;

    /* renamed from: e, reason: collision with root package name */
    public Marker f342076e;

    /* renamed from: f, reason: collision with root package name */
    public double f342077f;

    /* renamed from: g, reason: collision with root package name */
    public double f342078g;

    /* renamed from: h, reason: collision with root package name */
    public double f342079h;

    /* renamed from: i, reason: collision with root package name */
    public double f342080i;

    /* renamed from: m, reason: collision with root package name */
    public float f342081m;

    /* renamed from: n, reason: collision with root package name */
    public float f342082n;

    /* renamed from: o, reason: collision with root package name */
    public float f342083o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f342084p;

    public a3(Context context) {
        super(context);
        this.f342077f = -1.0d;
        this.f342078g = -1.0d;
        this.f342079h = -1.0d;
        this.f342080i = -1.0d;
        this.f342081m = 900.0f;
        this.f342082n = 900.0f;
        this.f342083o = 0.0f;
        this.f342075d = context;
        ((ImageView) View.inflate(context, R.layout.a3n, this).findViewById(R.id.f43560oi0)).requestFocus();
    }

    private float getHeading() {
        return this.f342084p ? this.f342081m : this.f342083o;
    }

    public void a(float f16, float f17) {
        this.f342083o = f17;
        float heading = getHeading();
        Marker marker = this.f342076e;
        if (marker != null) {
            marker.setRotation(heading);
        }
    }

    public double getLatitude() {
        return this.f342077f;
    }

    public double getLongitude() {
        return this.f342078g;
    }

    public Marker getRealMarker() {
        return this.f342076e;
    }
}
