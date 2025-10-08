package hr0;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.maas.camstudio.MJCamSegmentationDesc;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.ArrayList;
import java.util.Collections;
import jr0.o5;
import jr0.z7;

/* loaded from: classes6.dex */
public final class f extends xq0.a {

    /* renamed from: p, reason: collision with root package name */
    public static final d f264433p = new d(null);

    /* renamed from: g, reason: collision with root package name */
    public final z7 f264434g;

    /* renamed from: h, reason: collision with root package name */
    public final FrameLayout f264435h;

    /* renamed from: i, reason: collision with root package name */
    public final FrameLayout f264436i;

    /* renamed from: m, reason: collision with root package name */
    public final MJCamSegmentationDesc f264437m;

    /* renamed from: n, reason: collision with root package name */
    public MJCamSegmentationDesc f264438n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f264439o;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(ViewGroup sideToolbar, ViewGroup rootView, z7 templateCorePlugin) {
        kotlin.jvm.internal.o.g(sideToolbar, "sideToolbar");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(templateCorePlugin, "templateCorePlugin");
        View viewFindViewById = sideToolbar.findViewById(R.id.shk);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        super(viewFindViewById);
        this.f264434g = templateCorePlugin;
        View viewFindViewById2 = rootView.findViewById(R.id.shp);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById2;
        this.f264435h = frameLayout;
        View viewFindViewById3 = rootView.findViewById(R.id.shq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById3;
        this.f264436i = frameLayout2;
        MJCamSegmentationDesc mJCamSegmentationDesc = new MJCamSegmentationDesc(3.0f);
        this.f264437m = mJCamSegmentationDesc;
        this.f264438n = mJCamSegmentationDesc;
        this.f426200d.setOnClickListener(new a(this));
        frameLayout.setOnClickListener(new b(this));
        frameLayout2.setOnClickListener(new c(this));
    }

    public final void b() {
        MJCamSegmentationDesc segmentationDesc = this.f264439o ? this.f264438n : new MJCamSegmentationDesc();
        z7 z7Var = this.f264434g;
        z7Var.getClass();
        kotlin.jvm.internal.o.g(segmentationDesc, "segmentationDesc");
        kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new o5(z7Var, segmentationDesc, null), 3, null);
        c();
    }

    public final void c() {
        View view = this.f426200d;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView");
        SideBarItemView sideBarItemView = (SideBarItemView) view;
        boolean z16 = this.f264439o;
        FrameLayout frameLayout = this.f264436i;
        FrameLayout frameLayout2 = this.f264435h;
        if (!z16) {
            sideBarItemView.setImageResource(R.drawable.d4s);
            frameLayout2.setVisibility(8);
            frameLayout.setVisibility(8);
            return;
        }
        sideBarItemView.setImageResource(R.drawable.d4t);
        com.tencent.maas.camstudio.u0 u0Var = this.f264438n.f29406a;
        int i16 = u0Var == null ? -1 : e.f264430a[u0Var.ordinal()];
        if (i16 == 1) {
            frameLayout2.setVisibility(0);
            frameLayout.setVisibility(8);
        } else if (i16 != 2) {
            d.a(f264433p, false, null, 2, null);
        } else {
            frameLayout2.setVisibility(0);
            frameLayout.setVisibility(0);
        }
    }

    @Override // ki3.r2
    public void onActivityResult(int i16, int i17, Intent intent) {
        xf.c cVar;
        ArrayList parcelableArrayListExtra;
        if (i16 == 672) {
            GalleryItem$MediaItem galleryItem$MediaItem = (intent == null || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_select_mix_media_list")) == null) ? null : (GalleryItem$MediaItem) ph5.n0.Y(parcelableArrayListExtra, 0);
            if (i17 != -1 || galleryItem$MediaItem == null) {
                return;
            }
            int type = galleryItem$MediaItem.getType();
            if (type == 1) {
                cVar = xf.c.Image;
            } else if (type != 2) {
                return;
            } else {
                cVar = xf.c.Video;
            }
            this.f264438n = new MJCamSegmentationDesc(new MJAssetInfo(xf.a.Filepath, galleryItem$MediaItem.f130043d, cVar));
            b();
        }
    }

    @Override // xq0.a, ki3.r2
    public void setVisibility(int i16) {
        if (i16 != 4 && i16 != 8) {
            View view = this.f426200d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BackgroundPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BackgroundPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            c();
            return;
        }
        View view2 = this.f426200d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BackgroundPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BackgroundPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f264435h.setVisibility(8);
        this.f264436i.setVisibility(8);
    }
}
