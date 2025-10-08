package qt2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.repairer.config.albumpicker.RepairerConfigAlbumItemDebugLabel;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes10.dex */
public class a extends androidx.recyclerview.widget.c2 implements g2 {
    public final e75.e C;
    public final e75.g D;
    public final View.OnLongClickListener E;
    public final View.OnClickListener F;
    public String G;
    public long H;
    public s I;

    /* renamed from: J */
    public final View.OnClickListener f339697J;

    /* renamed from: e */
    public final Context f339699e;

    /* renamed from: h */
    public final f2 f339702h;

    /* renamed from: m */
    public int f339704m;

    /* renamed from: n */
    public String f339705n;

    /* renamed from: p */
    public boolean f339707p;

    /* renamed from: v */
    public final boolean f339713v;

    /* renamed from: x */
    public final boolean f339715x;

    /* renamed from: d */
    public int f339698d = 9;

    /* renamed from: f */
    public final ArrayList f339700f = new ArrayList();

    /* renamed from: g */
    public final ArrayList f339701g = new ArrayList();

    /* renamed from: i */
    public final SimpleDateFormat f339703i = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

    /* renamed from: o */
    public int f339706o = 10;

    /* renamed from: q */
    public String f339708q = "";

    /* renamed from: r */
    public final LinkedList f339709r = new LinkedList();

    /* renamed from: s */
    public final LinkedList f339710s = new LinkedList();

    /* renamed from: t */
    public boolean f339711t = false;

    /* renamed from: u */
    public boolean f339712u = false;

    /* renamed from: w */
    public boolean f339714w = false;

    /* renamed from: y */
    public boolean f339716y = false;

    /* renamed from: z */
    public z10.a f339717z = null;
    public boolean A = false;
    public boolean B = false;

    public a(boolean z16, Context context, f2 f2Var) {
        this.f339713v = false;
        this.f339715x = false;
        e eVar = new e(this);
        this.D = new h(this);
        this.E = new i(this);
        this.F = new j(this);
        this.f339697J = new c(this);
        this.f339699e = context;
        this.f339702h = f2Var;
        this.f339713v = z16;
        this.C = e75.e.E.a(context, eVar, new d(this, context));
        this.f339715x = v55.c1.f378898a.g(new RepairerConfigAlbumItemDebugLabel()) == 1;
        for (int i16 = 0; i16 < 32; i16++) {
            this.f339700f.add(new GalleryItem$ImageMediaItem());
        }
        notifyDataSetChanged();
    }

    public static void v(a aVar, View view) {
        aVar.getClass();
        Object tag = view.getTag(R.id.hj1);
        if (tag instanceof Integer) {
            int iIntValue = ((Integer) tag).intValue();
            aVar.B = aVar.f339701g.contains(aVar.A(iIntValue));
            aVar.C.f(true, iIntValue);
        }
    }

    public GalleryItem$MediaItem A(int i16) {
        LinkedList linkedList = this.f339709r;
        if (i16 < linkedList.size()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumAdapter", "get header, pos[%d]", Integer.valueOf(i16));
            return null;
        }
        if (i16 >= x() + C()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumAdapter", "get footer, pos[%d]", Integer.valueOf(i16));
            return null;
        }
        int size = i16 - linkedList.size();
        ArrayList arrayList = this.f339700f;
        if (size < arrayList.size()) {
            return (GalleryItem$MediaItem) arrayList.get(size);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AlbumAdapter", "get item error, media items size[%d], adjustPos[%d]", Integer.valueOf(arrayList.size()), Integer.valueOf(size));
        return null;
    }

    public int C() {
        return this.f339700f.size();
    }

    public int F() {
        return this.f339701g.size();
    }

    public ArrayList G() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f339701g.iterator();
        while (it.hasNext()) {
            arrayList.add(((GalleryItem$MediaItem) it.next()).f130043d);
        }
        return arrayList;
    }

    public ArrayList H(int i16) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f339700f.iterator();
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
            if (i16 == 2) {
                if (galleryItem$MediaItem.getType() == i16) {
                    arrayList.add(galleryItem$MediaItem);
                }
            } else if (galleryItem$MediaItem.o()) {
                arrayList.add(galleryItem$MediaItem);
            }
        }
        return arrayList;
    }

    public void I(t0.d dVar) {
        int i16 = 0;
        while (true) {
            ArrayList arrayList = this.f339701g;
            if (i16 >= arrayList.size()) {
                break;
            }
            int iIndexOf = this.f339700f.indexOf((GalleryItem$MediaItem) arrayList.get(i16));
            if (iIndexOf != -1) {
                dVar.add(Integer.valueOf(iIndexOf));
            }
            i16++;
        }
        Iterator it = dVar.iterator();
        while (it.hasNext()) {
            notifyItemChanged(((Integer) it.next()).intValue() + x());
        }
    }

    public void J(GalleryItem$MediaItem galleryItem$MediaItem) {
        ArrayList arrayList = this.f339701g;
        if (arrayList.contains(galleryItem$MediaItem)) {
            ArrayList arrayList2 = new ArrayList();
            for (int iIndexOf = arrayList.indexOf(galleryItem$MediaItem); iIndexOf < arrayList.size(); iIndexOf++) {
                int iIndexOf2 = this.f339700f.indexOf((GalleryItem$MediaItem) arrayList.get(iIndexOf));
                if (iIndexOf2 != -1) {
                    arrayList2.add(Integer.valueOf(iIndexOf2));
                }
            }
            arrayList.remove(galleryItem$MediaItem);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                notifyItemChanged(((Integer) it.next()).intValue() + x());
            }
        }
    }

    public void K(ArrayList arrayList, List list) {
        ArrayList arrayList2 = this.f339701g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumAdapter", "before set selected paths, selected[%s].", arrayList2);
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                GalleryItem$MediaItem galleryItem$MediaItemB = GalleryItem$MediaItem.b(0, 0L, str, "", "");
                if (list != null) {
                    int iIndexOf = list.indexOf(galleryItem$MediaItemB);
                    if (iIndexOf >= 0) {
                        arrayList2.add((GalleryItem$MediaItem) list.get(iIndexOf));
                    } else {
                        String strC = mt4.g.c(str);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumAdapter", "media item no exist on preview items.", null);
                        int iIndexOf2 = arrayList3.indexOf(galleryItem$MediaItemB);
                        if (iIndexOf2 >= 0) {
                            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) arrayList3.get(iIndexOf2);
                            if (galleryItem$MediaItem.getType() == 6) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumAdapter", "setSelectedMediaPaths >> previewList is no exist in other folder mediaId: %d", Long.valueOf(galleryItem$MediaItem.f130047h));
                                arrayList2.add(galleryItem$MediaItem);
                            }
                        }
                        if (str.toLowerCase().endsWith("mp4")) {
                            arrayList2.add(GalleryItem$MediaItem.b(2, 0L, str, "", ""));
                        } else {
                            if (x8.K0(strC)) {
                                strC = "";
                            }
                            arrayList2.add(GalleryItem$MediaItem.b(1, 0L, str, "", strC));
                        }
                    }
                }
            }
        }
    }

    public final void L(String str) {
        Context context = this.f339699e;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.t(str);
        r1Var.n(context.getString(R.string.fil));
        r1Var.l(new a$$a());
        r1Var.o();
        if (this.A) {
            com.tencent.mm.sdk.platformtools.x3.i(new b(this), 200L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:355:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x043e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M(int r23, com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem r24, android.view.View r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qt2.a.M(int, com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem, android.view.View):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return x() + this.f339710s.size() + C();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        LinkedList linkedList = this.f339709r;
        if (i16 < linkedList.size()) {
            return ((r) linkedList.get(i16)).f339993a;
        }
        int itemCount = getItemCount();
        LinkedList linkedList2 = this.f339710s;
        if (i16 < itemCount - linkedList2.size()) {
            return 1;
        }
        int itemCount2 = i16 - (getItemCount() - linkedList2.size());
        if (linkedList2.size() > itemCount2) {
            return ((q) linkedList2.get(itemCount2)).f339969a;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AlbumAdapter", "getItemViewType: pos=%d, get footer type error", Integer.valueOf(i16));
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03ad  */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v42 */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r38, int r39) {
        /*
            Method dump skipped, instructions count: 2053
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qt2.a.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        Context context = this.f339699e;
        return i16 != 0 ? (i16 == 2 || i16 == 3) ? new v(LayoutInflater.from(context).inflate(R.layout.bdk, viewGroup, false)) : i16 != 4 ? new n(LayoutInflater.from(context).inflate(R.layout.cie, viewGroup, false)) : new x(LayoutInflater.from(context).inflate(R.layout.an_, viewGroup, false)) : new p(LayoutInflater.from(context).inflate(R.layout.o_, viewGroup, false));
    }

    public void w(r rVar) {
        if (rVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AlbumAdapter", "addHeader error, header is null", null);
            return;
        }
        LinkedList linkedList = this.f339709r;
        linkedList.remove(rVar);
        linkedList.add(rVar);
    }

    public int x() {
        return this.f339709r.size();
    }

    public String y(int i16) {
        LinkedList linkedList = this.f339709r;
        if (i16 < linkedList.size()) {
            i16 = linkedList.size();
        }
        GalleryItem$MediaItem galleryItem$MediaItemA = A(i16);
        if (galleryItem$MediaItemA == null) {
            return "";
        }
        if (!x8.K0(galleryItem$MediaItemA.f130054r)) {
            return galleryItem$MediaItemA.f130054r;
        }
        return com.tencent.mm.ui.gridviewheaders.a.e().d(new Date(galleryItem$MediaItemA.f130048i), this.f339699e);
    }
}
