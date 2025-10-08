package com.tencent.mm.plugin.gallery.picker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v2;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.picker.manager.SpeedGirdLayoutManager;
import com.tencent.mm.plugin.gallery.picker.view.MMMediaCropLayout;
import com.tencent.mm.sdk.platformtools.m2;
import ft2.w1;
import it2.d;
import it2.f;
import it2.h;
import java.util.HashSet;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mt2.a;
import mt2.b;
import mt2.c;
import pt2.r0;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0002\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/gallery/picker/GalleryPickerFragment;", "Landroidx/fragment/app/Fragment;", "", "Lpt2/r0;", "Lcom/tencent/mm/plugin/gallery/model/GalleryItem$MediaItem;", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GalleryPickerFragment extends HellAndroidXFragment implements r0 {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f130066h = 0;

    /* renamed from: d, reason: collision with root package name */
    public RecyclerView f130067d;

    /* renamed from: e, reason: collision with root package name */
    public MMMediaCropLayout f130068e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f130069f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f130070g;

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws Throwable {
        super.onActivityCreated(bundle);
        w1 w1Var = c.f306559a;
        w1 w1Var2 = new w1();
        c.f306559a = w1Var2;
        w1Var2.g(3);
        w1 w1Var3 = c.f306559a;
        o.d(w1Var3);
        b bVar = c.f306560b;
        w1Var3.b(bVar);
        w1 w1Var4 = c.f306559a;
        o.d(w1Var4);
        a aVar = c.f306561c;
        w1Var4.f233538a.add(aVar);
        f fVar = new f(this);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = c.f306563e;
        GalleryItem$AlbumItem galleryItem$AlbumItem = new GalleryItem$AlbumItem(str, 0);
        bVar.f306558e = fVar;
        bVar.f306557d = jCurrentTimeMillis;
        GalleryItem$AlbumItem galleryItem$AlbumItem2 = c.f306562d;
        String str2 = galleryItem$AlbumItem.f130028d;
        boolean z16 = galleryItem$AlbumItem2 == null || !o.b(galleryItem$AlbumItem2.f130028d, str2);
        m2.j("MicroMsg.PickerDataLoader", "[onLoad] ticket=" + jCurrentTimeMillis + " isNeed=" + z16, null);
        if (!z16) {
            fVar.invoke(Boolean.FALSE, new LinkedList(), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } else if (o.b(str2, str)) {
            w1 w1Var5 = c.f306559a;
            if (w1Var5 != null) {
                w1Var5.e("", 3, jCurrentTimeMillis);
            }
        } else if (o.b(str2, c.f306564f)) {
            w1 w1Var6 = c.f306559a;
            if (w1Var6 != null) {
                w1Var6.e("", 2, jCurrentTimeMillis);
            }
        } else {
            w1 w1Var7 = c.f306559a;
            if (w1Var7 != null) {
                w1Var7.e(str2, galleryItem$AlbumItem.f130033i.getType(), jCurrentTimeMillis);
            }
        }
        c.f306562d = galleryItem$AlbumItem;
        h hVar = new h(this);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        m2.j("MicroMsg.PickerDataLoader", "[onLoadFolder] ticket=" + jCurrentTimeMillis2, null);
        aVar.f306556e = hVar;
        aVar.f306555d = jCurrentTimeMillis2;
        w1 w1Var8 = c.f306559a;
        if (w1Var8 != null) {
            w1Var8.d();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.bdn, viewGroup, false);
        o.d(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.gig);
        o.f(viewFindViewById, "findViewById(...)");
        this.f130067d = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.l3x);
        o.f(viewFindViewById2, "findViewById(...)");
        MMMediaCropLayout mMMediaCropLayout = (MMMediaCropLayout) viewFindViewById2;
        this.f130068e = mMMediaCropLayout;
        mMMediaCropLayout.getLayoutParams().height = (int) ((getResources().getDisplayMetrics().widthPixels * 3.5f) / 3.0f);
        mMMediaCropLayout.requestLayout();
        mMMediaCropLayout.setOnClickListener(new d(this));
        View viewFindViewById3 = viewInflate.findViewById(R.id.f42377jv2);
        o.f(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.f130069f = imageView;
        imageView.setBackground(null);
        ImageView imageView2 = this.f130069f;
        if (imageView2 == null) {
            o.o("multiSelectedIcon");
            throw null;
        }
        imageView2.setOnClickListener(new it2.b(this));
        ImageView imageView3 = this.f130069f;
        if (imageView3 == null) {
            o.o("multiSelectedIcon");
            throw null;
        }
        imageView3.setVisibility(8);
        SpeedGirdLayoutManager speedGirdLayoutManager = new SpeedGirdLayoutManager(getContext(), 4);
        RecyclerView recyclerView = this.f130067d;
        if (recyclerView == null) {
            o.o("galleryView");
            throw null;
        }
        recyclerView.setLayoutManager(speedGirdLayoutManager);
        RecyclerView recyclerView2 = this.f130067d;
        if (recyclerView2 == null) {
            o.o("galleryView");
            throw null;
        }
        recyclerView2.setAdapter(null);
        RecyclerView recyclerView3 = this.f130067d;
        if (recyclerView3 == null) {
            o.o("galleryView");
            throw null;
        }
        recyclerView3.N(new it2.a(this));
        it2.c cVar = new it2.c();
        RecyclerView recyclerView4 = this.f130067d;
        if (recyclerView4 == null) {
            o.o("galleryView");
            throw null;
        }
        recyclerView4.setItemAnimator(cVar);
        RecyclerView recyclerView5 = this.f130067d;
        if (recyclerView5 == null) {
            o.o("galleryView");
            throw null;
        }
        recyclerView5.setHasFixedSize(true);
        v2 v2Var = new v2();
        v2Var.e(1, 80);
        v2Var.e(2, 60);
        RecyclerView recyclerView6 = this.f130067d;
        if (recyclerView6 == null) {
            o.o("galleryView");
            throw null;
        }
        recyclerView6.setRecycledViewPool(v2Var);
        speedGirdLayoutManager.setItemPrefetchEnabled(true);
        speedGirdLayoutManager.f7557u = 30;
        throw null;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        w1 w1Var = c.f306559a;
        c.f306562d = null;
        w1 w1Var2 = c.f306559a;
        if (w1Var2 != null) {
            HashSet hashSet = w1Var2.f233538a;
            if (hashSet != null) {
                hashSet.clear();
            }
            HashSet hashSet2 = w1Var2.f233540c;
            if (hashSet2 != null) {
                hashSet2.clear();
            }
            HashSet hashSet3 = w1Var2.f233541d;
            if (hashSet3 != null) {
                hashSet3.clear();
            }
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        MMMediaCropLayout mMMediaCropLayout = this.f130068e;
        if (mMMediaCropLayout != null) {
            mMMediaCropLayout.getVideoView().e();
        } else {
            o.o("previewContainer");
            throw null;
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalStateException {
        super.onResume();
        MMMediaCropLayout mMMediaCropLayout = this.f130068e;
        if (mMMediaCropLayout != null) {
            mMMediaCropLayout.getVideoView().g();
        } else {
            o.o("previewContainer");
            throw null;
        }
    }
}
