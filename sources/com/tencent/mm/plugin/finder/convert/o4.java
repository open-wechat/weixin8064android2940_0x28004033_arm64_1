package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class o4 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f98454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pp2.xa f98455e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f98456f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f98457g;

    public o4(com.tencent.mm.ui.widget.dialog.r3 r3Var, pp2.xa xaVar, Context context, boolean z16) {
        this.f98454d = r3Var;
        this.f98455e = xaVar;
        this.f98456f = context;
        this.f98457g = z16;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) throws Resources.NotFoundException {
        String string;
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f98454d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        pp2.xa xaVar = this.f98455e;
        if (xaVar != null) {
            xaVar.i5(req, ret);
        }
        int integer = ret.getInteger(1);
        boolean z16 = this.f98457g;
        Context context = this.f98456f;
        if (integer == 0) {
            string = context.getResources().getString(z16 ? R.string.cpl : R.string.f47233cq0);
        } else {
            string = context.getResources().getString(z16 ? R.string.cpk : R.string.cpz);
        }
        kotlin.jvm.internal.o.d(string);
        tw4.u7.m(context, string);
    }
}
