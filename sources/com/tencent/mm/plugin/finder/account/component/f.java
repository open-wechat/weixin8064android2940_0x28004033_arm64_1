package com.tencent.mm.plugin.finder.account.component;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.AttributeSet;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.drawer.NewLifeRecyclerViewDrawerSquares;
import com.tencent.mm.view.drawer.RecyclerViewDrawerSquares;

/* loaded from: classes2.dex */
public class f extends FinderAccountSwitchDrawer {

    /* renamed from: z */
    public boolean f95997z;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(Context context, AttributeSet attributeSet, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        attributeSet = (i16 & 2) != 0 ? null : attributeSet;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, attributeSet);
        this.f95997z = z16;
    }

    @Override // com.tencent.mm.view.drawer.RecyclerViewDrawer
    public RecyclerViewDrawerSquares p() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new NewLifeRecyclerViewDrawerSquares(context, null);
    }

    public final void setNeedCreateAccount(boolean z16) {
        this.f95997z = z16;
    }

    @Override // com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer
    public int u(Context context, int i16) throws Resources.NotFoundException {
        int i17;
        kotlin.jvm.internal.o.g(context, "context");
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.c0) + (context.getResources().getDimensionPixelSize(R.dimen.bo) * i16) + (this.f95997z ? context.getResources().getDimensionPixelSize(R.dimen.dq) : context.getResources().getDimensionPixelSize(R.dimen.cc));
        int iC = nk.c(context);
        Point pointB = nk.b(a3.f181960a);
        int i18 = pointB.x;
        int i19 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = z.f182616a;
        if (z16) {
            i17 = i19 - iC;
        } else {
            if (i19 >= i18) {
                i18 = i19;
            }
            i17 = i18 - iC;
        }
        int i26 = (int) (i17 * 0.75f);
        int i27 = dimensionPixelSize >= i26 ? i26 : dimensionPixelSize;
        m2.j("Finder.FinderAccountSwitchDrawer", "totalHeight=" + i17 + " realHeight=" + dimensionPixelSize + " maxHeight=" + i26, null);
        return i17 - i27;
    }
}
