package sc1;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.appbrand.jsapi.o9;
import com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI;
import com.tencent.mm.plugin.appbrand.ui.privacy.manage.AppBrandPrivacyManagePage;
import com.tencent.mm.sdk.platformtools.m2;
import h21.b5;
import java.util.ArrayList;
import java.util.Collections;
import ph5.n0;

/* loaded from: classes4.dex */
public final class h implements me1.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f354686a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandPrivacyManagePage f354687b;

    public h(w wVar, AppBrandPrivacyManagePage appBrandPrivacyManagePage) {
        this.f354686a = wVar;
        this.f354687b = appBrandPrivacyManagePage;
    }

    @Override // me1.n
    public final void a(RecyclerView recyclerView, View view, int i16, long j16) {
        b5 b5Var;
        y yVar = (y) n0.Y(this.f354686a.f354734d, i16);
        String str = (yVar == null || (b5Var = yVar.f354738a) == null) ? null : b5Var.field_username;
        if (str == null || str.length() == 0) {
            m2.s("MicroMsg.AppBrandPrivacyManagePage", "onItemClick, position: " + i16 + ", username is empty", null);
            return;
        }
        d dVar = AppBrandPrivacyManagePage.f84712e;
        AppBrandPrivacyManagePage appBrandPrivacyManagePage = this.f354687b;
        appBrandPrivacyManagePage.getClass();
        m2.j("MicroMsg.AppBrandPrivacyManagePage", "openSetting, username: " + str, null);
        Intent intent = new Intent(rc1.c.d(appBrandPrivacyManagePage), (Class<?>) AppBrandAuthorizeUI.class);
        intent.putExtra("key_username", str);
        intent.putExtra("key_app_authorize_jsapi", false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(appBrandPrivacyManagePage, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage", o9.NAME, "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        appBrandPrivacyManagePage.startActivity((Intent) arrayList.get(0));
        ie0.a.f(appBrandPrivacyManagePage, "com/tencent/mm/plugin/appbrand/ui/privacy/manage/AppBrandPrivacyManagePage", o9.NAME, "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
