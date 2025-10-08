package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.repairer.config.chatting.RepairerConfigC2CLiveAlbumAutoEnableConfig;
import com.tencent.mm.repairer.config.chatting.RepairerConfigC2CLiveImageSend;
import com.tencent.mm.ui.MMFragment;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class v7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a8 f180280d;

    public v7(a8 a8Var) {
        this.f180280d = a8Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        s7 s7Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/RecentImageBubble$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a8 a8Var = this.f180280d;
        z7 z7Var = a8Var.f179883m;
        if (z7Var != null && (s7Var = a8Var.f179873c) != null) {
            r0 r0Var = (r0) z7Var;
            r0Var.getClass();
            String str = s7Var.f180220b;
            Intent intent = new Intent();
            ArrayList<String> arrayList2 = new ArrayList<>(1);
            arrayList2.add(str);
            ArrayList<String> arrayList3 = new ArrayList<>(1);
            arrayList3.add(String.valueOf(s7Var.f180219a));
            ChatFooter chatFooter = r0Var.f180196b;
            String str2 = chatFooter.N2;
            if (str2 != null) {
                intent.putExtra("GalleryUI_FromUser", str2);
            }
            String str3 = chatFooter.O2;
            if (str3 != null) {
                intent.putExtra("GalleryUI_ToUser", str3);
            }
            intent.putExtra("query_source_type", 3);
            intent.putExtra("preview_image", true);
            intent.putStringArrayListExtra("preview_image_list", arrayList2);
            boolean z16 = false;
            boolean z17 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigC2CLiveImageSend()) == 1;
            if (z17) {
                intent.putStringArrayListExtra("preview_image_media_id_list", arrayList3);
            }
            if ((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigC2CLiveAlbumAutoEnableConfig()) == 1) && z17) {
                z16 = true;
            }
            intent.putExtra("Gallery_LivePhoto_Auto_Enable", z16);
            intent.putExtra("key_from_c2c_recently_quickly_send", true);
            intent.putExtra("max_select_count", 1);
            intent.addFlags(67108864);
            MMFragment mMFragment = chatFooter.B2;
            if (mMFragment != null) {
                oq4.l.p(mMFragment, "gallery", ".ui.GalleryEntryUI", intent, 217);
            } else {
                oq4.l.n(r0Var.f180195a, "gallery", ".ui.GalleryEntryUI", intent, 217);
            }
        }
        a8Var.f179878h.dismiss();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/RecentImageBubble$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
