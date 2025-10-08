package com.tencent.mm.plugin.profile.half_screen;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f144662d;

    /* renamed from: e */
    public final /* synthetic */ PhonePreviewUI f144663e;

    public c1(String str, PhonePreviewUI phonePreviewUI) {
        this.f144662d = str;
        this.f144663e = phonePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/half_screen/PhonePreviewUI$loadCustomView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setFlags(268435456);
        intent.setData(Uri.parse("tel:" + this.f144662d));
        try {
            AppCompatActivity context = this.f144663e.getContext();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/profile/half_screen/PhonePreviewUI$loadCustomView$1$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/profile/half_screen/PhonePreviewUI$loadCustomView$1$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (ActivityNotFoundException unused) {
            m2.e("MicroMsg.ProfileMobilePhoneView", "ActivityNotFoundException!", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/half_screen/PhonePreviewUI$loadCustomView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
