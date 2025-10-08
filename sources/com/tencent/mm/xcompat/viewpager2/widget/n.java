package com.tencent.mm.xcompat.viewpager2.widget;

import android.content.Context;
import com.tencent.mm.xcompat.recyclerview.widget.e0;
import com.tencent.mm.xcompat.recyclerview.widget.u1;

/* loaded from: classes14.dex */
public class n extends e0 {
    public final /* synthetic */ ViewPager2 A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ViewPager2 viewPager2, Context context) {
        super(context);
        this.A = viewPager2;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.e0
    public void E(u1 u1Var, int[] iArr) {
        int i16;
        ViewPager2 viewPager2 = this.A;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit != -1) {
            int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
            return;
        }
        int iJ = u1Var.f201268a != -1 ? this.f201117p.j() : 0;
        if (this.f201116o.f201101f == -1) {
            i16 = 0;
        } else {
            i16 = iJ;
            iJ = 0;
        }
        iArr[0] = iJ;
        iArr[1] = i16;
    }
}
