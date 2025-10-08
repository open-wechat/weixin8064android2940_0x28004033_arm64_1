package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import com.tencent.mm.plugin.finder.view.xb;
import java.util.List;
import wq4.nv1;
import wq4.rv1;
import wq4.sv1;

/* loaded from: classes2.dex */
public final class r2 {
    public r2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, sv1 initData, nv1 nv1Var, String refPageType, rv1 rv1Var, String str, long j16, String anchorFinderUsername, List couponInfo, int i16, b4 widget) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(initData, "initData");
        kotlin.jvm.internal.o.g(refPageType, "refPageType");
        kotlin.jvm.internal.o.g(anchorFinderUsername, "anchorFinderUsername");
        kotlin.jvm.internal.o.g(couponInfo, "couponInfo");
        kotlin.jvm.internal.o.g(widget, "widget");
        xb.f125306a.a(context, rv1Var, str, j16, couponInfo, anchorFinderUsername, false, new p2(widget, initData, refPageType, i16, nv1Var), new q2(initData));
    }
}
