package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import com.tencent.mm.R;
import dz0.pa;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f122451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(o0 o0Var) {
        super(1);
        this.f122451d = o0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        fm2.d commentItem = (fm2.d) obj;
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        o0 o0Var = this.f122451d;
        o0Var.getClass();
        Context context = o0Var.f122546d;
        if (context != null) {
            bv4.m mVarC = bv4.n0.c(pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String strQ4 = pa.q4((pa) mVarC, commentItem.f231773d.K0(), commentItem.f231773d.G0(), false, 4, null);
            kotlin.jvm.internal.o.f(context.getString(R.string.f49107jv0, strQ4), "getString(...)");
            if (commentItem.f231773d.J0() != 0) {
                string = context.getString(R.string.f49108jv1, strQ4);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else {
                ArrayList arrayList = o0Var.f122550h.f122566a;
                int i16 = 0;
                if (arrayList != null) {
                    long jY0 = commentItem.f231773d.y0();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((fm2.d) it.next()).f231773d.J0() == jY0) {
                            i16++;
                        }
                    }
                }
                if (i16 > 0) {
                    string = context.getString(R.string.f49107jv0, strQ4);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                } else {
                    string = context.getString(R.string.f49108jv1, strQ4);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                }
            }
            tw4.e1.t(context, string, "", new q(o0Var, commentItem, context), null);
        }
        return oh5.f0.f319900a;
    }
}
