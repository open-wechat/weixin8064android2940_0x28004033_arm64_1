package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class gm {

    /* renamed from: a, reason: collision with root package name */
    public final View f106778a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f106779b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f106780c;

    /* renamed from: d, reason: collision with root package name */
    public final View f106781d;

    public gm(ViewGroup container) {
        kotlin.jvm.internal.o.g(container, "container");
        this.f106778a = container.findViewById(R.id.f41201f14);
        this.f106779b = (ImageView) container.findViewById(R.id.f41199f12);
        this.f106780c = (TextView) container.findViewById(R.id.f41200f13);
        this.f106781d = container.findViewById(R.id.agt);
    }
}
