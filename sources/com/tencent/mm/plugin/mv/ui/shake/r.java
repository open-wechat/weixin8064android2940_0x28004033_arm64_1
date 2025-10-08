package com.tencent.mm.plugin.mv.ui.shake;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class r extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f142146d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f142146d = (TextView) itemView.findViewById(R.id.j7m);
        itemView.setOnClickListener(new q(tVar, this));
    }
}
