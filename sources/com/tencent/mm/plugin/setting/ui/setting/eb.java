package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class eb implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ rb f151526d;

    public eb(rb rbVar) {
        this.f151526d = rbVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        rb rbVar = this.f151526d;
        Intent intent = new Intent(rbVar.getContext(), (Class<?>) RegByMobileSetPwdUI.class);
        String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
        if (ga5.a.f236988a.a()) {
            intent.putExtra("kintent_hint", rbVar.getString(R.string.j0c));
        } else {
            intent.putExtra("kintent_hint", rbVar.getString(R.string.j0d));
        }
        intent.putExtra("from_unbind", true);
        Activity context = rbVar.getContext();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(1);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsEmailCgiUIC$onSceneEnd$16", "onClick", "(Landroid/content/DialogInterface;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }
}
