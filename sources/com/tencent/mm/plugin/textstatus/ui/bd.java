package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class bd implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f163810d;

    public bd(Context context) {
        this.f163810d = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        f64.o oVar = f64.o.f226133a;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            f64.o.h(oVar, 43L, null, 0, null, null, null, 0, 0L, 0L, null, null, null, null, null, 16382, null);
            q54.a.f333369a.a(this.f163810d, 8, false);
            return;
        }
        f64.o.h(oVar, 42L, null, 0, null, null, null, 0, 0L, 0L, null, null, null, null, null, 16382, null);
        Intent intent = new Intent();
        Context context = this.f163810d;
        intent.putExtra(gl.d4.COL_USERNAME, tf1.a.a());
        intent.setClass(context, TextStatusHistoryActivity.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusOtherTopicFriendsActivity$Companion$showMoreOptionBottomSheet$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/textstatus/ui/TextStatusOtherTopicFriendsActivity$Companion$showMoreOptionBottomSheet$1$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
