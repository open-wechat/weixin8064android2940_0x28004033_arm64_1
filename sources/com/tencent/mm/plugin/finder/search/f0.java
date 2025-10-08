package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.UserRelationshipTagTextView;

/* loaded from: classes2.dex */
public final class f0 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f118243d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f118244e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f118245f;

    /* renamed from: g, reason: collision with root package name */
    public final RelativeLayout f118246g;

    /* renamed from: h, reason: collision with root package name */
    public final View f118247h;

    /* renamed from: i, reason: collision with root package name */
    public final UserRelationshipTagTextView f118248i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(FinderFansSearchUI finderFansSearchUI, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f118243d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.kbq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f118244e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.ag6);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f118245f = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.ds5);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f118246g = (RelativeLayout) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.frp);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f118247h = viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.qct);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f118248i = (UserRelationshipTagTextView) viewFindViewById6;
    }
}
