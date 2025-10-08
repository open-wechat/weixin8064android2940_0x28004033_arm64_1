package com.tencent.mm.chatting.component;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxPaySwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import ql3.f;
import qy1.d;

/* loaded from: classes14.dex */
public class ListScrollPAGView extends MMPAGView {
    public ListScrollPAGView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        p();
    }

    @Override // com.tencent.mm.view.MMPAGView
    public void g() {
        f.INSTANCE.c(22021, 20250627, 0, "useRfx:" + getUseRfx());
        super.g();
    }

    public final void p() {
        o(d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        m2.j(this.f200011d, "asyncDestroy, useRfx:" + this.useRfx, null);
        this.f200012e.setSurfaceDestroyTaskExecutor(this.f200019o);
        this.f200013f.setSurfaceDestroyTaskExecutor(this.f200020p);
    }

    public ListScrollPAGView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        p();
    }
}
