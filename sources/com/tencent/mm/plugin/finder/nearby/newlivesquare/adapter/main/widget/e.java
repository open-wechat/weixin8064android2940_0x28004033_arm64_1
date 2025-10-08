package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget;

import android.view.View;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class e extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e f115113d = new e();

    public e() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        o.g(view, "view");
        return Boolean.valueOf(!cg2.a.f23645a.b(0, view, 0.5f));
    }
}
