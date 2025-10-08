package qt2;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.ui.base.MultiTouchImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class i3 {

    /* renamed from: j, reason: collision with root package name */
    public s2 f339870j;

    /* renamed from: a, reason: collision with root package name */
    public final m6 f339861a = new m6(1, "album-image-gallery-lazy-loader", 1);

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f339862b = new SparseArray();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f339863c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f339864d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f339865e = new SparseArray();

    /* renamed from: f, reason: collision with root package name */
    public int f339866f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final rj.j f339867g = new mn0.h(5, new f3(this), i3.class);

    /* renamed from: h, reason: collision with root package name */
    public final SparseIntArray f339868h = new SparseIntArray();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f339869i = new LinkedList();

    /* renamed from: k, reason: collision with root package name */
    public boolean f339871k = false;

    public i3(s2 s2Var) {
        this.f339870j = s2Var;
    }

    public final void a(int i16, Bitmap bitmap) {
        r2 r2Var;
        SparseArray sparseArray = this.f339862b;
        if (sparseArray.get(i16) == null) {
            return;
        }
        MultiTouchImageView multiTouchImageView = (MultiTouchImageView) ((WeakReference) sparseArray.get(i16)).get();
        String str = (String) this.f339864d.get(i16);
        if (bitmap != null && multiTouchImageView != null) {
            int iHashCode = bitmap.hashCode();
            SparseIntArray sparseIntArray = this.f339868h;
            int iIndexOfValue = sparseIntArray.indexOfValue(i16);
            if (iIndexOfValue >= 0) {
                sparseIntArray.removeAt(iIndexOfValue);
            }
            sparseIntArray.put(iHashCode, i16);
        }
        s2 s2Var = this.f339870j;
        s2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "onImageGalleryLoaded, bigImgPath: %s, bitmap: %s.", str, bitmap);
        s2Var.f340015n.remove(str);
        if (multiTouchImageView != null && (r2Var = (r2) multiTouchImageView.getTag()) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "onImageGalleryLoaded, viewHolder.isImg: %s.", Boolean.valueOf(r2Var.f339998a));
            if (bitmap != null) {
                s2Var.o(r2Var, bitmap);
            }
        }
        c(i16);
    }

    public void b(MultiTouchImageView multiTouchImageView, String str, int i16) {
        LinkedList linkedList = this.f339869i;
        if (linkedList.contains(str)) {
            return;
        }
        int iHashCode = multiTouchImageView.hashCode();
        c(iHashCode);
        this.f339863c.put(str, Integer.valueOf(iHashCode));
        this.f339864d.put(iHashCode, str);
        this.f339862b.put(iHashCode, new WeakReference(multiTouchImageView));
        linkedList.add(str);
        d(i16);
    }

    public final void c(int i16) {
        SparseArray sparseArray = this.f339864d;
        if (sparseArray.get(i16) != null) {
            String str = (String) sparseArray.get(i16);
            this.f339862b.remove(i16);
            sparseArray.remove(i16);
            this.f339863c.remove(str);
            this.f339865e.remove(i16);
        }
    }

    public final void d(int i16) {
        if (this.f339871k) {
            return;
        }
        LinkedList linkedList = this.f339869i;
        if (linkedList.size() == 0) {
            return;
        }
        String str = (String) linkedList.removeLast();
        if (this.f339863c.containsKey(str)) {
            this.f339871k = true;
            this.f339861a.a(new h3(this, str, i16));
        }
    }
}
