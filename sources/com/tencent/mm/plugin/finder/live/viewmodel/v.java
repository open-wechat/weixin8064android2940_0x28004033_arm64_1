package com.tencent.mm.plugin.finder.live.viewmodel;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import qb2.nc;

/* loaded from: classes.dex */
public final class v extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        nc ncVar = nc.f334681a;
        nc.V = null;
    }
}
