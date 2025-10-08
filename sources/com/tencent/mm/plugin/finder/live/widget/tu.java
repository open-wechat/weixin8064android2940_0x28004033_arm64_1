package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;
import org.json.JSONException;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class tu implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu f113240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sq1 f113241e;

    public tu(wu wuVar, sq1 sq1Var) {
        this.f113240d = wuVar;
        this.f113241e = sq1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        wu wuVar = this.f113240d;
        g4Var.d(4, wuVar.b().getColor(R.color.Red_100), wuVar.b().getString(R.string.mo5));
        wuVar.e(1, od2.f9.f318162n, 2, this.f113241e.f410100o.f412736d);
    }
}
