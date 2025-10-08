package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.res.Resources;
import android.widget.ProgressBar;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o9 f110515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.a f110516e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(o9 o9Var, m82.a aVar) {
        super(0);
        this.f110515d = o9Var;
        this.f110516e = aVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String str;
        o9 o9Var = this.f110515d;
        ProgressBar progressBar = o9Var.f110850h;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eib);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        ch0.j jVar = this.f110516e.f303331a;
        if (jVar != null && (str = jVar.f23799g) != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                string = str;
            }
        }
        tw4.u7.f(o9Var.getContext(), string, a9.f110494a);
        return oh5.f0.f319900a;
    }
}
