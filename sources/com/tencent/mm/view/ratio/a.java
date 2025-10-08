package com.tencent.mm.view.ratio;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import b75.b;
import b75.c;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.ratio.RatioLayout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a */
    public RatioLayout f200353a;

    public RatioLayout a() {
        RatioLayout ratioLayout = this.f200353a;
        if (ratioLayout != null) {
            return ratioLayout;
        }
        o.o("layout");
        throw null;
    }

    public void b() {
        c adapter = a().getAdapter();
        int iA = adapter.a();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        for (int i17 = 0; i17 < iA; i17++) {
            b bVarE = adapter.e(i17);
            arrayList.add(adapter.c(i17, adapter.b(i17)));
            arrayList2.add(bVarE);
            m2.j("MicroMsg.MultiAreaLayoutManager", "addView index:" + i17 + " layoutInfo:" + bVarE, null);
        }
        a().removeAllViews();
        if (arrayList.size() <= 0 || arrayList.size() != arrayList2.size()) {
            m2.j("MicroMsg.MultiAreaLayoutManager", "viewList size:" + arrayList.size() + ", layoutInfoList size:" + arrayList2.size(), null);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i18 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            View view = (View) next;
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            }
            adapter.g(i16, view);
            RatioLayout ratioLayoutA = a();
            RatioLayout.LayoutParams layoutParams = new RatioLayout.LayoutParams(-1, -1);
            layoutParams.f200352a = (b) arrayList2.get(i16);
            ratioLayoutA.addView(view, layoutParams);
            i16 = i18;
        }
    }
}
