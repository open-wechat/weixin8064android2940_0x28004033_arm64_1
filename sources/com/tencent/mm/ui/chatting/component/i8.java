package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes10.dex */
public final class i8 implements sp.b {

    /* renamed from: b */
    public final /* synthetic */ j8 f187538b;

    public i8(j8 j8Var) {
        this.f187538b = j8Var;
    }

    public MMNeat7extView a(View itemView, String animKey) throws NumberFormatException {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(animKey, "animKey");
        if (!wk5.n0.y(animKey, "_", false)) {
            return (MMNeat7extView) itemView.findViewById(R.id.bkl);
        }
        ViewGroup viewGroup = (ViewGroup) itemView.findViewById(R.id.kpw);
        int i16 = Integer.parseInt((String) wk5.n0.b0(animKey, new String[]{"_"}, false, 0, 6, null).get(1));
        if (viewGroup.getChildCount() <= 0) {
            return null;
        }
        View childAt = viewGroup.getChildAt(i16);
        if (childAt instanceof MMNeat7extView) {
            return (MMNeat7extView) childAt;
        }
        return null;
    }

    public View b(long j16) {
        return ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f187538b.f186947d.f315255c.a(hx4.w.class))).J0(j16);
    }
}
