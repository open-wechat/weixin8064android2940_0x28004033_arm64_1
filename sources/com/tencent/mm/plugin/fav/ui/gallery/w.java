package com.tencent.mm.plugin.fav.ui.gallery;

import android.content.res.Resources;
import android.os.Process;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.R;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes13.dex */
public class w extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f95456d = new v(this);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f95457e;

    public w(i0 i0Var) {
        this.f95457e = i0Var;
    }

    public void b(boolean z16) throws Resources.NotFoundException {
        Runnable runnable = this.f95456d;
        i0 i0Var = this.f95457e;
        if (!z16) {
            i0Var.f95377d.removeCallbacks(runnable);
            i0Var.f95377d.postDelayed(runnable, 256L);
            return;
        }
        i0Var.f95377d.removeCallbacks(runnable);
        if (i0Var.f95377d.getVisibility() != 0) {
            i0Var.f95377d.clearAnimation();
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(i0Var.f95385l, R.anim.f34630bc);
            i0Var.f95377d.setVisibility(0);
            i0Var.f95377d.startAnimation(animationLoadAnimation);
        }
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/gallery/FavMediaHistoryGallery$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        if (1 == i16) {
            b(true);
            WXHardCoderJNI wXHardCoderJNI = WXHardCoderJNI.getInstance();
            boolean hcMediaGalleryScrollEnable = WXHardCoderJNI.getInstance().getHcMediaGalleryScrollEnable();
            i0 i0Var = this.f95457e;
            wXHardCoderJNI.stopPerformance(hcMediaGalleryScrollEnable, i0Var.f95384k);
            i0Var.f95384k = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcMediaGalleryScrollEnable(), WXHardCoderJNI.getInstance().getHcMediaGalleryScrollDelay(), WXHardCoderJNI.getInstance().getHcMediaGalleryScrollCPU(), WXHardCoderJNI.getInstance().getHcMediaGalleryScrollIO(), WXHardCoderJNI.getInstance().getHcMediaGalleryScrollThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcMediaGalleryScrollTimeout(), 703, WXHardCoderJNI.getInstance().getHcMediaGalleryScrollAction(), "MicroMsg.MediaHistoryGalleryUI");
        } else if (i16 == 0) {
            b(false);
        }
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            ((LinearLayoutManager) recyclerView.getLayoutManager()).w();
            vu0.a.b().n(i16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/gallery/FavMediaHistoryGallery$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/gallery/FavMediaHistoryGallery$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        i0 i0Var = this.f95457e;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((r1) i0Var.f95374a).c(i0Var.f95385l);
        f1 f1Var = ((r1) i0Var.f95374a).f95443d;
        w0 w0VarV = f1Var.v(linearLayoutManager.w());
        if (w0VarV == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/gallery/FavMediaHistoryGallery$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        String strC = com.tencent.mm.ui.gridviewheaders.a.e().c(new Date(w0VarV.f95461d), f1Var.f95356d);
        TextView textView = i0Var.f95377d;
        boolean z16 = x8.f182599a;
        if (strC == null) {
            strC = "";
        }
        textView.setText(strC);
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/gallery/FavMediaHistoryGallery$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
