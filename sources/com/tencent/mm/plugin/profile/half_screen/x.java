package com.tencent.mm.plugin.profile.half_screen;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.repairer.config.remark.RepairerConfigRemarkImageLegoPreview;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.ContactRemarkImagePreviewUI;
import com.tencent.mm.ui.media.MediaGalleryContainerUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModImageDescriptionUI f144779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ModImageDescriptionUI modImageDescriptionUI) {
        super(1);
        this.f144779d = modImageDescriptionUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rf3.h it = (rf3.h) obj;
        kotlin.jvm.internal.o.g(it, "it");
        t tVar = ModImageDescriptionUI.f144638w;
        ModImageDescriptionUI modImageDescriptionUI = this.f144779d;
        d3 d3Var = modImageDescriptionUI.f144630m;
        if (d3Var != null) {
            List list = modImageDescriptionUI.f144641t;
            ArrayList arrayList = new ArrayList();
            Iterator it5 = ((ArrayList) list).iterator();
            while (it5.hasNext()) {
                String str = ((rf3.h) it5.next()).f344946h;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            int iIndexOf = arrayList2.indexOf(it.f344946h);
            if (iIndexOf >= 0 && !arrayList2.isEmpty()) {
                if (arrayList2.size() <= iIndexOf) {
                    iIndexOf = arrayList2.size() - 1;
                }
                boolean z16 = modImageDescriptionUI.f144633p;
                m2.j("MicroMsg.ProfileUtilsKt", "Contact remark image: " + d3Var.f248412s1 + ", path: " + ph5.n0.e0(arrayList2, ", ", null, null, 0, null, com.tencent.mm.plugin.profile.g1.f144620d, 30, null), null);
                Intent intent = new Intent(modImageDescriptionUI, (Class<?>) ContactRemarkImagePreviewUI.class);
                intent.putExtra("Contact_User", d3Var.h1());
                intent.putExtra("remark_image_path", arrayList2);
                intent.putExtra("selected_item", iIndexOf);
                intent.putExtra("view_only", z16);
                if (qy1.d.g().c(new RepairerConfigRemarkImageLegoPreview()) == 1) {
                    Intent intent2 = new Intent(modImageDescriptionUI, (Class<?>) MediaGalleryContainerUI.class);
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        intent2.putExtras(extras);
                    }
                    d05.j0.a(intent2, g25.h.class);
                    if (z16) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(intent2);
                        Collections.reverse(arrayList3);
                        ie0.a.d(modImageDescriptionUI, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ProfileUtilsKt", "jumpToImageGallery", "(Lcom/tencent/mm/storage/Contact;Landroid/content/Context;ILjava/util/ArrayList;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        modImageDescriptionUI.startActivity((Intent) arrayList3.get(0));
                        ie0.a.f(modImageDescriptionUI, "com/tencent/mm/plugin/profile/ProfileUtilsKt", "jumpToImageGallery", "(Lcom/tencent/mm/storage/Contact;Landroid/content/Context;ILjava/util/ArrayList;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList4.add(400);
                        arrayList4.add(intent2);
                        Collections.reverse(arrayList4);
                        ie0.a.k(modImageDescriptionUI, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ProfileUtilsKt", "jumpToImageGallery", "(Lcom/tencent/mm/storage/Contact;Landroid/content/Context;ILjava/util/ArrayList;Z)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                    }
                } else if (z16) {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(intent);
                    Collections.reverse(arrayList5);
                    ie0.a.d(modImageDescriptionUI, arrayList5.toArray(), "com/tencent/mm/plugin/profile/ProfileUtilsKt", "jumpToImageGallery", "(Lcom/tencent/mm/storage/Contact;Landroid/content/Context;ILjava/util/ArrayList;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    modImageDescriptionUI.startActivity((Intent) arrayList5.get(0));
                    ie0.a.f(modImageDescriptionUI, "com/tencent/mm/plugin/profile/ProfileUtilsKt", "jumpToImageGallery", "(Lcom/tencent/mm/storage/Contact;Landroid/content/Context;ILjava/util/ArrayList;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList6.add(400);
                    arrayList6.add(intent);
                    Collections.reverse(arrayList6);
                    ie0.a.k(modImageDescriptionUI, arrayList6.toArray(), "com/tencent/mm/plugin/profile/ProfileUtilsKt", "jumpToImageGallery", "(Lcom/tencent/mm/storage/Contact;Landroid/content/Context;ILjava/util/ArrayList;Z)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
