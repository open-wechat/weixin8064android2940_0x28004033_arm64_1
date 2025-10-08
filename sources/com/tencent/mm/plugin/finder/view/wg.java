package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.om2;

/* loaded from: classes4.dex */
public final class wg {
    public wg(kotlin.jvm.internal.i iVar) {
    }

    public final View a(Context context, om2 collection, String tail) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(collection, "collection");
        kotlin.jvm.internal.o.g(tail, "tail");
        View viewInflate = View.inflate(context, R.layout.ebj, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.t5k);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.f41010sw3);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.swi);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.sye);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.l.f11570a.d(collection.getString(3), imageView, oe2.o1.C);
        textView.setText(collection.getString(1));
        textView3.setText(tail);
        textView2.setText(context.getString(R.string.etp, Integer.valueOf(collection.getInteger(4))));
        return viewInflate;
    }
}
