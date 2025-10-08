package h03;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mm.R;

/* loaded from: classes11.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f257236a;

    /* renamed from: b, reason: collision with root package name */
    public String f257237b;

    /* renamed from: c, reason: collision with root package name */
    public int f257238c;

    /* renamed from: d, reason: collision with root package name */
    public Marker f257239d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f257240e;

    public b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f257236a = context;
        this.f257237b = "MarkerPoint";
        this.f257238c = -1;
        ImageView imageView = new ImageView(context);
        this.f257240e = imageView;
        imageView.setImageResource(R.drawable.d5l);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }
}
