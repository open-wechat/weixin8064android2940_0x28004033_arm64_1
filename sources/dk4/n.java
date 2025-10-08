package dk4;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class n extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final RelativeLayout f212200d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f212201e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f212202f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f212203g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f212204h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.ayx);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f212200d = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.ayw);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f212201e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.f40175az1);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f212202f = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.f40174az0);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f212203g = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.ayz);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f212204h = (TextView) viewFindViewById5;
    }
}
