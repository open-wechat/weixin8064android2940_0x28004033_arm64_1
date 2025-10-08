package qt2;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.livephoto.ui.GalleryLivePhotoTagLayout;
import com.tencent.mm.ui.widget.MMNumberCheckbox;
import com.tencent.mm.view.recyclerview.dragselect.GestureFoursquareRelativeLayout;

/* loaded from: classes10.dex */
public class n extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f339933d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f339934e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f339935f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f339936g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f339937h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f339938i;

    /* renamed from: m, reason: collision with root package name */
    public final MMNumberCheckbox f339939m;

    /* renamed from: n, reason: collision with root package name */
    public final GestureFoursquareRelativeLayout f339940n;

    /* renamed from: o, reason: collision with root package name */
    public final View f339941o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f339942p;

    /* renamed from: q, reason: collision with root package name */
    public final Drawable f339943q;

    /* renamed from: r, reason: collision with root package name */
    public final ImageView f339944r;

    /* renamed from: s, reason: collision with root package name */
    public final View f339945s;

    /* renamed from: t, reason: collision with root package name */
    public final GalleryLivePhotoTagLayout f339946t;

    public n(View view) {
        super(view);
        this.f339940n = (GestureFoursquareRelativeLayout) view;
        this.f339933d = (ImageView) view.findViewById(R.id.jec);
        this.f339934e = (ImageView) view.findViewById(R.id.f42251je0);
        this.f339935f = (ImageView) view.findViewById(R.id.orq);
        this.f339936g = (TextView) view.findViewById(R.id.ors);
        this.f339939m = (MMNumberCheckbox) view.findViewById(R.id.jdh);
        this.f339937h = (ImageView) view.findViewById(R.id.d07);
        this.f339938i = (TextView) view.findViewById(R.id.d08);
        this.f339941o = view.findViewById(R.id.oro);
        this.f339942p = (TextView) view.findViewById(R.id.cr8);
        this.f339944r = (ImageView) view.findViewById(R.id.r9e);
        this.f339945s = view.findViewById(R.id.r9d);
        this.f339946t = (GalleryLivePhotoTagLayout) view.findViewById(R.id.tgl);
        this.f339943q = is4.a.i(view.getContext(), R.color.f36095uj);
    }
}
