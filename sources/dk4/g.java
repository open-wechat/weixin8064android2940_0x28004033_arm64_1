package dk4;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class g extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f212180d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f212181e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f212182f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.ayx);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f212180d = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.ayw);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f212181e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.f40175az1);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f212182f = (TextView) viewFindViewById3;
    }
}
