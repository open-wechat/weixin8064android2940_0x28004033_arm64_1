package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class qa implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SharedPreferences f195153d;

    /* renamed from: e */
    public final /* synthetic */ Context f195154e;

    /* renamed from: f */
    public final /* synthetic */ boolean f195155f;

    /* renamed from: g */
    public final /* synthetic */ int f195156g;

    /* renamed from: h */
    public final /* synthetic */ int f195157h;

    public qa(SharedPreferences sharedPreferences, Context context, boolean z16, int i16, int i17) {
        this.f195153d = sharedPreferences;
        this.f195154e = context;
        this.f195155f = z16;
        this.f195156g = i16;
        this.f195157h = i17;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SharedPreferences sharedPreferences = this.f195153d;
        sharedPreferences.edit().putInt("show_rating_flag", 4).commit();
        String str = "market://details?id=" + com.tencent.mm.sdk.platformtools.a3.f181961b;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        Context context = this.f195154e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/conversation/RatingDialogHelper$3", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/conversation/RatingDialogHelper$3", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        sharedPreferences.edit().putBoolean("show_rating_again", false).commit();
        ua.f195245a = null;
        boolean z16 = this.f195155f;
        int i17 = this.f195157h;
        int i18 = this.f195156g;
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11216, 5, Integer.valueOf(i18), Integer.valueOf(i17));
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11216, 4, Integer.valueOf(i18), Integer.valueOf(i17));
        }
    }
}
