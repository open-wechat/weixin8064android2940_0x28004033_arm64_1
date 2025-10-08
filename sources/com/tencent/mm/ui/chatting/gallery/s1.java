package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes4.dex */
public class s1 implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final Runnable f189315d = new r1(this);

    /* renamed from: e */
    public final /* synthetic */ ImageGalleryGridUI f189316e;

    public s1(ImageGalleryGridUI imageGalleryGridUI) {
        this.f189316e = imageGalleryGridUI;
    }

    public void a(boolean z16) throws Resources.NotFoundException {
        Runnable runnable = this.f189315d;
        ImageGalleryGridUI imageGalleryGridUI = this.f189316e;
        if (!z16) {
            imageGalleryGridUI.f188603p.removeCallbacks(runnable);
            imageGalleryGridUI.f188603p.postDelayed(runnable, 256L);
            return;
        }
        imageGalleryGridUI.f188603p.removeCallbacks(runnable);
        if (imageGalleryGridUI.f188603p.getVisibility() != 0) {
            imageGalleryGridUI.f188603p.clearAnimation();
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(imageGalleryGridUI.getContext(), R.anim.bc);
            imageGalleryGridUI.f188603p.setVisibility(0);
            imageGalleryGridUI.f188603p.startAnimation(animationLoadAnimation);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        String strD;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI$5", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ImageGalleryGridUI imageGalleryGridUI = this.f189316e;
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) imageGalleryGridUI.f188600m.getItem(i16);
        if (i8Var == null) {
            strD = null;
        } else {
            strD = com.tencent.mm.ui.gridviewheaders.a.e().d(new Date(i8Var.getCreateTime()), imageGalleryGridUI);
        }
        imageGalleryGridUI.f188603p.setText(strD);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI$5", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI$5", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (1 == i16) {
            a(true);
        } else if (i16 == 0) {
            a(false);
        }
        vu0.a.b().n(i16);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridUI$5", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
