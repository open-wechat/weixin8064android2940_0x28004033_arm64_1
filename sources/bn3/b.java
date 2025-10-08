package bn3;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import tw4.t4;

/* loaded from: classes.dex */
public final class b implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f17124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f17125e;

    public b(gj4.j jVar, String str) {
        this.f17124d = jVar;
        this.f17125e = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        c cVar = c.f17126e;
        String str = this.f17125e;
        gj4.j jVar = this.f17124d;
        if (itemId != 0) {
            if (itemId != 1) {
                return;
            }
            c.e(cVar, jVar.f247396a, str);
            g0.INSTANCE.kvStat(10114, "1");
            return;
        }
        if (!cVar.f()) {
            c.e(cVar, jVar.f247396a, str);
            g0.INSTANCE.kvStat(10114, "1");
            return;
        }
        Context context = jVar.f247396a;
        Intent intent = new Intent("android.intent.action.INSERT");
        intent.setType("vnd.android.cursor.dir/contact");
        intent.putExtra("phone", str);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/scanner/box/jsapi/JsApiAddToAddressBook", "phoneCreateContact", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/scanner/box/jsapi/JsApiAddToAddressBook", "phoneCreateContact", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception e16) {
            m2.n("MicroMsg.JsApiOpenDialPad", e16, "", new Object[0]);
        }
        g0.INSTANCE.kvStat(10113, "1");
    }
}
