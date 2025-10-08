package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class d5 {

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f177004a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f177005b;

    /* renamed from: c, reason: collision with root package name */
    public final LinearLayout f177006c;

    /* renamed from: d, reason: collision with root package name */
    public final b5 f177007d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f177008e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f177009f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k5 f177010g;

    public d5(k5 k5Var, View itemView) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f177010g = k5Var;
        this.f177004a = (ImageView) itemView.findViewById(R.id.as_);
        this.f177005b = (LinearLayout) itemView.findViewById(R.id.asa);
        LinearLayout linearLayout = (LinearLayout) itemView.findViewById(R.id.asg);
        this.f177006c = (LinearLayout) itemView.findViewById(R.id.dgi);
        kotlin.jvm.internal.o.d(linearLayout);
        this.f177007d = new b5(k5Var, linearLayout);
        this.f177008e = (TextView) itemView.findViewById(R.id.ajn);
        this.f177009f = new ArrayList();
    }
}
