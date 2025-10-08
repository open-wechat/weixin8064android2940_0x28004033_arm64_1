package ck1;

import android.app.Activity;
import android.content.Intent;
import android.util.LruCache;
import android.view.MenuItem;
import bu0.x2;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactPlainListUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import tw4.t4;
import vj.s6;
import wq4.zi;

/* loaded from: classes7.dex */
public class h1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f24478d;

    public h1(i1 i1Var) {
        this.f24478d = i1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str;
        int itemId = menuItem.getItemId();
        i1 i1Var = this.f24478d;
        if (itemId != 2) {
            if (itemId != 3) {
                if (itemId != 4) {
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("Contact_User", i1Var.f24482d.f24487b);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, i1Var.f24482d.f24486a);
                return;
            }
            Intent intent2 = new Intent(i1Var.f24482d.f24486a, (Class<?>) EnterpriseBizContactPlainListUI.class);
            j1 j1Var = i1Var.f24482d;
            intent2.putExtra("enterprise_biz_name", j1Var.f24487b);
            intent2.putExtra("enterprise_scene", 2);
            Activity activity = j1Var.f24486a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizEntranceListHelper$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/brandservice/ui/EnterpriseBizEntranceListHelper$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        s6 s6Var = (s6) bv4.n0.c(s6.class);
        String str2 = i1Var.f24482d.f24487b;
        ((nt0.h0) s6Var).getClass();
        try {
            bu0.m mVarX0 = x2.Ia().x0(str2);
            zi ziVar = new zi();
            ziVar.parseFrom(mVarX0.field_raw_attrs);
            str = ziVar.f416032g;
        } catch (Throwable unused) {
            str = "";
        }
        boolean z16 = !x8.K0(str);
        j1 j1Var2 = i1Var.f24482d;
        if (z16) {
            Intent intent3 = new Intent();
            intent3.putExtra("rawUrl", str);
            com.tencent.mm.sdk.platformtools.m2.j("EnterpriseBizEntranceListHelper", "KRawUrl :%s", str);
            intent3.putExtra("useJs", true);
            intent3.addFlags(67108864);
            oq4.l.n(j1Var2.f24486a, "webview", ".ui.tools.WebViewUI", intent3, 0);
            return;
        }
        s6 s6Var2 = (s6) bv4.n0.c(s6.class);
        String str3 = j1Var2.f24487b;
        LruCache lruCache = ((nt0.h0) s6Var2).f314241d;
        fu0.c cVar = (fu0.c) lruCache.get(str3);
        if (cVar == null) {
            cVar = new fu0.c();
            lruCache.put(str3, cVar);
        }
        cVar.a(str3);
        s6 s6Var3 = (s6) bv4.n0.c(s6.class);
        Activity activity2 = j1Var2.f24486a;
        LruCache lruCache2 = ((nt0.h0) s6Var3).f314241d;
        String str4 = j1Var2.f24487b;
        fu0.c cVar2 = (fu0.c) lruCache2.get(str4);
        if (cVar2 == null) {
            cVar2 = new fu0.c();
            lruCache2.put(str4, cVar2);
        }
        cVar2.b(activity2);
    }
}
