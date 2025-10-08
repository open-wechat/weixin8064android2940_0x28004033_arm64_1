package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;
import android.os.Process;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes7.dex */
public class ka extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f189080d = new ja(this);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaHistoryGalleryUI f189081e;

    public ka(MediaHistoryGalleryUI mediaHistoryGalleryUI) {
        this.f189081e = mediaHistoryGalleryUI;
    }

    public void b(boolean z16) throws Resources.NotFoundException {
        Runnable runnable = this.f189080d;
        MediaHistoryGalleryUI mediaHistoryGalleryUI = this.f189081e;
        if (!z16) {
            mediaHistoryGalleryUI.f188761h.removeCallbacks(runnable);
            mediaHistoryGalleryUI.f188761h.postDelayed(runnable, 256L);
            return;
        }
        mediaHistoryGalleryUI.f188761h.removeCallbacks(runnable);
        if (mediaHistoryGalleryUI.f188761h.getVisibility() != 0) {
            mediaHistoryGalleryUI.f188761h.clearAnimation();
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(mediaHistoryGalleryUI.getContext(), R.anim.f34630bc);
            mediaHistoryGalleryUI.f188761h.setVisibility(0);
            mediaHistoryGalleryUI.f188761h.startAnimation(animationLoadAnimation);
        }
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) throws Resources.NotFoundException {
        ox4.c cVar;
        com.tencent.mm.ui.chatting.adapter.a0 a0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        MediaHistoryGalleryUI mediaHistoryGalleryUI = this.f189081e;
        if (1 == i16) {
            b(true);
            WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcMediaGalleryScrollEnable(), mediaHistoryGalleryUI.f188769s);
            mediaHistoryGalleryUI.f188769s = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcMediaGalleryScrollEnable(), WXHardCoderJNI.getInstance().getHcMediaGalleryScrollDelay(), WXHardCoderJNI.getInstance().getHcMediaGalleryScrollCPU(), WXHardCoderJNI.getInstance().getHcMediaGalleryScrollIO(), WXHardCoderJNI.getInstance().getHcMediaGalleryScrollThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcMediaGalleryScrollTimeout(), 703, WXHardCoderJNI.getInstance().getHcMediaGalleryScrollAction(), "MicroMsg.MediaHistoryGalleryUI");
        } else if (i16 == 0) {
            b(false);
        }
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            if (((LinearLayoutManager) recyclerView.getLayoutManager()).w() == 0 && !mediaHistoryGalleryUI.f188770t && (cVar = mediaHistoryGalleryUI.f188758e) != null && (a0Var = mediaHistoryGalleryUI.f188759f) != null && !a0Var.f186748o) {
                ((com.tencent.mm.ui.chatting.presenter.u1) cVar).i(false, -1);
            }
            mediaHistoryGalleryUI.f188770t = false;
            vu0.a.b().n(i16);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        MediaHistoryGalleryUI mediaHistoryGalleryUI = this.f189081e;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((com.tencent.mm.ui.chatting.presenter.u1) mediaHistoryGalleryUI.f188758e).d(mediaHistoryGalleryUI);
        com.tencent.mm.ui.chatting.adapter.a0 a0Var = ((com.tencent.mm.ui.chatting.presenter.u1) mediaHistoryGalleryUI.f188758e).f190020i;
        com.tencent.mm.ui.chatting.adapter.w wVarV = a0Var.v(linearLayoutManager.w());
        if (wVarV == null) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        String strD = com.tencent.mm.ui.gridviewheaders.a.e().d(new Date(wVarV.f186813d), a0Var.f186740d);
        TextView textView = mediaHistoryGalleryUI.f188761h;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strD == null) {
            strD = "";
        }
        textView.setText(strD);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/MediaHistoryGalleryUI$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
