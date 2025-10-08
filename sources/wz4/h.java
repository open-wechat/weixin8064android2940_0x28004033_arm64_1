package wz4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final View f418583a;

    /* renamed from: b, reason: collision with root package name */
    public final View f418584b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f418585c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f418586d;

    /* renamed from: e, reason: collision with root package name */
    public final View f418587e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f418588f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f418589g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f418590h;

    public h(View root) {
        o.g(root, "root");
        this.f418583a = root;
        View viewFindViewById = root.findViewById(R.id.edt);
        o.f(viewFindViewById, "findViewById(...)");
        this.f418584b = viewFindViewById;
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.eby);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f418585c = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewFindViewById.findViewById(R.id.e_e);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f418586d = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewFindViewById.findViewById(R.id.fvb);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f418587e = viewFindViewById4;
        View viewFindViewById5 = viewFindViewById.findViewById(R.id.f41026ec1);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f418588f = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewFindViewById.findViewById(R.id.f41027ec2);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f418589g = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewFindViewById.findViewById(R.id.ebz);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f418590h = (ImageView) viewFindViewById7;
    }
}
