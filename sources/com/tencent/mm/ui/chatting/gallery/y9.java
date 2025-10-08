package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.u26;

/* loaded from: classes3.dex */
public class y9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z9 f189552d;

    public y9(z9 z9Var) {
        this.f189552d = z9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z9 z9Var = this.f189552d;
        View view = z9Var.f189567d.f188960j;
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        if (z9Var.f189567d.f188960j.getTag() != null && (z9Var.f189567d.f188960j.getTag() instanceof aw0.t2)) {
            aw0.t2 t2Var = (aw0.t2) z9Var.f189567d.f188960j.getTag();
            u26 u26Var = t2Var.E;
            if (u26Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(u26Var.f411249d)) {
                View view2 = z9Var.f189567d.f188960j;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            u26 u26Var2 = t2Var.E;
            if (u26Var2 != null && !com.tencent.mm.sdk.platformtools.x8.K0(u26Var2.f411251f) && !com.tencent.mm.sdk.platformtools.x8.K0(t2Var.E.f411252g)) {
                View view3 = z9Var.f189567d.f188960j;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
        }
        View view4 = z9Var.f189567d.f188960j;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/ui/chatting/gallery/ImageGalleryViewHolder$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = z9Var.f189567d.f188960j;
        view5.startAnimation(AnimationUtils.loadAnimation(view5.getContext(), R.anim.bc));
    }
}
