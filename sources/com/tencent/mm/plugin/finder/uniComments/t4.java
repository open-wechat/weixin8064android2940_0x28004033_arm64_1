package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import pp2.f5;
import pp2.k9;

/* loaded from: classes2.dex */
public final class t4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final fm2.i f122640d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f122641e;

    public t4(fm2.i commentItem, int i16, di5.l lVar) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        this.f122640d = commentItem;
        this.f122641e = lVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        fm2.c cVar;
        g42.d dVarR;
        if (menuItem != null) {
            int itemId = menuItem.getItemId();
            fm2.i iVar = this.f122640d;
            if (itemId == 0) {
                if (x8.K0(iVar.f231789d.j())) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.b0.e(iVar.f231789d.j());
                co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f46332st, 0).show();
                return;
            }
            if (itemId == 1) {
                di5.l lVar = this.f122641e;
                if (lVar != null) {
                    lVar.invoke(iVar);
                    return;
                }
                return;
            }
            String string = null;
            if (itemId != 2) {
                if (itemId != 3) {
                    if (itemId == 999) {
                        if (iVar != null && (cVar = iVar.f231789d) != null) {
                            string = cVar.toString();
                        }
                        com.tencent.mm.sdk.platformtools.b0.e(string);
                        return;
                    }
                    return;
                }
                ((f5) bv4.n0.c(f5.class)).getClass();
                k32.w wVar = k32.w.f286066e;
                long itemId2 = iVar.getItemId();
                fm2.c cVar2 = iVar.f231789d;
                long j16 = cVar2.field_feedId;
                String str = cVar2.field_objectNonceId;
                if (str == null) {
                    str = "";
                }
                wVar.t(itemId2, j16, str, true, new s4());
                return;
            }
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            fm2.c cVar3 = iVar.f231789d;
            long j17 = cVar3.field_feedId;
            String str2 = "https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=79&comment_ID=" + cVar3.y0() + "&Content_ID=" + j17;
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str2);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Pa(j17);
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            if (jzVar == null || (dVarR = k9.R(jzVar, 0, 1, null)) == null) {
                return;
            }
            dVarR.a(new g42.a(17, j17));
        }
    }
}
