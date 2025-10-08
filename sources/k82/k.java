package k82;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f287185d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f287186e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.chz);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f287185d = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.cgi);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f287186e = (TextView) viewFindViewById2;
    }
}
