package k82;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l0 extends h3 {

    /* renamed from: d */
    public final ImageView f287193d;

    /* renamed from: e */
    public final View f287194e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(o0 o0Var, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.c5z);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f287193d = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.c60);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f287194e = viewFindViewById2;
    }
}
