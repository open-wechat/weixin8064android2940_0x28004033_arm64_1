package od2;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes3.dex */
public final class b2 extends c75.r0 {

    /* renamed from: e, reason: collision with root package name */
    public final MMNeat7extView f318002e;

    /* renamed from: f, reason: collision with root package name */
    public final View f318003f;

    /* renamed from: g, reason: collision with root package name */
    public final View f318004g;

    /* renamed from: h, reason: collision with root package name */
    public final View f318005h;

    /* renamed from: i, reason: collision with root package name */
    public final View f318006i;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f318007m;

    /* renamed from: n, reason: collision with root package name */
    public final FrameLayout f318008n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.i8m);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f318002e = (MMNeat7extView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.i8i);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f318003f = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.i8h);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f318004g = viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.c7g);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f318005h = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.szc);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f318006i = viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.td7);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f318007m = (FrameLayout) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.td8);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f318008n = (FrameLayout) viewFindViewById7;
    }

    public final View j() {
        return this.f318003f;
    }

    public final MMNeat7extView k() {
        return this.f318002e;
    }
}
