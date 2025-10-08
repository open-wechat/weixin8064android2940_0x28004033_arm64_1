package xy4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.EllipsizeTextView;

/* loaded from: classes7.dex */
public final class s extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f428446d;

    /* renamed from: e, reason: collision with root package name */
    public final EllipsizeTextView f428447e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f428448f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f428449g;

    /* renamed from: h, reason: collision with root package name */
    public final View f428450h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f428446d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.kbq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f428447e = (EllipsizeTextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.jue);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f428448f = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.o7z);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f428449g = (TextView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.d0v);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f428450h = viewFindViewById5;
    }
}
