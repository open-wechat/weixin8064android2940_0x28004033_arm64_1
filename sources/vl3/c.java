package vl3;

import android.view.View;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class c extends s0 {

    /* renamed from: n */
    public final jm3.u f384304n;

    /* renamed from: o */
    public final TextView f384305o;

    /* renamed from: p */
    public final MMRoundCornerImageView f384306p;

    /* renamed from: q */
    public final WeImageView f384307q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.m5n);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f384304n = new jm3.u((MMAnimateView) viewFindViewById);
        View viewFindViewById2 = view.findViewById(R.id.dis);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f384305o = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.dir);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f384306p = (MMRoundCornerImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.m5h);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f384307q = (WeImageView) viewFindViewById4;
    }
}
