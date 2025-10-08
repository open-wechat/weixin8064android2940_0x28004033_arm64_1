package com.tencent.mm.pluginsdk.ui.span;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import tw4.t4;

/* loaded from: classes.dex */
public class n0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ Context f180800d;

    public n0(Context context) {
        this.f180800d = context;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + menuItem.getTitle().toString().replace(" ", "").replace("(", "").replace(")", "").replace("-", "")));
        intent.addFlags(268435456);
        if (x8.I0(this.f180800d, intent, true, false)) {
            try {
                Context context = this.f180800d;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/span/MailPhoneMenuHelper$5", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/pluginsdk/ui/span/MailPhoneMenuHelper$5", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception e16) {
                m2.n("MicroMsg.MailPhoneMenuHelper", e16, "", new Object[0]);
            }
        }
    }
}
