package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.widget.rp;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class p6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w7 f110875d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(w7 w7Var) {
        super(0);
        this.f110875d = w7Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        rp rpVar;
        w7 w7Var = this.f110875d;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = w7Var.f111027g;
        if (iVar != null && (rpVar = (rp) iVar.T0(rp.class)) != null) {
            rpVar.O3();
        }
        w7Var.P3();
        return oh5.f0.f319900a;
    }
}
