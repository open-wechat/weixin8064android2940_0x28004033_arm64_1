package com.tencent.mm.ui.mvvm.uic.conversation.recent;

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

/* loaded from: classes.dex */
public final class k implements c75.y {

    /* renamed from: d */
    public final /* synthetic */ q f196159d;

    public k(q qVar) {
        this.f196159d = qVar;
    }

    @Override // c75.y
    public boolean e(c2 adapter, View view, int i16, h3 h3Var) throws Resources.NotFoundException {
        RecyclerView recyclerViewL;
        u8 u8Var;
        v8 v8Var;
        String str;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("MicroMsg.RecentForwardListViewUIC", "onItemLongClick() called with: adapter = " + adapter + ", view = " + view + ", position = " + i16 + ", holder = " + holder, null);
        q qVar = this.f196159d;
        if (((u8) qVar.f196177d.get(i16)).f194261e != 1 && (recyclerViewL = holder.l()) != null && (u8Var = (u8) qVar.f196177d.get(i16)) != null && (v8Var = u8Var.f194260d) != null && (str = v8Var.f194270a) != null) {
            o55.r rVar = qVar.f196178e;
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
                rVar2.L = new o(qVar);
                qVar.f196178e = rVar2;
                int[] iArr = {0, 0};
                viewFindViewById.getLocationInWindow(iArr);
                p pVar = new p(qVar, str, i16);
                int iF = is4.a.f(viewFindViewById.getContext(), R.dimen.bl);
                o55.r rVar3 = qVar.f196178e;
                if (rVar3 != null) {
                    int width = (int) (iArr[0] + (viewFindViewById.getWidth() / 2.0f));
                    int i17 = iArr[1] - iF;
                    rVar3.f316750x = pVar;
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
                b.e(i16, str);
            }
        }
        return true;
    }
}
