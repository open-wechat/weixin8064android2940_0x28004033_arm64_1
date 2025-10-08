package jq4;

import android.os.Process;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.x8;
import ft2.o1;
import ft2.p0;
import ft2.y1;
import java.util.ArrayList;
import st2.a0;

/* loaded from: classes10.dex */
public final class d extends t2 {

    /* renamed from: d */
    public final /* synthetic */ h f282304d;

    /* renamed from: e */
    public final /* synthetic */ GridLayoutManager f282305e;

    public d(h hVar, GridLayoutManager gridLayoutManager) {
        this.f282304d = hVar;
        this.f282305e = gridLayoutManager;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/AlbumFileUIC$initView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (1 == i16) {
            p0.g().b();
        } else {
            h hVar = this.f282304d;
            if (i16 == 0) {
                GridLayoutManager gridLayoutManager = this.f282305e;
                hVar.f282323u = gridLayoutManager.w();
                hVar.f282324v = gridLayoutManager.y();
                int i17 = hVar.f282323u;
                int i18 = hVar.f282324v;
                iq4.q qVar = hVar.f282318p;
                if (qVar != null) {
                    int iY = qVar.y();
                    y1 y1Var = y1.f233558d;
                    y1.f233558d.b(o1.f233469d, hVar.f282323u, hVar.f282324v, iY);
                }
            } else if (2 == i16) {
                WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcAlbumScrollEnable(), hVar.f282325w);
                hVar.f282325w = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcAlbumScrollEnable(), WXHardCoderJNI.getInstance().getHcAlbumScrollDelay(), WXHardCoderJNI.getInstance().getHcAlbumScrollCPU(), WXHardCoderJNI.getInstance().getHcAlbumScrollIO(), WXHardCoderJNI.getInstance().getHcAlbumScrollThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcAlbumScrollTimeout(), 702, WXHardCoderJNI.getInstance().getHcAlbumScrollAction(), "FS.AlbumFileUIC");
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/AlbumFileUIC$initView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/AlbumFileUIC$initView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        GridLayoutManager gridLayoutManager = this.f282305e;
        int iW = gridLayoutManager.w();
        int iY = gridLayoutManager.y();
        h hVar = this.f282304d;
        int i18 = hVar.f282323u;
        int i19 = hVar.f282324v;
        if (hVar.f282323u != iW || hVar.f282324v != iY) {
            hVar.f282323u = iW;
            hVar.f282324v = iY;
            ArrayList arrayList2 = new ArrayList();
            int i26 = hVar.f282323u;
            int i27 = hVar.f282324v;
            if (i26 <= i27) {
                while (true) {
                    iq4.q qVar = hVar.f282318p;
                    GalleryItem$MediaItem galleryItem$MediaItemX = qVar != null ? qVar.x(i26) : null;
                    if (galleryItem$MediaItemX != null && !x8.K0(galleryItem$MediaItemX.n())) {
                        arrayList2.add(a0.d(galleryItem$MediaItemX.n(), null, -1));
                    }
                    if (i26 == i27) {
                        break;
                    } else {
                        i26++;
                    }
                }
            }
            arrayList2.size();
            p0.g().d(arrayList2);
            if (i17 != 0) {
                hVar.f282322t = i17 < 0 ? o1.f233470e : o1.f233471f;
                o1 o1Var = hVar.f282322t;
                iq4.q qVar2 = hVar.f282318p;
                if (qVar2 != null) {
                    int iY2 = qVar2.y();
                    y1 y1Var = y1.f233558d;
                    y1.f233558d.b(hVar.f282322t, hVar.f282323u, hVar.f282324v, iY2);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/AlbumFileUIC$initView$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
