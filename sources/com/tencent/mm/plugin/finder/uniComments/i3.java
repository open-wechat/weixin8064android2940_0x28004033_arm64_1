package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f122492d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(q3 q3Var) {
        super(1);
        this.f122492d = q3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        fm2.i commentItem = (fm2.i) obj;
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        q3 q3Var = this.f122492d;
        q3Var.getClass();
        Context context = q3Var.f122591d;
        if (context != null) {
            tw4.e1.n(context, R.string.eyd, 0, new t2(q3Var, commentItem, context), null);
        }
        return oh5.f0.f319900a;
    }
}
