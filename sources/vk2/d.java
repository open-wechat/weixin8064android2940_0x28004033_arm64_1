package vk2;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes3.dex */
public final class d extends c75.r0 {

    /* renamed from: e */
    public final CheckBox f383728e;

    /* renamed from: f */
    public final MMRoundCornerImageView f383729f;

    /* renamed from: g */
    public final oh5.g f383730g;

    /* renamed from: h */
    public final TextView f383731h;

    /* renamed from: i */
    public final TextView f383732i;

    /* renamed from: m */
    public final LinearLayout f383733m;

    /* renamed from: n */
    public final View f383734n;

    /* renamed from: o */
    public final TextView f383735o;

    /* renamed from: p */
    public final TextView f383736p;

    /* renamed from: q */
    public final TextView f383737q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(r rVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f383728e = (CheckBox) itemView.findViewById(R.id.muo);
        View viewFindViewById = itemView.findViewById(R.id.l74);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f383729f = (MMRoundCornerImageView) viewFindViewById;
        this.f383730g = oh5.h.a(new c(itemView));
        View viewFindViewById2 = itemView.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f383731h = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.lc3);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f383732i = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.tpj);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f383733m = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.jqq);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f383734n = viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.jrw);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f383735o = (TextView) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.hbl);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f383736p = (TextView) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.dke);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f383737q = (TextView) viewFindViewById8;
    }
}
