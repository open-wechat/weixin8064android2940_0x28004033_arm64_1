package cb3;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class g extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f21767d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f21768e;

    /* renamed from: f, reason: collision with root package name */
    public final CheckBox f21769f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.jec);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f21767d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.ors);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f21768e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.jdh);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f21769f = (CheckBox) viewFindViewById3;
    }
}
