package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class s3 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f110938d;

    /* renamed from: e */
    public final View f110939e;

    /* renamed from: f */
    public final View f110940f;

    /* renamed from: g */
    public final View f110941g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(d4 d4Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f110938d = (TextView) itemView.findViewById(R.id.f_f);
        this.f110939e = itemView.findViewById(R.id.f_c);
        this.f110940f = itemView.findViewById(R.id.f_d);
        this.f110941g = itemView.findViewById(R.id.f_e);
    }
}
