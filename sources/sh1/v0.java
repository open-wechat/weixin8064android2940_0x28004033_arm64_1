package sh1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class v0 {

    /* renamed from: a */
    public final View f356405a;

    /* renamed from: b */
    public final WeImageView f356406b;

    /* renamed from: c */
    public final TextView f356407c;

    /* renamed from: d */
    public final TextView f356408d;

    /* renamed from: e */
    public final WeImageView f356409e;

    /* renamed from: f */
    public final LinearLayout f356410f;

    /* renamed from: g */
    public final TextView f356411g;

    public v0(y0 y0Var, View view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f356405a = view;
        View viewFindViewById = view.findViewById(R.id.s50);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f356406b = (WeImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.s51);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f356407c = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.s52);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f356408d = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.s4z);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f356409e = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.tu5);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f356410f = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.tu4);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f356411g = (TextView) viewFindViewById6;
    }
}
