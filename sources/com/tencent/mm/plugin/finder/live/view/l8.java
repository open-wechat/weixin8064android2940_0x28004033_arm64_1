package com.tencent.mm.plugin.finder.live.view;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.LinkedList;
import wq4.k21;
import wq4.sv1;

/* loaded from: classes.dex */
public final class l8 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ m8 f110095a;

    /* renamed from: b */
    public final /* synthetic */ boolean f110096b;

    public l8(m8 m8Var, boolean z16) {
        this.f110095a = m8Var;
        this.f110096b = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        boolean z16;
        k21 k21Var;
        sv1 sv1Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        boolean z17 = this.f110096b;
        m8 m8Var = this.f110095a;
        if (i16 != 0 || fVar.f66521b != 0 || (k21Var = (k21) fVar.f66523d) == null || (sv1Var = (sv1) k21Var.getCustom(4)) == null) {
            z16 = true;
        } else {
            LinkedList list = sv1Var.getList(0);
            if (list != null) {
                z16 = sv1Var.getInteger(1) == 1;
                if (z17) {
                    od2.p6 p6Var = m8Var.Q;
                    if (p6Var != null) {
                        p6Var.f318465f = list;
                        p6Var.notifyDataSetChanged();
                    }
                } else {
                    od2.p6 p6Var2 = m8Var.Q;
                    if (p6Var2 != null) {
                        LinkedList linkedList = p6Var2.f318465f;
                        int size = linkedList != null ? linkedList.size() : 0;
                        if (p6Var2.f318465f == null) {
                            p6Var2.f318465f = new LinkedList();
                        }
                        LinkedList linkedList2 = p6Var2.f318465f;
                        if (linkedList2 != null) {
                            linkedList2.addAll(list);
                        }
                        p6Var2.notifyItemRangeInserted(size, list.size());
                    }
                }
            } else {
                z16 = true;
            }
            int integer = sv1Var.getInteger(2);
            TextView textView = m8Var.L;
            if (textView != null) {
                textView.setText(((MMActivity) m8Var.f111497e).getResources().getString(R.string.dyz, Integer.valueOf(integer)));
            }
        }
        if (z16) {
            WxRefreshLayout wxRefreshLayout = m8Var.S;
            if (wxRefreshLayout != null) {
                wxRefreshLayout.f(true);
            }
        } else {
            WxRefreshLayout wxRefreshLayout2 = m8Var.S;
            if (wxRefreshLayout2 != null) {
                wxRefreshLayout2.h();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(m8Var.H, "#loadData fromHead=" + z17 + ", hasMore=" + z16, null);
        return oh5.f0.f319900a;
    }
}
