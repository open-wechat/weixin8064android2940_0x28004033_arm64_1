package com.tencent.mm.ui.contact.item;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.contact.u8;
import com.tencent.mm.ui.contact.v8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l1 implements c75.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f193969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1 f193970e;

    public l1(ArrayList arrayList, q1 q1Var) {
        this.f193969d = arrayList;
        this.f193970e = q1Var;
    }

    @Override // c75.y
    public boolean e(c2 adapter, View view, int i16, h3 h3Var) throws Resources.NotFoundException {
        RecyclerView recyclerViewL;
        q1 q1Var;
        ArrayList arrayList;
        u8 u8Var;
        v8 v8Var;
        String str;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("RecentForwardListDataItem", "onItemLongClick() called with: adapter = " + adapter + ", view = " + view + ", position = " + i16 + ", holder = " + holder, null);
        if (((u8) this.f193969d.get(i16)).f194261e != 1 && (recyclerViewL = holder.l()) != null && (arrayList = (q1Var = this.f193970e).B) != null && (u8Var = (u8) arrayList.get(i16)) != null && (v8Var = u8Var.f194260d) != null && (str = v8Var.f194270a) != null) {
            o55.r rVar = q1Var.E;
            if (rVar != null) {
                rVar.a();
            }
            RecyclerView.LayoutManager layoutManager = recyclerViewL.getLayoutManager();
            View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(i16) : null;
            View viewFindViewById = viewFindViewByPosition != null ? viewFindViewByPosition.findViewById(R.id.a9o) : null;
            if (viewFindViewById == null) {
                viewFindViewById = viewFindViewByPosition;
            }
            if (viewFindViewById != null) {
                o55.r rVar2 = new o55.r(viewFindViewById.getContext());
                rVar2.C = true;
                rVar2.L = new m1(q1Var);
                q1Var.E = rVar2;
                int[] iArr = {0, 0};
                viewFindViewById.getLocationInWindow(iArr);
                n1 n1Var = new n1(q1Var, str, i16);
                int iF = is4.a.f(viewFindViewById.getContext(), R.dimen.f36462bl);
                o55.r rVar3 = q1Var.E;
                if (rVar3 != null) {
                    int width = (int) (iArr[0] + (viewFindViewById.getWidth() / 2.0f));
                    int i17 = iArr[1] - iF;
                    rVar3.f316750x = n1Var;
                    rVar3.f316735f = viewFindViewByPosition;
                    if (!(viewFindViewByPosition instanceof TextView) && (width == 0 || i17 == 0)) {
                        rVar3.l();
                    }
                    rVar3.f316752z.clear();
                    rVar3.f316752z.b(0, R.string.ify, R.raw.icons_filled_delete);
                    if (width == 0 && i17 == 0) {
                        rVar3.m();
                    } else {
                        rVar3.n(width, i17);
                    }
                }
                com.tencent.mm.ui.mvvm.uic.conversation.recent.b.e(i16, str);
            }
        }
        return true;
    }
}
