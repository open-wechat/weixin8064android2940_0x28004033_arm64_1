package com.tencent.mm.plugin.finder.ui.promotion;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes2.dex */
public final class u extends co2.i {

    /* renamed from: b, reason: collision with root package name */
    public final Context f121980b;

    /* renamed from: c, reason: collision with root package name */
    public final View.OnClickListener f121981c;

    /* renamed from: d, reason: collision with root package name */
    public View f121982d;

    public u(Context context, View.OnClickListener backClickListener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(backClickListener, "backClickListener");
        this.f121980b = context;
        this.f121981c = backClickListener;
    }

    @Override // co2.i
    public View a() {
        if (this.f121982d == null) {
            View viewInflate = ad.b(this.f121980b).inflate(R.layout.dq7, (ViewGroup) null);
            this.f121982d = viewInflate;
            View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.bzb) : null;
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.f121981c);
            }
        }
        return this.f121982d;
    }
}
