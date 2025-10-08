package cc4;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public final class b0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f22843d;

    /* renamed from: e, reason: collision with root package name */
    public final String f22844e;

    /* renamed from: f, reason: collision with root package name */
    public final View f22845f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f22846g;

    /* renamed from: h, reason: collision with root package name */
    public final View f22847h;

    /* renamed from: i, reason: collision with root package name */
    public final int f22848i;

    /* renamed from: m, reason: collision with root package name */
    public final int f22849m;

    /* renamed from: n, reason: collision with root package name */
    public final float f22850n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f22843d = view;
        this.f22844e = "MicroMsg.MediaThumb.ViewHolder";
        View viewFindViewById = view.findViewById(R.id.f43478o73);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f22845f = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.f43475o70);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f22846g = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.f43480o75);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f22847h = viewFindViewById3;
        this.f22848i = is4.a.h(a3.f181960a, R.dimen.f36459bj);
        this.f22849m = is4.a.d(a3.f181960a, R.color.Brand_100);
        this.f22850n = is4.a.h(a3.f181960a, R.dimen.f36462bl);
    }
}
