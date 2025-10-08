package com.tencent.mm.plugin.finder.webview;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import tw4.t4;
import xb0.f4;
import yb0.l3;

/* loaded from: classes6.dex */
public class c1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ String f128655d;

    /* renamed from: e */
    public final /* synthetic */ n1 f128656e;

    public c1(n1 n1Var, String str) {
        this.f128656e = n1Var;
        this.f128655d = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        String str = this.f128655d;
        ImageQBarDataBean imageQBarDataBean = null;
        n1 n1Var = this.f128656e;
        if (itemId == 1) {
            n1Var.b(1, null);
            try {
                boolean zE = n1Var.e();
                l3 l3Var = (l3) bv4.n0.c(l3.class);
                Context contextC = n1Var.c();
                String strA = com.tencent.xweb.d.g().a(str);
                s0 s0Var = new s0(n1Var);
                ((f4) l3Var).getClass();
                z8.h(contextC, str, strA, zE, s0Var);
                return;
            } catch (Exception e16) {
                m2.e("MicroMsg.WebViewLongClickHelper", "onMenuItemClick fail, ex = " + e16.getMessage(), null);
                return;
            }
        }
        if (itemId == 2) {
            ArrayList arrayList = n1Var.f128698a;
            if (arrayList != null && arrayList.size() > 0) {
                imageQBarDataBean = (ImageQBarDataBean) n1Var.f128698a.get(0);
            }
            n1Var.b(2, imageQBarDataBean);
            try {
                boolean zE2 = n1Var.e();
                l3 l3Var2 = (l3) bv4.n0.c(l3.class);
                Context contextC2 = n1Var.c();
                String strA2 = com.tencent.xweb.d.g().a(str);
                ((f4) l3Var2).getClass();
                z8.m(contextC2, str, "", strA2, zE2, null);
                return;
            } catch (Exception e17) {
                m2.e("MicroMsg.WebViewLongClickHelper", "save to sdcard failed : %s", e17.getMessage());
                return;
            }
        }
        if (itemId == 3) {
            n1Var.b(3, null);
            try {
                boolean zE3 = n1Var.e();
                String strReplaceAll = str.replaceAll("tp=webp", "");
                l3 l3Var3 = (l3) bv4.n0.c(l3.class);
                Context contextC3 = n1Var.c();
                String strA3 = com.tencent.xweb.d.g().a(strReplaceAll);
                t0 t0Var = new t0(n1Var);
                ((f4) l3Var3).getClass();
                z8.h(contextC3, strReplaceAll, strA3, zE3, t0Var);
                return;
            } catch (Exception e18) {
                m2.e("MicroMsg.WebViewLongClickHelper", "onMenuItemClick fail, ex = " + e18.getMessage(), null);
                return;
            }
        }
        if (itemId != 5) {
            return;
        }
        n1Var.b(7, null);
        if (x8.K0(str)) {
            m2.s("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic mResultOfImageUrl nil", null);
            return;
        }
        try {
            boolean zE4 = n1Var.e();
            l3 l3Var4 = (l3) bv4.n0.c(l3.class);
            Context context = n1Var.f().getContext();
            String strA4 = com.tencent.xweb.d.g().a(str);
            u0 u0Var = new u0(n1Var);
            ((f4) l3Var4).getClass();
            z8.h(context, str, strA4, zE4, u0Var);
        } catch (Exception e19) {
            m2.s("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic Exception:%s", e19.getLocalizedMessage());
        }
        m2.j("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic", null);
    }
}
