package com.tencent.mm.plugin.announcement;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final p f70368d = new p();

    public p() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return "" + ((Object) ((TextView) it.findViewById(R.id.kfe)).getText()) + ((Object) ((TextView) it.findViewById(R.id.kfj)).getText());
    }
}
