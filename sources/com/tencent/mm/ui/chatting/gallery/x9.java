package com.tencent.mm.ui.chatting.gallery;

import android.content.Intent;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class x9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f189527d;

    /* renamed from: e */
    public final /* synthetic */ z9 f189528e;

    public x9(z9 z9Var, String str) {
        this.f189528e = z9Var;
        this.f189527d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f189527d;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        z9 z9Var = this.f189528e;
        if (zK0) {
            tw4.e1.i(z9Var.f189567d.f188952b.f189142g, R.string.k7_, R.string.b58);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        com.tencent.mm.sdk.platformtools.i1.e(z9Var.f189567d.f188952b.f189142g, intent, new com.tencent.mm.vfs.r6(str), "video/*", false);
        try {
            ImageGalleryUI imageGalleryUI = z9Var.f189567d.f188952b.f189142g;
            Intent intentCreateChooser = Intent.createChooser(intent, imageGalleryUI.getContext().getString(R.string.cdy));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentCreateChooser);
            Collections.reverse(arrayList);
            ie0.a.d(imageGalleryUI, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            imageGalleryUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(imageGalleryUI, "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$1$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryViewHolder", "startActivity fail, activity not found", null);
            tw4.e1.i(z9Var.f189567d.f188952b.f189142g, R.string.cbm, R.string.cbn);
        }
    }
}
