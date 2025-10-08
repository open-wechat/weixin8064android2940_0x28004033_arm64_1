package com.tencent.mm.feature.emoji;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import wq4.zv4;

/* loaded from: classes7.dex */
public final class f3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zv4 f62429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f62430e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f62431f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f62432g;

    public f3(int i16, zv4 zv4Var, Context context, int i17, String str, String str2) {
        this.f62429d = zv4Var;
        this.f62430e = context;
        this.f62431f = str;
        this.f62432g = str2;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        String string;
        int itemId = menuItem.getItemId();
        Context context = this.f62430e;
        zv4 zv4Var = this.f62429d;
        if (itemId == 1001) {
            oz4.a aVar = new oz4.a();
            String str = zv4Var.f416410e;
            String str2 = zv4Var.f416413h;
            int i17 = zv4Var.f416409d;
            String str3 = zv4Var.f416411f;
            bn4.b bVar = new bn4.b();
            int i18 = bVar.f437858d;
            bVar.set(i18 + 6, 25);
            bVar.set(i18 + 2, str == null ? "" : str);
            if (str2 == null) {
                str2 = "";
            }
            bVar.set(i18 + 3, str2);
            if (str3 == null) {
                str3 = "";
            }
            int i19 = bVar.f17155e;
            bVar.set(i19 + 14, str3);
            bVar.set(i18 + 9, "");
            ym4.b bVar2 = new ym4.b();
            bVar2.s(i17);
            if (str == null) {
                str = "";
            }
            bVar2.p(str);
            bVar2.r("");
            bVar.set(i19 + 20, bVar2);
            qn4.c cVar = new qn4.c();
            cVar.r(bVar);
            aVar.o(cVar);
            ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
            ds2.r rVar = new ds2.r();
            rVar.f215816a = true;
            rVar.f215819d.f215830a = 5;
            ((b45.d0) b0Var).da(context, aVar, rVar);
            return;
        }
        if (itemId == 1000) {
            String str4 = zv4Var.f416410e + context.getString(R.string.bzo);
            Context context2 = this.f62430e;
            String str5 = this.f62431f;
            String str6 = zv4Var.f416411f;
            String str7 = this.f62432g;
            int i26 = zv4Var.f416409d;
            String str8 = zv4Var.f416410e;
            int i27 = EmojiLogic.f92145a;
            if (i26 != 0) {
                StringBuilder sb6 = new StringBuilder("<xml>");
                sb6.append("<designeruin>" + i26 + "</designeruin>");
                sb6.append("<designername>" + str8 + "</designername>");
                sb6.append("<designerrediretcturl>" + ym5.k.c(str7) + "</designerrediretcturl>");
                sb6.append("</xml>");
                string = sb6.toString();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiLogic", "sns object data:%s", string);
            } else {
                string = null;
            }
            cu1.k.a(context2, str4, str5, str6, str7, string, 10);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13224, 3, 1, "", Integer.valueOf(zv4Var.f416409d));
        }
    }
}
