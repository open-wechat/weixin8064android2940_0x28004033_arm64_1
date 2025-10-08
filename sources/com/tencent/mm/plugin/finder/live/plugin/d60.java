package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.em1;
import wq4.px1;
import wq4.z15;

/* loaded from: classes3.dex */
public final class d60 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ i60 f106342a;

    /* renamed from: b */
    public final /* synthetic */ qd2.f0 f106343b;

    public d60(i60 i60Var, qd2.f0 f0Var) {
        this.f106342a = i60Var;
        this.f106343b = f0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        i60 i60Var = this.f106342a;
        kotlinx.coroutines.q2 q2Var = i60Var.f106968o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = i60Var.f106967n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0 && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.g byteString = ((em1) fVar.f66523d).getByteString(1);
            if (byteString == null) {
                return null;
            }
            px1 px1Var = new px1();
            px1Var.parseFrom(byteString.g());
            qd2.f0 f0Var2 = this.f106343b;
            f0Var2.getClass();
            f0Var2.f335580v = px1Var;
            ((zd2.c6) i60Var.f106961e.a(zd2.c6.class)).Q3(f0Var2);
            LinkedList list = px1Var.getList(0);
            kotlin.jvm.internal.o.f(list, "getInfos(...)");
            z15 z15Var = (z15) ph5.n0.X(list);
            if (z15Var == null) {
                return null;
            }
            i60Var.b(z15Var.getString(4));
        } else {
            Context context = i60Var.f106960d;
            tw4.u7.g(context, context.getString(R.string.e9p));
        }
        return f0Var;
    }
}
