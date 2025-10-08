package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class rb implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f190097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f190098e;

    public rb(String str, Context context) {
        this.f190097d = str;
        this.f190098e = context;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str = ((Object) menuItem.getTitle()) + "";
        String str2 = this.f190097d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LongClickBrandServiceHelper", "connector click[text]: to[%s] text[%s]", str, str2);
        if (dv0.v1.a(str)) {
            dv0.t1 t1VarA = dv0.u1.a(str);
            t1VarA.h(str);
            t1VarA.e(str2);
            t1VarA.i(nt0.b2.A(str));
            t1VarA.b();
        } else {
            dv0.t1 t1VarA2 = dv0.u1.a(str);
            t1VarA2.h(str);
            t1VarA2.e(str2);
            t1VarA2.i(nt0.b2.A(str));
            t1VarA2.f216435f = 0;
            t1VarA2.f216438i = 4;
            t1VarA2.a().a();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10424, 1, 1, str);
        Context context = this.f190098e;
        tw4.e1.S(context, context.getString(R.string.f46520y7));
    }
}
