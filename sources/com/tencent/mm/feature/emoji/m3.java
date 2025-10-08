package com.tencent.mm.feature.emoji;

import android.content.Context;
import android.text.TextUtils;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import wq4.xf0;

/* loaded from: classes10.dex */
public final class m3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f62519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xf0 f62520e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f62521f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f62522g;

    public m3(r3 r3Var, xf0 xf0Var, String str, Context context) {
        this.f62519d = r3Var;
        this.f62520e = xf0Var;
        this.f62521f = str;
        this.f62522g = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        String string;
        int itemId = menuItem.getItemId();
        Context context = this.f62522g;
        String str = this.f62521f;
        xf0 xf0Var = this.f62520e;
        if (itemId != 0) {
            if (itemId != 1) {
                return;
            }
            String str2 = xf0Var.f414254f + context.getString(R.string.bzq);
            Context context2 = this.f62522g;
            String str3 = xf0Var.f414255g;
            String str4 = xf0Var.f414253e;
            String str5 = xf0Var.C;
            int i17 = EmojiLogic.f92145a;
            if (TextUtils.isEmpty(str)) {
                string = null;
            } else {
                StringBuilder sb6 = new StringBuilder("<xml>");
                sb6.append("<productid>" + str + "</productid>");
                sb6.append("</xml>");
                string = sb6.toString();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiLogic", "sns object data:%s", string);
            }
            cu1.k.a(context2, str2, str3, str4, str5, string, 4);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13224, 0, 1, this.f62521f, "", "", Integer.valueOf(EmojiLogic.l(xf0Var.f414251J)), Integer.valueOf(EmojiLogic.n(xf0Var.f414251J)), EmojiLogic.m(xf0Var.f414251J));
            return;
        }
        oz4.a aVar = new oz4.a();
        String str6 = this.f62519d.f62610d;
        String str7 = xf0Var.f414254f;
        String str8 = xf0Var.f414255g;
        String str9 = xf0Var.f414253e;
        String str10 = xf0Var.C;
        int i18 = xf0Var.f414259n;
        bn4.b bVar = new bn4.b();
        int i19 = bVar.f437858d;
        bVar.set(i19 + 6, 15);
        if (str7 == null) {
            str7 = "";
        }
        bVar.set(i19 + 2, str7);
        if (str8 == null) {
            str8 = "";
        }
        bVar.set(i19 + 3, str8);
        if (str9 == null) {
            str9 = "";
        }
        int i26 = bVar.f17155e;
        bVar.set(i26 + 14, str9);
        if (str10 == null) {
            str10 = "";
        }
        bVar.set(i19 + 9, str10);
        ym4.e eVar = new ym4.e();
        if (str == null) {
            str = "";
        }
        eVar.o(str);
        eVar.m(i18);
        bVar.set(i26 + 19, eVar);
        qn4.c cVar = new qn4.c();
        cVar.r(bVar);
        aVar.o(cVar);
        ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
        ds2.r rVar = new ds2.r();
        rVar.f215816a = true;
        rVar.f215819d.f215830a = 5;
        ((b45.d0) b0Var).da(context, aVar, rVar);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13224, 0, 2, this.f62521f, "", "", Integer.valueOf(EmojiLogic.l(xf0Var.f414251J)), Integer.valueOf(EmojiLogic.n(xf0Var.f414251J)), EmojiLogic.m(xf0Var.f414251J));
    }
}
