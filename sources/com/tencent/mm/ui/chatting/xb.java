package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class xb implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f193306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f193307e;

    public xb(String str, Context context) {
        this.f193306d = str;
        this.f193307e = context;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str = ((Object) menuItem.getTitle()) + "";
        String str2 = this.f193306d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LongClickBrandServiceHelper", "connector click[location]: to[%s] content[%s]", str, str2);
        com.tencent.mm.storage.b8 b8VarI = com.tencent.mm.storage.b8.i(str2);
        if (dv0.v1.a(str)) {
            dv0.t1 t1VarA = dv0.u1.a(str);
            t1VarA.h(str);
            t1VarA.e(str2);
            t1VarA.i(com.tencent.mm.storage.d3.d4(b8VarI.f183259a) ? 66 : 42);
            t1VarA.b();
        } else {
            dv0.t1 t1VarA2 = dv0.u1.a(str);
            t1VarA2.h(str);
            t1VarA2.e(str2);
            t1VarA2.i(com.tencent.mm.storage.d3.d4(b8VarI.f183259a) ? 66 : 42);
            t1VarA2.f216435f = 0;
            t1VarA2.f216438i = 4;
            t1VarA2.a().a();
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(com.tencent.mm.storage.d3.d4(b8VarI.f183259a) ? 66 : 42);
        objArr[1] = 32;
        objArr[2] = str;
        g0Var.c(10424, objArr);
        Context context = this.f193307e;
        tw4.e1.S(context, context.getString(R.string.f46520y7));
    }
}
