package com.tencent.mm.plugin.finder.search;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import wq4.ch2;
import wq4.sl2;
import wq4.vl2;

/* loaded from: classes2.dex */
public final class z3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a4 f118552d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(a4 a4Var) {
        super(1);
        this.f118552d = a4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        a4 a4Var = this.f118552d;
        int i16 = fVar != null ? fVar.f66520a : 0;
        int i17 = fVar != null ? fVar.f66521b : 0;
        sl2 sl2Var = fVar != null ? (sl2) fVar.f66523d : null;
        a4Var.getClass();
        if (i16 == 0 && i17 == 0 && sl2Var != null) {
            StringBuilder sb6 = new StringBuilder("onSceneEnd getHotWords : ");
            LinkedList list = sl2Var.getList(1);
            sb6.append(list != null ? list.size() : -1);
            sb6.append(' ');
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopularListLogic", sb6.toString(), null);
            LinkedList list2 = sl2Var.getList(1);
            if (list2 != null) {
                Iterator it = list2.iterator();
                kotlin.jvm.internal.o.f(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    kotlin.jvm.internal.o.f(next, "next(...)");
                    if (((vl2) next).getInteger(1) != 1) {
                        it.remove();
                    }
                }
            }
            TextView textView = a4Var.f118184f;
            String string = sl2Var.getString(2);
            if (string == null) {
                string = a4Var.f118182d.getResources().getString(R.string.f31);
            }
            textView.setText(string);
            a4Var.a(list2, true);
            if (list2 == null) {
                list2 = new LinkedList();
            }
            ch2 ch2Var = new ch2();
            ch2Var.set(1, list2);
            ch2Var.set(0, Long.valueOf(kc.e()));
            x3.f118538c = ch2Var;
            ((rd5.t0) rd5.t0.f344539d).g(w3.f118531d);
            a4Var.b();
        }
        return oh5.f0.f319900a;
    }
}
