package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class xg extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public ConstraintLayout f193043b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f193044c;

    public final xg a(View convertView) {
        kotlin.jvm.internal.o.g(convertView, "convertView");
        super.create(convertView);
        if (vs4.c.a()) {
            this.f193044c = (TextView) convertView.findViewById(R.id.fsj);
        }
        this.f193043b = (ConstraintLayout) convertView.findViewById(R.id.d18);
        return this;
    }
}
