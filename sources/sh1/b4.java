package sh1;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.component.ClickableLinearLayout;
import com.tencent.mm.plugin.backup.roambackup.ui.component.TaskStatusCardView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class b4 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final FrameLayout f356173d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f356174e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f356175f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f356176g;

    /* renamed from: h, reason: collision with root package name */
    public final ClickableLinearLayout f356177h;

    /* renamed from: i, reason: collision with root package name */
    public final TaskStatusCardView f356178i;

    /* renamed from: m, reason: collision with root package name */
    public final LinearLayout f356179m;

    /* renamed from: n, reason: collision with root package name */
    public final LinearLayout f356180n;

    /* renamed from: o, reason: collision with root package name */
    public final LinearLayout f356181o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.s0_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f356173d = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.s09);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f356174e = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.s0d);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f356175f = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.s08);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f356176g = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.f42649s05);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f356177h = (ClickableLinearLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.s0e);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f356178i = (TaskStatusCardView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.f42648s03);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f356179m = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.s07);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f356180n = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R.id.s06);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f356181o = (LinearLayout) viewFindViewById9;
    }
}
