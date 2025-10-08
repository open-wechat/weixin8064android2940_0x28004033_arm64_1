package qt2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.SparseArray;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes10.dex */
public class a4 implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339726d;

    public a4(ImagePreviewUI imagePreviewUI) {
        this.f339726d = imagePreviewUI;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        ImagePreviewUI imagePreviewUI = this.f339726d;
        s2 s2Var = imagePreviewUI.f130176f;
        if (s2Var != null) {
            i3 i3Var = s2Var.A;
            i3Var.f339866f = i16;
            if (i16 == 0) {
                SparseArray sparseArray = i3Var.f339865e;
                int size = sparseArray.size();
                int[] iArr = new int[size];
                for (int i17 = 0; i17 < size; i17++) {
                    iArr[i17] = sparseArray.keyAt(i17);
                }
                for (int i18 = 0; i18 < size; i18++) {
                    int i19 = iArr[i18];
                    i3Var.a(i19, (Bitmap) sparseArray.get(i19));
                }
            }
        }
        GalleryItem$MediaItem galleryItem$MediaItemK6 = ImagePreviewUI.K6(imagePreviewUI);
        if (galleryItem$MediaItemK6 != null && galleryItem$MediaItemK6.getType() == 6 && i16 == 1) {
            imagePreviewUI.F1.f349480d.setEnable(true);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        GalleryItem$MediaItem galleryItem$MediaItemK6;
        ImagePreviewUI imagePreviewUI = this.f339726d;
        if (imagePreviewUI.F1.f349480d.getCurrentScale() <= 1.0f || (galleryItem$MediaItemK6 = ImagePreviewUI.K6(imagePreviewUI)) == null || galleryItem$MediaItemK6.getType() != 6) {
            return;
        }
        if (i17 > 20) {
            imagePreviewUI.F1.f349480d.setEnable(false);
        } else {
            imagePreviewUI.F1.f349480d.setEnable(true);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        Resources resources;
        int i17;
        ft2.p0.i().f233489h.put(Integer.valueOf(i16), Boolean.TRUE);
        ImagePreviewUI imagePreviewUI = this.f339726d;
        String strI = imagePreviewUI.f130176f.i(i16);
        if (strI != null) {
            b5 b5Var = (b5) imagePreviewUI.f130177g.getAdapter();
            if (imagePreviewUI.f130187q) {
                int iIndexOf = imagePreviewUI.f130182n.contains(strI) ? imagePreviewUI.f130182n.indexOf(strI) : -1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "[notifyRecycleViewWhenPageSelected] :%s indexInBar:%s %s", Integer.valueOf(i16), Integer.valueOf(iIndexOf), Boolean.valueOf(imagePreviewUI.f130187q));
                b5Var.f339752s = iIndexOf;
                b5Var.f339751r = i16;
                b5Var.notifyDataSetChanged();
                if (iIndexOf != -1) {
                    imagePreviewUI.f130177g.postDelayed(new l4(imagePreviewUI, iIndexOf), 66L);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "[notifyRecycleViewWhenPageSelected] :%s %s", Integer.valueOf(i16), imagePreviewUI.f130184p);
                b5Var.f339752s = i16;
                b5Var.f339751r = i16;
                b5Var.notifyItemChanged(imagePreviewUI.f130184p.intValue(), new Object());
                b5Var.notifyItemChanged(i16, new Object());
                imagePreviewUI.f130177g.postDelayed(new j4(imagePreviewUI, i16), 66L);
            }
        }
        boolean zContains = imagePreviewUI.f130182n.contains(strI);
        imagePreviewUI.f130184p = Integer.valueOf(i16);
        imagePreviewUI.E.setImageResource(zContains ? imagePreviewUI.P6() : R.raw.radio_off);
        WeImageView weImageView = imagePreviewUI.E;
        if (zContains) {
            resources = imagePreviewUI.getResources();
            i17 = R.string.fhj;
        } else {
            resources = imagePreviewUI.getResources();
            i17 = R.string.fhl;
        }
        weImageView.setContentDescription(resources.getString(i17));
        s2 s2Var = imagePreviewUI.f130176f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "onPageSelect >> position: %d, currentPosition: %d", Integer.valueOf(i16), Integer.valueOf(s2Var.f340022u));
        int i18 = s2Var.f340022u;
        if (i18 != -1) {
            zy0.c cVarJ = s2Var.j(i18);
            if (cVarJ != null) {
                ((zy0.b) cVarJ).b();
            }
            zy0.c cVarJ2 = s2Var.j(i16);
            GalleryItem$MediaItem galleryItem$MediaItemK = s2Var.k(i16);
            if (galleryItem$MediaItemK != null && galleryItem$MediaItemK.getType() == 6) {
                GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = (GalleryItem$LivePhotoMediaItem) galleryItem$MediaItemK;
                if (galleryItem$LivePhotoMediaItem.D == 1 && galleryItem$LivePhotoMediaItem.f130039w != 2 && cVarJ2 != null) {
                    ((zy0.b) cVarJ2).c();
                }
                int i19 = galleryItem$LivePhotoMediaItem.f130039w;
                if (i19 == 1) {
                    at2.m.f9124a.D.a(2);
                } else if (i19 == 2) {
                    at2.m.f9124a.D.a(1);
                }
            }
        }
        s2Var.f340022u = i16;
        if (imagePreviewUI.f130189r) {
            imagePreviewUI.k7(true);
        } else {
            imagePreviewUI.k7(false);
        }
        if (imagePreviewUI.f130195u) {
            imagePreviewUI.f130199w.setImageResource(R.raw.radio_default_on);
        }
        imagePreviewUI.f130199w.setEnabled(!imagePreviewUI.f130195u);
        imagePreviewUI.f130201x.setEnabled(!imagePreviewUI.f130195u);
        imagePreviewUI.setMMTitle((i16 + 1) + "/" + imagePreviewUI.f130176f.getCount());
        j3 j3Var = imagePreviewUI.f130176f.f340027z;
        int i26 = j3Var.f339881a;
        if (i26 == -1) {
            int i27 = 0;
            while (true) {
                if (i27 != 0) {
                    int i28 = i16 + i27;
                    int i29 = i16 + 3;
                    if (i28 > i29 && i16 - i27 < Math.max(i16 - 3, 0)) {
                        break;
                    }
                    if (i28 <= i29) {
                        j3Var.a(i28);
                    }
                    int i36 = i16 - i27;
                    if (i36 >= Math.max(i16 - 3, 0)) {
                        j3Var.a(i36);
                    }
                } else {
                    j3Var.a(i16);
                }
                i27++;
            }
        } else if (i26 > i16) {
            j3Var.a(Math.max(i16 - 3, 0));
        } else if (i26 < i16) {
            j3Var.a(i16 + 3);
        }
        j3Var.f339881a = i16;
        GalleryItem$MediaItem galleryItem$MediaItemE = ft2.p0.e(strI);
        if (imagePreviewUI.H.getVisibility() == 0 || imagePreviewUI.I.getVisibility() == 0) {
            imagePreviewUI.e7(strI, galleryItem$MediaItemE);
            imagePreviewUI.L6(false);
            imagePreviewUI.o7(galleryItem$MediaItemE);
        }
        if (galleryItem$MediaItemE != null) {
            boolean z16 = galleryItem$MediaItemE.getType() == 6;
            TouchMediaPreviewLayout touchMediaPreviewLayout = imagePreviewUI.F1.f349480d;
            if (touchMediaPreviewLayout.getAddTouchView()) {
                touchMediaPreviewLayout.f();
            }
            touchMediaPreviewLayout.setEnable(z16);
            if (z16) {
                imagePreviewUI.F1.f349480d.setLongPressListener(new z3(this));
            } else {
                imagePreviewUI.F1.f349480d.setLongPressListener(null);
            }
        }
        imagePreviewUI.a7(galleryItem$MediaItemE);
        imagePreviewUI.f130176f.p();
    }
}
