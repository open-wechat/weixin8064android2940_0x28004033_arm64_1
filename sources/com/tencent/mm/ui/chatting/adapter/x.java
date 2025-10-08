package com.tencent.mm.ui.chatting.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import nt0.s9;

/* loaded from: classes7.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f186817d;

    public x(z zVar, a0 a0Var) {
        this.f186817d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof Integer)) {
            m2.e("MicroMsg.MediaHistoryGalleryAdapter", "getTag is %s", view.getTag());
            ie0.a.h(this, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        z zVar = this.f186817d;
        w wVarV = zVar.f186826n.v(((Integer) view.getTag()).intValue());
        if (wVarV == null) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        a0 a0Var = zVar.f186826n;
        a0Var.getClass();
        Intent intent = new Intent();
        intent.putExtra("key_biz_chat_id", a0Var.f186747n);
        intent.putExtra("key_is_biz_chat", a0Var.f186746m);
        intent.putExtra("KOpenArticleSceneFromScene", 140);
        if (wVarV == null) {
            m2.e("MicroMsg.MediaHistoryGalleryAdapter", "[enterGallery] item == null", null);
        } else {
            i8 i8Var = wVarV.f186811b;
            if (i8Var != null) {
                if (!((fn.e) ((iz4.e) n0.c(iz4.e.class))).Ia(view.getContext(), i8Var.G, null)) {
                    Context context = a0Var.f186740d;
                    int i16 = context.getResources().getConfiguration().orientation;
                    int[] iArr = new int[2];
                    int width = view.getWidth();
                    int height = view.getHeight();
                    view.getLocationInWindow(iArr);
                    intent.addFlags(536870912);
                    str = "(Landroid/view/View;)V";
                    str2 = "onClick";
                    intent.putExtra("img_gallery_msg_id", i8Var.getMsgId()).putExtra("img_gallery_msg_svr_id", i8Var.P0()).putExtra("img_gallery_talker", i8Var.V0()).putExtra("img_gallery_chatroom_name", i8Var.V0()).putExtra("img_gallery_orientation", i16);
                    intent.putExtra("img_gallery_width", width).putExtra("img_gallery_height", height).putExtra("img_gallery_left", iArr[0]).putExtra("img_gallery_top", iArr[1]).putExtra("img_gallery_enter_from_grid", true);
                    if (s9.L(i8Var)) {
                        intent.putExtra("msg_type", 2);
                    }
                    oq4.l.u(context, "com.tencent.mm.ui.chatting.gallery.ImageGalleryUI", intent, null);
                    ((Activity) context).overridePendingTransition(0, 0);
                }
                ie0.a.h(this, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder$1", "android/view/View$OnClickListener", str2, str);
            }
            m2.e("MicroMsg.MediaHistoryGalleryAdapter", "[enterGallery] msg == null", null);
        }
        str = "(Landroid/view/View;)V";
        str2 = "onClick";
        ie0.a.h(this, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder$1", "android/view/View$OnClickListener", str2, str);
    }
}
