package com.tencent.mm.pluginsdk.ui.span;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import tw4.t4;

/* loaded from: classes.dex */
public class k0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f180790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f180791e;

    public k0(Context context, String str) {
        this.f180790d = context;
        this.f180791e = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        Context context = this.f180790d;
        String str = this.f180791e;
        if (itemId == 1) {
            Intent intent = new Intent();
            intent.putExtra("composeType", 4);
            intent.putExtra("toList", new String[]{str.substring(0, str.indexOf(64)) + " " + str});
            oq4.l.j(context, "qqmail", ".ui.ComposeUI", intent, null);
            return;
        }
        if (itemId != 2) {
            if (itemId != 3) {
                return;
            }
            if (!x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.b0.e(str);
            }
            tw4.e1.S(context, context.getString(R.string.f46332st));
            return;
        }
        Context context2 = this.f180790d;
        Intent intent2 = new Intent("android.intent.action.SENDTO");
        intent2.setData(Uri.parse("mailto:"));
        intent2.putExtra("android.intent.extra.EMAIL", new String[]{str});
        if (!x8.I0(context2, intent2, true, false)) {
            tw4.e1.m(context2, R.string.b4u, R.string.f46545yv, new i0());
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/span/MailPhoneMenuHelper", "emailByDefault", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/pluginsdk/ui/span/MailPhoneMenuHelper", "emailByDefault", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (ActivityNotFoundException e16) {
            m2.e("MicroMsg.MailPhoneMenuHelper", "ActivityNotFoundException:" + e16, null);
            tw4.e1.m(context2, R.string.b4u, R.string.f46545yv, new h0());
        } catch (Exception e17) {
            m2.n("MicroMsg.MailPhoneMenuHelper", e17, "", new Object[0]);
        }
    }
}
