package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class am extends com.tencent.mm.ui.widget.dialog.d2 {
    @Override // com.tencent.mm.ui.widget.dialog.d2
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ajy, (ViewGroup) null, false);
        ((WeImageView) viewInflate.findViewById(R.id.enx)).setOnClickListener(new zl(this));
        return viewInflate;
    }
}
