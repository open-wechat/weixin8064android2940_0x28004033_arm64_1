package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class ic extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f104399d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f104400e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f104401f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic(View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f104399d = view;
        View viewFindViewById = view.findViewById(R.id.lgw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f104400e = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.bub);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f104401f = (WeImageView) viewFindViewById2;
    }
}
