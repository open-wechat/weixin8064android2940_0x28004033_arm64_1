package com.tencent.mm.ui.chatting.component.appbrand;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.ub;

/* loaded from: classes7.dex */
public class d extends ub {

    /* renamed from: e */
    public final /* synthetic */ f f187002e;

    public d(f fVar) {
        this.f187002e = fVar;
    }

    @Override // com.tencent.mm.ui.ub
    public void c(MenuItem menuItem) {
        f fVar = this.f187002e;
        fVar.f187020d.w();
        x3.h(new e(fVar, new c(this)));
    }
}
