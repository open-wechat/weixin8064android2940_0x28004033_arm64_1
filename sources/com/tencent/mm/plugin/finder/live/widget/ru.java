package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;
import org.json.JSONException;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class ru implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu f113084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sq1 f113085e;

    public ru(wu wuVar, sq1 sq1Var) {
        this.f113084d = wuVar;
        this.f113085e = sq1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        wu wuVar = this.f113084d;
        g4Var.f(1, wuVar.b().getString(R.string.mo6));
        od2.f9 f9Var = od2.f9.f318156e;
        sq1 sq1Var = this.f113085e;
        wuVar.e(1, f9Var, 2, sq1Var.f410100o.f412736d);
        if (sq1Var.f410099n) {
            g4Var.d(3, wuVar.b().getColor(R.color.Red_100), wuVar.b().getString(R.string.mnx));
            wuVar.e(1, od2.f9.f318164p, 2, sq1Var.f410100o.f412736d);
        } else {
            g4Var.d(2, wuVar.b().getColor(R.color.Red_100), wuVar.b().getString(R.string.mnt));
            wuVar.e(1, od2.f9.f318163o, 2, sq1Var.f410100o.f412736d);
        }
    }
}
