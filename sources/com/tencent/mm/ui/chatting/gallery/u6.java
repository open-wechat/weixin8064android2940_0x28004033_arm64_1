package com.tencent.mm.ui.chatting.gallery;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class u6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.g1 f189390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189391e;

    public u6(ImageGalleryUI imageGalleryUI, rn0.g1 g1Var) {
        this.f189391e = imageGalleryUI;
        this.f189390d = g1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$74", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rn0.g1 g1Var = this.f189390d;
        if (g1Var == null || com.tencent.mm.sdk.platformtools.x8.K0(g1Var.f399823p)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryUI", "srcUserName is null", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$74", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", g1Var.f399823p);
        intent.putExtra("Contact_Scene", 163);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        ImageGalleryUI imageGalleryUI = this.f189391e;
        oq4.l.j(imageGalleryUI.f188641h.f189142g, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18589, 1, Integer.valueOf(imageGalleryUI.P7()));
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryUI$74", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
