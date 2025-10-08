package wc2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class u extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f390520d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f390521e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f390522f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f390520d = view;
        View viewFindViewById = view.findViewById(R.id.lgw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390521e = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.bub);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f390522f = (WeImageView) viewFindViewById2;
    }
}
