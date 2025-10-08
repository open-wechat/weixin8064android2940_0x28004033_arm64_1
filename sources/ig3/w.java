package ig3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes13.dex */
public final class w extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f269993d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f269994e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f269995f;

    /* renamed from: g, reason: collision with root package name */
    public final View f269996g;

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup f269997h;

    /* renamed from: i, reason: collision with root package name */
    public final MMNeat7extView f269998i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f269999m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.f40124an2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f269993d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.f40123an1);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f269994e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.f40122an0);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f269995f = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.amz);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f269996g = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.f40126an4);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f269997h = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.f40127an5);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f269998i = (MMNeat7extView) viewFindViewById6;
        this.f269999m = oh5.h.a(new v(itemView));
    }
}
