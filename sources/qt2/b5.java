package qt2;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes10.dex */
public class b5 extends androidx.recyclerview.widget.c2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public s2 f339740d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f339741e;

    /* renamed from: f, reason: collision with root package name */
    public final int f339742f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f339743g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f339744h;

    /* renamed from: i, reason: collision with root package name */
    public a5 f339745i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f339746m;

    /* renamed from: n, reason: collision with root package name */
    public final int f339747n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f339748o;

    /* renamed from: p, reason: collision with root package name */
    public int f339749p;

    /* renamed from: q, reason: collision with root package name */
    public int f339750q;

    /* renamed from: r, reason: collision with root package name */
    public int f339751r;

    /* renamed from: s, reason: collision with root package name */
    public int f339752s;

    /* renamed from: t, reason: collision with root package name */
    public final Drawable f339753t;

    /* renamed from: u, reason: collision with root package name */
    public final SimpleDateFormat f339754u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f339755v;

    /* renamed from: w, reason: collision with root package name */
    public final String f339756w;

    /* renamed from: x, reason: collision with root package name */
    public final androidx.recyclerview.widget.f1 f339757x;

    public b5(Context context, ArrayList arrayList, int i16, boolean z16, int i17, boolean z17) {
        ArrayList arrayList2 = new ArrayList();
        this.f339744h = arrayList2;
        this.f339749p = -1;
        this.f339750q = -1;
        this.f339754u = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        this.f339757x = new androidx.recyclerview.widget.f1(new x4(this));
        this.f339741e = context;
        this.f339743g = arrayList;
        arrayList2.addAll(arrayList);
        this.f339742f = i16;
        this.f339746m = z16;
        this.f339747n = i17;
        if (ft2.p0.j().f233543f == 15) {
            this.f339753t = context.getResources().getDrawable(R.drawable.f38631af0);
        } else {
            this.f339753t = context.getResources().getDrawable(R.drawable.f38165re);
        }
        this.f339755v = z17;
        if (context instanceof Activity) {
            this.f339756w = ((Activity) context).getIntent().getStringExtra("GalleryUI_ToUser");
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f339744h.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/PreviewSelectedImageAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a5 a5Var = this.f339745i;
        if (a5Var != null) {
            if (this.f339746m) {
                ((s3) a5Var).a(view, ((Integer) view.getTag()).intValue());
            } else {
                ((s3) a5Var).a(view, this.f339744h.indexOf(view.getTag()));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/PreviewSelectedImageAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new z4(LayoutInflater.from(this.f339741e).inflate(R.layout.c_w, viewGroup, false));
    }

    public GalleryItem$MediaItem v(int i16, z4 z4Var) {
        GalleryItem$MediaItem galleryItem$MediaItem;
        GalleryItem$MediaItem galleryItem$MediaItem2;
        ArrayList arrayList = this.f339744h;
        if (i16 < 0 || i16 >= arrayList.size()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PreviewSelectedImageAdapter", "error position %d, imagePaths size %d", Integer.valueOf(i16), Integer.valueOf(arrayList.size()));
            return null;
        }
        String str = (String) arrayList.get(i16);
        if (!this.f339746m) {
            if (ft2.p0.k() == null) {
                return GalleryItem$MediaItem.b(1, 0L, str, str, "");
            }
            GalleryItem$MediaItem galleryItem$MediaItemB = GalleryItem$MediaItem.b(0, 0L, str, str, "");
            int iIndexOf = ft2.p0.k().indexOf(galleryItem$MediaItemB);
            if (iIndexOf >= 0) {
                galleryItem$MediaItem2 = (GalleryItem$MediaItem) ft2.p0.k().get(iIndexOf);
                return galleryItem$MediaItem2;
            }
            Iterator it = ft2.p0.l().iterator();
            while (it.hasNext()) {
                galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
                if (galleryItem$MediaItem.equals(galleryItem$MediaItemB)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewSelectedImageAdapter", "[getMediaItem] %s", galleryItem$MediaItem.f130043d);
                    return galleryItem$MediaItem;
                }
            }
            return null;
        }
        if (this.f339740d.f340013i == null) {
            return null;
        }
        GalleryItem$MediaItem galleryItem$MediaItemB2 = GalleryItem$MediaItem.b(0, 0L, str, str, "");
        int iIndexOf2 = this.f339740d.f340013i.indexOf(galleryItem$MediaItemB2);
        if (iIndexOf2 >= 0) {
            z4Var.f340122o = iIndexOf2;
            galleryItem$MediaItem2 = (GalleryItem$MediaItem) this.f339740d.f340013i.get(iIndexOf2);
            return galleryItem$MediaItem2;
        }
        Iterator it5 = ft2.p0.l().iterator();
        while (it5.hasNext()) {
            galleryItem$MediaItem = (GalleryItem$MediaItem) it5.next();
            if (galleryItem$MediaItem.equals(galleryItem$MediaItemB2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewSelectedImageAdapter", "[getMediaItem] %s", galleryItem$MediaItem.f130043d);
                return galleryItem$MediaItem;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x02a4  */
    @Override // androidx.recyclerview.widget.c2
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(qt2.z4 r29, int r30) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qt2.b5.onBindViewHolder(qt2.z4, int):void");
    }

    public final void x(ImageView imageView, String str, int i16) {
        boolean z16;
        boolean zContains = this.f339743g.contains(str);
        Drawable drawable = this.f339753t;
        if (zContains) {
            imageView.setBackground(null);
            imageView.setImageDrawable(drawable);
            z16 = false;
        } else {
            imageView.setBackgroundColor(-1090519041);
            imageView.setImageDrawable(null);
            z16 = true;
        }
        imageView.setVisibility(0);
        if (!x8.K0(this.f339740d.i(this.f339751r)) && this.f339740d.i(this.f339751r).equals(str)) {
            imageView.setVisibility(0);
            if (z16 && i16 == this.f339752s) {
                imageView.setImageDrawable(drawable);
                return;
            }
            return;
        }
        if (x8.K0(this.f339740d.i(this.f339751r)) || this.f339740d.i(this.f339751r).equals(str)) {
            return;
        }
        int i17 = this.f339752s;
        if (i16 != i17 && !z16) {
            imageView.setVisibility(8);
        } else {
            if (i16 != i17 || z16) {
                return;
            }
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List list) {
        z4 z4Var = (z4) h3Var;
        if (list.isEmpty()) {
            onBindViewHolder(z4Var, i16);
            return;
        }
        GalleryItem$MediaItem galleryItem$MediaItemV = v(i16, z4Var);
        if (galleryItem$MediaItemV == null) {
            return;
        }
        x(z4Var.f340114d, galleryItem$MediaItemV.f130043d, i16);
    }
}
