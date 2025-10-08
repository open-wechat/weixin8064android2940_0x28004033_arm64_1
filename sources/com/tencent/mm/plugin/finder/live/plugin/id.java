package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class id extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ pd f106995a;

    public id(pd pdVar) {
        this.f106995a = pdVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        com.tencent.mm.plugin.finder.live.widget.wb.f113515p.a(1, ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.b2) this.f106995a.S0().a(zd2.b2.class)).f443591m).getValue()).booleanValue() ? 1 : 0);
    }
}
