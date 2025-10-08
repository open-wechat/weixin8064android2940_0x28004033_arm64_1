package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import com.tencent.mm.R;
import java.util.Arrays;
import java.util.LinkedList;
import wq4.fz3;

/* loaded from: classes3.dex */
public final class dq implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f126137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nq f126138e;

    public dq(LinkedList linkedList, nq nqVar) {
        this.f126137d = linkedList;
        this.f126138e = nqVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        int i16 = 0;
        for (Object obj : this.f126137d) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            int integer = ((fz3) obj).getInteger(0);
            nq nqVar = this.f126138e;
            String string = integer == 1 ? nqVar.getContext().getString(R.string.lok) : nqVar.getContext().getString(R.string.lol);
            kotlin.jvm.internal.o.d(string);
            Activity context = nqVar.getContext();
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(r3.getLong(2) / 100.0d)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            g4Var.o(i16, string, context.getString(R.string.dlb, str));
            i16 = i17;
        }
    }
}
