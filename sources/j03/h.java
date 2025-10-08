package j03;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.media.album.LiteAppLivePhotoTagLayout;
import com.tencent.mm.ui.widget.MMNumberCheckbox;

/* loaded from: classes10.dex */
public class h extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f275306d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f275307e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f275308f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f275309g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f275310h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f275311i;

    /* renamed from: m, reason: collision with root package name */
    public final MMNumberCheckbox f275312m;

    /* renamed from: n, reason: collision with root package name */
    public final View f275313n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f275314o;

    /* renamed from: p, reason: collision with root package name */
    public final Drawable f275315p;

    /* renamed from: q, reason: collision with root package name */
    public final ImageView f275316q;

    /* renamed from: r, reason: collision with root package name */
    public final View f275317r;

    /* renamed from: s, reason: collision with root package name */
    public final LiteAppLivePhotoTagLayout f275318s;

    public h(View view) {
        super(view);
        this.f275306d = (ImageView) view.findViewById(R.id.jec);
        this.f275307e = (ImageView) view.findViewById(R.id.f42251je0);
        this.f275308f = (ImageView) view.findViewById(R.id.orq);
        this.f275309g = (TextView) view.findViewById(R.id.ors);
        MMNumberCheckbox mMNumberCheckbox = (MMNumberCheckbox) view.findViewById(R.id.jdh);
        this.f275312m = mMNumberCheckbox;
        this.f275310h = (ImageView) view.findViewById(R.id.d07);
        this.f275311i = (TextView) view.findViewById(R.id.d08);
        mMNumberCheckbox.setButtonDrawable((Drawable) null);
        this.f275313n = view.findViewById(R.id.oro);
        this.f275314o = (TextView) view.findViewById(R.id.cr8);
        this.f275316q = (ImageView) view.findViewById(R.id.r9e);
        this.f275317r = view.findViewById(R.id.r9d);
        this.f275318s = (LiteAppLivePhotoTagLayout) view.findViewById(R.id.tgl);
        this.f275315p = is4.a.i(view.getContext(), R.color.f36095uj);
    }
}
