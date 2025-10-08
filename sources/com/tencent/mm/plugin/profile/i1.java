package com.tencent.mm.plugin.profile;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import tw4.t4;

/* loaded from: classes.dex */
public final class i1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f144788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f144789e;

    public i1(String str, Context context) {
        this.f144788d = str;
        this.f144789e = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str = this.f144788d;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            Context context = this.f144789e;
            com.tencent.mm.sdk.platformtools.b0.d(context, null, str, null);
            co.a.makeText(context, context.getResources().getString(R.string.f46332st), 0).show();
            return;
        }
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setFlags(268435456);
        intent.setData(Uri.parse("tel:" + str));
        try {
            Context context2 = this.f144789e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/profile/ProfileUtilsKt$showBottomSheetCall$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/profile/ProfileUtilsKt$showBottomSheetCall$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (ActivityNotFoundException unused) {
            m2.e("MicroMsg.ProfileMobilePhoneView", "ActivityNotFoundException!", null);
        }
    }
}
