package com.tencent.mm.plugin.mv.ui.view;

import android.os.Process;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class i0 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FirstRowLayoutManager f143056e;

    public i0(MusicMVCardChooseView musicMVCardChooseView, FirstRowLayoutManager firstRowLayoutManager) {
        this.f143055d = musicMVCardChooseView;
        this.f143056e = firstRowLayoutManager;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initAlbumChooseArea$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (1 == i16) {
            ((ft2.q0) ((ft2.h1) bv4.n0.c(ft2.h1.class))).getClass();
            ft2.p0.g().b();
        } else {
            MusicMVCardChooseView musicMVCardChooseView = this.f143055d;
            if (i16 == 0) {
                FirstRowLayoutManager firstRowLayoutManager = this.f143056e;
                musicMVCardChooseView.Q = firstRowLayoutManager.w();
                musicMVCardChooseView.R = firstRowLayoutManager.y();
                cb3.t tVar = musicMVCardChooseView.f142808f;
                if (tVar != null) {
                    int iW = tVar.w();
                    ft2.p1 p1Var = (ft2.p1) bv4.n0.c(ft2.p1.class);
                    ft2.o1 o1Var = ft2.o1.f233469d;
                    int i17 = musicMVCardChooseView.Q;
                    int i18 = musicMVCardChooseView.R;
                    ((ft2.z1) p1Var).getClass();
                    ft2.y1.f233558d.b(o1Var, i17, i18, iW);
                }
            } else if (2 == i16) {
                WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcAlbumScrollEnable(), musicMVCardChooseView.S);
                musicMVCardChooseView.S = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcAlbumScrollEnable(), WXHardCoderJNI.getInstance().getHcAlbumScrollDelay(), WXHardCoderJNI.getInstance().getHcAlbumScrollCPU(), WXHardCoderJNI.getInstance().getHcAlbumScrollIO(), WXHardCoderJNI.getInstance().getHcAlbumScrollThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcAlbumScrollTimeout(), 702, WXHardCoderJNI.getInstance().getHcAlbumScrollAction(), "MicroMsg.Mv.MusicMVCardChooseView");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initAlbumChooseArea$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initAlbumChooseArea$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        FirstRowLayoutManager firstRowLayoutManager = this.f143056e;
        int iW = firstRowLayoutManager.w();
        int iY = firstRowLayoutManager.y();
        MusicMVCardChooseView musicMVCardChooseView = this.f143055d;
        int i18 = musicMVCardChooseView.Q;
        int i19 = musicMVCardChooseView.R;
        if (i18 != iW || i19 != iY) {
            musicMVCardChooseView.Q = iW;
            musicMVCardChooseView.R = iY;
            ArrayList arrayList2 = new ArrayList();
            int i26 = musicMVCardChooseView.Q;
            int i27 = musicMVCardChooseView.R;
            if (i26 <= i27) {
                while (true) {
                    cb3.t tVar = musicMVCardChooseView.f142808f;
                    GalleryItem$MediaItem galleryItem$MediaItemV = tVar != null ? tVar.v(i26) : null;
                    if (galleryItem$MediaItemV != null && !x8.K0(galleryItem$MediaItemV.n())) {
                        String strN = galleryItem$MediaItemV.n();
                        if (strN == null) {
                            throw new NullPointerException("getDecodeTaskKey filePath is null!!!");
                        }
                        arrayList2.add(strN + musicMVCardChooseView.K + "");
                    }
                    if (i26 == i27) {
                        break;
                    } else {
                        i26++;
                    }
                }
            }
            arrayList2.size();
            ((ft2.q0) ((ft2.h1) bv4.n0.c(ft2.h1.class))).getClass();
            ft2.p0.g().d(arrayList2);
            if (i17 != 0) {
                musicMVCardChooseView.T = i17 < 0 ? ft2.o1.f233470e : ft2.o1.f233471f;
                cb3.t tVar2 = musicMVCardChooseView.f142808f;
                if (tVar2 != null) {
                    int iW2 = tVar2.w();
                    ft2.p1 p1Var = (ft2.p1) bv4.n0.c(ft2.p1.class);
                    ft2.o1 state = musicMVCardChooseView.T;
                    int i28 = musicMVCardChooseView.Q;
                    int i29 = musicMVCardChooseView.R;
                    ((ft2.z1) p1Var).getClass();
                    kotlin.jvm.internal.o.g(state, "state");
                    ft2.y1.f233558d.b(state, i28, i29, iW2);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$initAlbumChooseArea$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
