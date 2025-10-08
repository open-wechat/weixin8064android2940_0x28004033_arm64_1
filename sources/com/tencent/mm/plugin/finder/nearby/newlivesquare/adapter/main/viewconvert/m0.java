package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class m0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f114870e;

    /* renamed from: f, reason: collision with root package name */
    public final float f114871f;

    public m0(boolean z16, int i16, float f16) {
        this.f114870e = i16;
        this.f114871f = f16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dvo;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ug2.j item = (ug2.j) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.ryg);
        ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
        int i18 = this.f114870e;
        layoutParams.width = i18;
        layoutParams.height = (int) (this.f114871f * i18);
        viewN.setLayoutParams(layoutParams);
    }
}
