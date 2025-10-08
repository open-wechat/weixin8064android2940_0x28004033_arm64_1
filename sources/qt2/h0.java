package qt2;

import android.os.Process;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTecReportStruct;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h0 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final rt2.s0 f339843d;

    /* renamed from: e */
    public final rt2.h0 f339844e;

    /* renamed from: f */
    public final Runnable f339845f;

    /* renamed from: g */
    public final /* synthetic */ GridLayoutManager f339846g;

    /* renamed from: h */
    public final /* synthetic */ AlbumPreviewUI f339847h;

    public h0(AlbumPreviewUI albumPreviewUI, GridLayoutManager gridLayoutManager) {
        this.f339847h = albumPreviewUI;
        this.f339846g = gridLayoutManager;
        AppCompatActivity activity = albumPreviewUI.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f339843d = (rt2.s0) d05.z.f207384a.a(activity).e(rt2.s0.class);
        AppCompatActivity activity2 = albumPreviewUI.getContext();
        kotlin.jvm.internal.o.g(activity2, "activity");
        this.f339844e = (rt2.h0) d05.z.f207384a.a(activity2).e(rt2.h0.class);
        this.f339845f = new g0(this);
    }

    public final String a() {
        AlbumPreviewUI albumPreviewUI = this.f339847h;
        String strY = albumPreviewUI.f130129m.y(this.f339846g.w());
        if (x8.K0(strY) || !strY.equals("album_business_bubble_media_by_coordinate")) {
            return strY;
        }
        return albumPreviewUI.f130150x0 + "\u9644\u8fd1\u7684\u7167\u7247\u548c\u89c6\u9891";
    }

    public final void b(boolean z16) {
        AlbumPreviewUI albumPreviewUI = this.f339847h;
        rt2.s0 s0Var = this.f339843d;
        if (s0Var != null) {
            s0Var.M3(albumPreviewUI.f130129m);
            return;
        }
        Runnable runnable = this.f339845f;
        if (!z16) {
            albumPreviewUI.f130131o.removeCallbacks(runnable);
            albumPreviewUI.f130131o.postDelayed(runnable, 256L);
            return;
        }
        albumPreviewUI.f130131o.removeCallbacks(runnable);
        if (albumPreviewUI.f130131o.getVisibility() != 0) {
            albumPreviewUI.f130131o.setText(a());
            albumPreviewUI.f130131o.setVisibility(0);
            albumPreviewUI.f130131o.setAlpha(0.0f);
            albumPreviewUI.f130131o.animate().alpha(1.0f).setDuration(300L).start();
        }
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$12", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        AlbumPreviewUI albumPreviewUI = this.f339847h;
        if (1 == i16) {
            b(true);
            albumPreviewUI.f130132p.setVisibility(8);
            ft2.p0.g().b();
        } else {
            if (i16 == 0) {
                b(false);
                GridLayoutManager gridLayoutManager = this.f339846g;
                albumPreviewUI.X1 = gridLayoutManager.w();
                albumPreviewUI.Y1 = gridLayoutManager.y();
                int i17 = albumPreviewUI.X1;
                int i18 = albumPreviewUI.Y1;
                ft2.y1 y1Var = ft2.y1.f233558d;
                ft2.y1.f233558d.b(ft2.o1.f233469d, albumPreviewUI.X1, albumPreviewUI.Y1, albumPreviewUI.f130129m.C());
            } else if (2 == i16) {
                WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcAlbumScrollEnable(), albumPreviewUI.X);
                albumPreviewUI.X = WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcAlbumScrollEnable(), WXHardCoderJNI.getInstance().getHcAlbumScrollDelay(), WXHardCoderJNI.getInstance().getHcAlbumScrollCPU(), WXHardCoderJNI.getInstance().getHcAlbumScrollIO(), WXHardCoderJNI.getInstance().getHcAlbumScrollThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcAlbumScrollTimeout(), 702, WXHardCoderJNI.getInstance().getHcAlbumScrollAction(), "MicroMsg.AlbumPreviewUI");
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$12", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$12", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        AlbumPreviewUI albumPreviewUI = this.f339847h;
        rt2.s0 s0Var = this.f339843d;
        if (s0Var != null) {
            s0Var.M3(albumPreviewUI.f130129m);
        } else {
            albumPreviewUI.f130131o.setText(a());
        }
        rt2.h0 h0Var = this.f339844e;
        if (h0Var != null && h0Var.f349443g) {
            ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$12", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        GridLayoutManager gridLayoutManager = this.f339846g;
        int iW = gridLayoutManager.w();
        int iY = gridLayoutManager.y();
        int i18 = albumPreviewUI.X1;
        int i19 = albumPreviewUI.Y1;
        if (albumPreviewUI.X1 != iW || albumPreviewUI.Y1 != iY) {
            albumPreviewUI.X1 = iW;
            albumPreviewUI.Y1 = iY;
            ArrayList arrayList2 = new ArrayList();
            for (int i26 = albumPreviewUI.X1; i26 <= albumPreviewUI.Y1; i26++) {
                GalleryItem$MediaItem galleryItem$MediaItemA = albumPreviewUI.f130129m.A(i26);
                if (galleryItem$MediaItemA != null) {
                    arrayList2.add(st2.a0.d(galleryItem$MediaItemA.n(), null, -1));
                }
            }
            arrayList2.size();
            ft2.p0.g().d(arrayList2);
            AppCompatActivity activity = albumPreviewUI.getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            rt2.p0 p0Var = (rt2.p0) d05.z.f207384a.a(activity).a(rt2.p0.class);
            int size = arrayList2.size();
            GalleryTecReportStruct galleryTecReportStruct = p0Var.f349512g;
            if (galleryTecReportStruct.f55461h <= 0) {
                galleryTecReportStruct.f55461h = size;
            }
            if (i17 != 0) {
                if (i17 < 0) {
                    albumPreviewUI.W1 = ft2.o1.f233470e;
                } else {
                    albumPreviewUI.W1 = ft2.o1.f233471f;
                }
                ft2.o1 o1Var = albumPreviewUI.W1;
                ft2.y1 y1Var = ft2.y1.f233558d;
                ft2.y1.f233558d.b(o1Var, albumPreviewUI.X1, albumPreviewUI.Y1, albumPreviewUI.f130129m.C());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$12", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
