package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final l2 f110082d = new l2();

    public l2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it instanceof ImageView) {
            return (ImageView) it;
        }
        return null;
    }
}
