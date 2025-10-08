package qt2;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.livephoto.ui.GalleryLivePhotoTagLayout;

/* loaded from: classes10.dex */
public class z4 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f340114d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f340115e;

    /* renamed from: f, reason: collision with root package name */
    public final RelativeLayout f340116f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f340117g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f340118h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f340119i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f340120m;

    /* renamed from: n, reason: collision with root package name */
    public final View f340121n;

    /* renamed from: o, reason: collision with root package name */
    public int f340122o;

    /* renamed from: p, reason: collision with root package name */
    public final ImageView f340123p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f340124q;

    /* renamed from: r, reason: collision with root package name */
    public final GalleryLivePhotoTagLayout f340125r;

    public z4(View view) {
        super(view);
        this.f340121n = view;
        this.f340118h = (ImageView) view.findViewById(R.id.grb);
        this.f340119i = (ImageView) view.findViewById(R.id.d6i);
        this.f340120m = (ImageView) view.findViewById(R.id.dhg);
        this.f340114d = (ImageView) view.findViewById(R.id.je6);
        this.f340115e = (ImageView) view.findViewById(R.id.jec);
        this.f340116f = (RelativeLayout) view.findViewById(R.id.ozf);
        this.f340117g = (TextView) view.findViewById(R.id.ozh);
        ImageView imageView = (ImageView) view.findViewById(R.id.f42251je0);
        imageView.setBackgroundResource(R.color.t_);
        imageView.setVisibility(8);
        this.f340123p = (ImageView) view.findViewById(R.id.d07);
        this.f340124q = (TextView) view.findViewById(R.id.d08);
        this.f340125r = (GalleryLivePhotoTagLayout) view.findViewById(R.id.to6);
    }
}
