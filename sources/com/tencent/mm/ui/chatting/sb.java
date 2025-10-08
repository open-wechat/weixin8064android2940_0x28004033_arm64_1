package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class sb implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f190152e;

    public sb(com.tencent.mm.storage.i8 i8Var, Context context) {
        this.f190151d = i8Var;
        this.f190152e = context;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str = ((Object) menuItem.getTitle()) + "";
        String strDa = ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(this.f190151d);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strDa)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LongClickBrandServiceHelper", "Transfer fileName erro: fileName null", null);
            return;
        }
        dw0.w0 w0VarJ = dw0.x0.j(strDa);
        String strR = dw0.x0.r(str, strDa, w0VarJ == null ? 0 : w0VarJ.f216744l);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LongClickBrandServiceHelper", "connector click[voice]: to[%s] filePath[%s]", str, strR);
        nt0.n8.e().g(new dw0.p(strR, 1));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10424, 34, 2, str);
        Context context = this.f190152e;
        tw4.e1.S(context, context.getString(R.string.f46520y7));
    }
}
