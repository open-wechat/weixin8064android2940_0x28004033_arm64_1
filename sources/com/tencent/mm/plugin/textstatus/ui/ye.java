package com.tencent.mm.plugin.textstatus.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class ye implements c75.y {

    /* renamed from: d */
    public final /* synthetic */ TextStatusRecentStatusView f164472d;

    public ye(TextStatusRecentStatusView textStatusRecentStatusView) {
        this.f164472d = textStatusRecentStatusView;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws Resources.NotFoundException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusRecentUseView", "onItemLongClick() called with: adapter = " + adapter + ", view = " + view + ", position = " + i16 + ", holder = " + holder, null);
        TextStatusRecentStatusView textStatusRecentStatusView = this.f164472d;
        RecyclerView recyclerView = textStatusRecentStatusView.f163749f;
        if (recyclerView != null) {
            Object obj = textStatusRecentStatusView.f163750g.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            t54.k kVar = (t54.k) obj;
            o55.r rVar = textStatusRecentStatusView.f163753m;
            if (rVar != null) {
                rVar.a();
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(i16) : null;
            if (viewFindViewByPosition != null) {
                o55.r rVar2 = new o55.r(viewFindViewByPosition.getContext());
                rVar2.D = true;
                rVar2.L = new ze(textStatusRecentStatusView);
                textStatusRecentStatusView.f163753m = rVar2;
                int[] iArr = {0, 0};
                viewFindViewByPosition.getLocationInWindow(iArr);
                af afVar = new af(kVar, textStatusRecentStatusView, i16, recyclerView);
                o55.r rVar3 = textStatusRecentStatusView.f163753m;
                if (rVar3 != null) {
                    int width = (int) (iArr[0] + (viewFindViewByPosition.getWidth() / 2.0f));
                    int i17 = iArr[1];
                    rVar3.f316750x = afVar;
                    rVar3.f316735f = viewFindViewByPosition;
                    if (!(viewFindViewByPosition instanceof TextView) && (width == 0 || i17 == 0)) {
                        rVar3.l();
                    }
                    rVar3.f316752z.clear();
                    rVar3.f316752z.a(0, R.string.jwq);
                    if (width == 0 && i17 == 0) {
                        rVar3.m();
                    } else {
                        rVar3.n(width, i17);
                    }
                }
            }
        }
        return true;
    }
}
