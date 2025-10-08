package qt2;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MultiTouchImageView;
import com.tencent.mm.ui.base.WxImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import tw4.q8;

/* loaded from: classes10.dex */
public class s2 extends q8 {

    /* renamed from: g */
    public final Context f340011g;

    /* renamed from: m */
    public boolean f340014m;

    /* renamed from: r */
    public p2 f340019r;

    /* renamed from: s */
    public o2 f340020s;

    /* renamed from: h */
    public final ArrayList f340012h = new ArrayList();

    /* renamed from: i */
    public final ArrayList f340013i = new ArrayList();

    /* renamed from: n */
    public final HashSet f340015n = new HashSet();

    /* renamed from: o */
    public int f340016o = -1;

    /* renamed from: p */
    public View f340017p = null;

    /* renamed from: q */
    public boolean f340018q = false;

    /* renamed from: t */
    public boolean f340021t = false;

    /* renamed from: u */
    public int f340022u = -1;

    /* renamed from: v */
    public boolean f340023v = false;

    /* renamed from: w */
    public String f340024w = "";

    /* renamed from: x */
    public final Handler f340025x = new m2(this, Looper.getMainLooper());

    /* renamed from: y */
    public final HashMap f340026y = new HashMap();

    /* renamed from: z */
    public final j3 f340027z = new j3(this);
    public final i3 A = new i3(this);

    public s2(Context context) {
        this.f340011g = context;
    }

    @Override // tw4.q8
    public MultiTouchImageView c(int i16, boolean z16) {
        View viewE = e(i16);
        if (viewE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageAdapter", "position : %d getMultiTouchImageViewByPosition view is null.", Integer.valueOf(i16));
            return null;
        }
        r2 r2Var = (r2) viewE.getTag();
        if (r2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageAdapter", "position : %d getMultiTouchImageViewByPosition holder is null.", Integer.valueOf(i16));
            return null;
        }
        if (z16 && r2Var.f339999b.getVisibility() == 8) {
            return null;
        }
        return r2Var.f339999b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04ad  */
    @Override // tw4.q8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(int r34, android.view.View r35, android.view.ViewGroup r36) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qt2.s2.d(int, android.view.View, android.view.ViewGroup):java.lang.Object");
    }

    @Override // tw4.q8, androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        zy0.c cVarJ = j(i16);
        if (cVarJ != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "destroyItem >> to release livePhotoPlayer: %d", Integer.valueOf(i16));
            ((zy0.b) cVarJ).e();
        }
        if (this.f340014m) {
            viewGroup.removeView((View) obj);
            super.destroyItem(viewGroup, i16, obj);
        } else {
            if (obj == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageAdapter", "[destroyItem] position:%s", Integer.valueOf(i16));
                return;
            }
            if (this.f340017p != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "[destroyItem] position:%s object:%s lastVisibleView:%s", Integer.valueOf(i16), Integer.valueOf(obj.hashCode()), Integer.valueOf(this.f340017p.hashCode()));
            }
            if (obj == this.f340017p && this.f340018q) {
                return;
            }
            super.destroyItem(viewGroup, i16, obj);
            viewGroup.removeView((View) obj);
        }
    }

    @Override // tw4.q8
    public WxImageView f(int i16, boolean z16) {
        View viewE = e(i16);
        if (viewE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageAdapter", "position : %d getWxImageViewByPosition view is null.", Integer.valueOf(i16));
            return null;
        }
        r2 r2Var = (r2) viewE.getTag();
        if (r2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageAdapter", "position : %d getWxImageViewByPosition holder is null.", Integer.valueOf(i16));
            return null;
        }
        if (z16 && r2Var.f340000c.getVisibility() == 8) {
            return null;
        }
        return r2Var.f340000c;
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f340014m ? this.f340013i.size() : this.f340012h.size();
    }

    public String i(int i16) {
        if (this.f340014m) {
            ArrayList arrayList = this.f340013i;
            if (i16 >= 0 && i16 < arrayList.size()) {
                return ((GalleryItem$MediaItem) arrayList.get(i16)).f130043d;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageAdapter", "error position %d, mediaitems size %d", Integer.valueOf(i16), Integer.valueOf(arrayList.size()));
            return "";
        }
        ArrayList arrayList2 = this.f340012h;
        if (i16 >= 0 && i16 < arrayList2.size()) {
            return (String) arrayList2.get(i16);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageAdapter", "error position %d, imagePaths size %d", Integer.valueOf(i16), Integer.valueOf(arrayList2.size()));
        return "";
    }

    @Override // tw4.q8, androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        if (this.f340014m) {
            return super.instantiateItem(viewGroup, i16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "[instantiateItem] position:%s %s", Integer.valueOf(i16), Integer.valueOf(this.f340016o));
        int i17 = this.f340016o;
        if (i16 != i17 || !this.f340018q) {
            return super.instantiateItem(viewGroup, i16);
        }
        this.f367769e.put(this.f340017p, Integer.valueOf(i17));
        this.f367770f.put(this.f340016o, this.f340017p);
        this.f340016o = -1;
        this.f340018q = false;
        return this.f340017p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zy0.c j(int i16) {
        Object tag;
        Object obj = this.f367770f.get(i16);
        if (obj != null && (tag = ((View) obj).getTag(R.id.t7m)) != null) {
            boolean z16 = ((Integer) tag).intValue() == 6;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "getLivePhotoPlayViewByPosition position: %d, isLivePhoto: %b", Integer.valueOf(i16), Boolean.valueOf(z16));
            if (z16) {
                ViewGroup viewGroup = (ViewGroup) obj;
                int childCount = viewGroup.getChildCount();
                for (int i17 = 0; i17 < childCount; i17++) {
                    View childAt = viewGroup.getChildAt(i17);
                    if (childAt instanceof zy0.c) {
                        return (zy0.c) childAt;
                    }
                }
                return null;
            }
        }
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Boolean.valueOf(obj == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "getLivePhotoPlayViewByPosition >> position: %d is no livePhoto object is null: %b", objArr);
        return null;
    }

    public GalleryItem$MediaItem k(int i16) {
        int iIndexOf;
        GalleryItem$MediaItem galleryItem$MediaItem = null;
        if (this.f340014m) {
            ArrayList arrayList = this.f340013i;
            if (i16 >= 0 && i16 < arrayList.size()) {
                return (GalleryItem$MediaItem) arrayList.get(i16);
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageAdapter", "error position %d mediaitems size", Integer.valueOf(i16), Integer.valueOf(arrayList.size()));
            return null;
        }
        ArrayList arrayList2 = this.f340012h;
        if (i16 < 0 || i16 >= arrayList2.size()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageAdapter", "error position %d, imagePaths size %d", Integer.valueOf(i16), Integer.valueOf(arrayList2.size()));
            return null;
        }
        String str = (String) arrayList2.get(i16);
        GalleryItem$MediaItem galleryItem$MediaItemB = GalleryItem$MediaItem.b(0, 0L, str, str, "");
        if (ft2.p0.k() != null && (iIndexOf = ft2.p0.k().indexOf(galleryItem$MediaItemB)) >= 0) {
            galleryItem$MediaItem = (GalleryItem$MediaItem) ft2.p0.k().get(iIndexOf);
        }
        if (galleryItem$MediaItem != null || ft2.p0.l().isEmpty()) {
            return galleryItem$MediaItem;
        }
        Iterator it = ft2.p0.l().iterator();
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem2 = (GalleryItem$MediaItem) it.next();
            if (galleryItem$MediaItem2.equals(galleryItem$MediaItemB)) {
                return galleryItem$MediaItem2;
            }
        }
        return galleryItem$MediaItem;
    }

    public void l() {
        zy0.c cVar;
        zy0.f fVar;
        SparseArray sparseArray = this.f367770f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "notifyBottomHeightChange >> cacheSize: %d", Integer.valueOf(sparseArray.size()));
        for (int i16 = 0; i16 < sparseArray.size(); i16++) {
            int iKeyAt = sparseArray.keyAt(i16);
            View view = (View) sparseArray.get(iKeyAt);
            Object tag = view.getTag(R.id.t7m);
            if (tag != null) {
                boolean z16 = ((Integer) tag).intValue() == 6;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "view Cache position: %d, isLivePhoto: %b", Integer.valueOf(iKeyAt), Boolean.valueOf(z16));
                if (z16) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    int i17 = 0;
                    while (true) {
                        if (i17 >= childCount) {
                            cVar = null;
                            break;
                        }
                        KeyEvent.Callback childAt = viewGroup.getChildAt(i17);
                        if (childAt instanceof zy0.c) {
                            cVar = (zy0.c) childAt;
                            break;
                        }
                        i17++;
                    }
                    if (cVar != null) {
                        az0.r rVar = (az0.r) ((zy0.b) cVar).a(az0.r.class);
                        rVar.f("changeTagViewLocation >> locationDepends: " + rVar.f10429k);
                        if (rVar.f10424f && (fVar = rVar.f10428j) != null && !rVar.f10426h && rVar.f10429k != 0) {
                            int iB = fVar.b();
                            rVar.f("changeTagViewLocation >> bottomHeight: " + iB);
                            rVar.k(iB);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(boolean r12, int r13) {
        /*
            r11 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r12)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "MicroMsg.ImageAdapter"
            java.lang.String r2 = "onSelectItem >> position: %d, isSelect: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem r0 = r11.k(r13)
            if (r0 == 0) goto La9
            int r2 = r0.getType()
            r3 = 6
            if (r2 == r3) goto L22
            goto La9
        L22:
            android.util.SparseArray r2 = r11.f367770f
            java.lang.Object r2 = r2.get(r13)
            r4 = 1
            r5 = 0
            r6 = 0
            if (r2 == 0) goto L7c
            r7 = r2
            android.view.View r7 = (android.view.View) r7
            r8 = 2131308359(0x7f092f47, float:1.8234971E38)
            java.lang.Object r7 = r7.getTag(r8)
            if (r7 == 0) goto L7c
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            if (r7 != r3) goto L43
            r3 = r4
            goto L44
        L43:
            r3 = r6
        L44:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r13)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r8}
            java.lang.String r8 = "getLivePhotoTagViewByPosition position: %d, isLivePhoto: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r7)
            if (r3 == 0) goto L7c
            r3 = r2
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            int r7 = r3.getChildCount()
            r8 = r6
        L5f:
            if (r8 >= r7) goto L6f
            android.view.View r9 = r3.getChildAt(r8)
            boolean r10 = r9 instanceof zy0.c
            if (r10 == 0) goto L6c
            zy0.c r9 = (zy0.c) r9
            goto L70
        L6c:
            int r8 = r8 + 1
            goto L5f
        L6f:
            r9 = r5
        L70:
            if (r9 == 0) goto L7c
            zy0.b r9 = (zy0.b) r9
            android.view.View r1 = r9.getTagLayout()
            r5 = r1
            com.tencent.mm.plugin.gallery.livephoto.ui.GalleryLivePhotoTagLayout r5 = (com.tencent.mm.plugin.gallery.livephoto.ui.GalleryLivePhotoTagLayout) r5
            goto L93
        L7c:
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Integer r7 = java.lang.Integer.valueOf(r13)
            r3[r6] = r7
            if (r2 != 0) goto L88
            r6 = r4
        L88:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r6)
            r3[r4] = r2
            java.lang.String r2 = "getLivePhotoTagViewByPosition >> position: %d is no livePhoto object is null: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
        L93:
            if (r5 == 0) goto L98
            r5.c(r12)
        L98:
            com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem r0 = (com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem) r0
            int r12 = r0.f130039w
            if (r12 != r4) goto La9
            zy0.c r12 = r11.j(r13)
            if (r12 == 0) goto La9
            zy0.b r12 = (zy0.b) r12
            r12.c()
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qt2.s2.m(boolean, int):void");
    }

    public final void n(r2 r2Var) {
        r2Var.f340003f.setVisibility(8);
        r2Var.f340001d.setVisibility(0);
        r2Var.f340000c.setVisibility(0);
        r2Var.f339999b.setVisibility(0);
        this.f340025x.removeMessages(1);
    }

    public void o(r2 r2Var, Bitmap bitmap) {
        SubsamplingScaleImageView subsamplingScaleImageView;
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "showImage, bmp:%s, trace: %s.", bitmap, new com.tencent.mm.sdk.platformtools.c4());
        if (bitmap == null) {
            r2Var.f339999b.setVisibility(4);
            r2Var.f340000c.setVisibility(4);
            return;
        }
        r2Var.f339999b.setVisibility(0);
        WxImageView wxImageView = r2Var.f340000c;
        if (this.f340021t && wxImageView != null && (subsamplingScaleImageView = wxImageView.f64219f) != null) {
            subsamplingScaleImageView.recycle();
        }
        r2Var.f340000c.setVisibility(4);
        r2Var.f339999b.setMaxZoomLimit(4.5f);
        r2Var.f339999b.setEnableHorLongBmpMode(false);
        MultiTouchImageView multiTouchImageView = r2Var.f339999b;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        multiTouchImageView.f186055o = width;
        multiTouchImageView.f186056p = height;
        r2Var.f339999b.setImageBitmap(bitmap);
        r2Var.f339999b.requestLayout();
    }

    public void p() {
        r2 r2Var;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageAdapter", "stop all video", null);
        SparseArray sparseArray = this.f367770f;
        for (int i16 = 0; i16 < sparseArray.size(); i16++) {
            Object objValueAt = sparseArray.valueAt(i16);
            if ((objValueAt instanceof View) && (r2Var = (r2) ((View) objValueAt).getTag()) != null && r2Var.f340003f.isInitialized()) {
                r2Var.f340003f.stop();
                n(r2Var);
            }
        }
        this.f340025x.removeMessages(1);
    }
}
