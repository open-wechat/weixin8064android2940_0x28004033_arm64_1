package h24;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class i extends h3 {

    /* renamed from: d */
    public final ImageView f258553d;

    /* renamed from: e */
    public final ImageView f258554e;

    /* renamed from: f */
    public final TextView f258555f;

    /* renamed from: g */
    public final /* synthetic */ k f258556g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f258556g = kVar;
        View viewFindViewById = view.findViewById(R.id.rg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f258553d = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.rh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f258554e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.ra);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f258555f = (TextView) viewFindViewById3;
    }
}
