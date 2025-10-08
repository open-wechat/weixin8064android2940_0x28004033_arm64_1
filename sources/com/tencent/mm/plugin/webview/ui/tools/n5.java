package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class n5 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ String f175792d;

    /* renamed from: e */
    public final /* synthetic */ z4 f175793e;

    public n5(z4 z4Var, String str) {
        this.f175793e = z4Var;
        this.f175792d = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        ImageQBarDataBean imageQBarDataBean = null;
        z4 z4Var = this.f175793e;
        if (itemId == 1) {
            z4.b(z4Var, 1, null);
            String str = this.f175792d;
            boolean zK = z4Var.k();
            try {
                bu0.h0 h0VarH = z4Var.h();
                if (h0VarH.f17846b) {
                    com.tencent.mm.pluginsdk.ui.tools.z8.g(z4Var.l(), str, z4Var.f177521i, com.tencent.xweb.d.g().a(str), zK, new s5(z4Var), new a5(z4Var, h0VarH, str));
                } else {
                    com.tencent.mm.pluginsdk.ui.tools.z8.f(z4Var.l(), str, z4Var.f177521i, com.tencent.xweb.d.g().a(str), zK, new b5(z4Var));
                }
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "onMenuItemClick fail, ex = " + e16.getMessage(), null);
                return;
            }
        }
        if (itemId == 2) {
            ArrayList arrayList = z4Var.f177513a;
            if (arrayList != null && arrayList.size() > 0) {
                imageQBarDataBean = (ImageQBarDataBean) z4Var.f177513a.get(0);
            }
            z4.b(z4Var, 2, imageQBarDataBean);
            String str2 = this.f175792d;
            try {
                boolean zK2 = z4Var.k();
                bu0.h0 h0VarH2 = z4Var.h();
                if (h0VarH2.f17846b) {
                    com.tencent.mm.pluginsdk.ui.tools.z8.m(z4Var.l(), str2, z4Var.f177521i, com.tencent.xweb.d.g().a(str2), zK2, new c5(z4Var, h0VarH2, str2));
                } else {
                    com.tencent.mm.pluginsdk.ui.tools.z8.m(z4Var.l(), str2, "", com.tencent.xweb.d.g().a(str2), zK2, null);
                }
                return;
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "save to sdcard failed : %s", e17.getMessage());
                return;
            }
        }
        String str3 = this.f175792d;
        if (itemId != 3) {
            if (itemId == 5) {
                z4.b(z4Var, 7, null);
                z4.c(z4Var, str3, Boolean.FALSE);
                return;
            } else {
                if (itemId != 6) {
                    return;
                }
                z4.b(z4Var, 7, null);
                z4.c(z4Var, str3, Boolean.TRUE);
                return;
            }
        }
        z4.b(z4Var, 3, null);
        try {
            boolean zK3 = z4Var.k();
            String strReplaceAll = str3.replaceAll("tp=webp", "");
            bu0.h0 h0VarH3 = z4Var.h();
            if (h0VarH3.f17846b) {
                com.tencent.mm.pluginsdk.ui.tools.z8.g(z4Var.l(), strReplaceAll, z4Var.f177521i, com.tencent.xweb.d.g().a(strReplaceAll), zK3, new d5(z4Var), new e5(z4Var, h0VarH3, str3));
            } else {
                com.tencent.mm.pluginsdk.ui.tools.z8.f(z4Var.l(), strReplaceAll, z4Var.f177521i, com.tencent.xweb.d.g().a(strReplaceAll), zK3, new f5(z4Var));
            }
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "onMenuItemClick fail, ex = " + e18.getMessage(), null);
        }
    }
}
