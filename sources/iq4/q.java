package iq4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$TimeMediaItem;
import com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI;
import com.tencent.mm.pluginsdk.ui.v0;
import com.tencent.mm.repairer.config.chatting.RepairerConfigFileSelectorMaxCount;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.m0;
import ph5.n0;
import qp4.m1;

/* loaded from: classes10.dex */
public final class q extends cq4.b {

    /* renamed from: d, reason: collision with root package name */
    public final FileSelectorUI f272047d;

    /* renamed from: e, reason: collision with root package name */
    public final c f272048e;

    /* renamed from: f, reason: collision with root package name */
    public int f272049f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f272050g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f272051h;

    /* renamed from: i, reason: collision with root package name */
    public final int f272052i;

    /* renamed from: m, reason: collision with root package name */
    public final SimpleDateFormat f272053m;

    /* renamed from: n, reason: collision with root package name */
    public final View.OnLongClickListener f272054n;

    /* renamed from: o, reason: collision with root package name */
    public final View.OnClickListener f272055o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f272056p;

    /* renamed from: q, reason: collision with root package name */
    public d f272057q;

    /* renamed from: r, reason: collision with root package name */
    public final View.OnClickListener f272058r;

    public q(FileSelectorUI mContext, c cVar) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f272047d = mContext;
        this.f272048e = cVar;
        this.f272049f = qy1.d.g().c(new RepairerConfigFileSelectorMaxCount());
        this.f272050g = new ArrayList();
        this.f272051h = new ArrayList();
        this.f272052i = 10;
        this.f272053m = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        this.f272054n = new m(this);
        this.f272055o = new p(this);
        this.f272056p = oh5.h.a(l.f272042d);
        this.f272058r = new k(this);
        notifyDataSetChanged();
    }

    public final ArrayList A() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f272051h.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            arrayList.add(((GalleryItem$MediaItem) next).f130043d);
        }
        return arrayList;
    }

    public final void C(GalleryItem$MediaItem galleryItem$MediaItem) {
        ArrayList arrayList = this.f272051h;
        if (n0.M(arrayList, galleryItem$MediaItem)) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            for (int iA0 = n0.a0(arrayList, galleryItem$MediaItem); iA0 < size; iA0++) {
                Object obj = arrayList.get(iA0);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                int iIndexOf = this.f272050g.indexOf((GalleryItem$MediaItem) obj);
                if (iIndexOf != -1) {
                    arrayList2.add(Integer.valueOf(iIndexOf));
                }
            }
            m0.a(arrayList).remove(galleryItem$MediaItem);
            FileSelectorUI activity = this.f272047d;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((jq4.m) z.f207384a.a(activity).a(jq4.m.class)).f282337i.remove(new v0(null, galleryItem$MediaItem, null, 5, null));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                notifyItemChanged(((Number) next).intValue());
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f272050g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 5 == ((GalleryItem$MediaItem) this.f272050g.get(i16)).getType() ? 2 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ef  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r25, int r26) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iq4.q.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        FileSelectorUI fileSelectorUI = this.f272047d;
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(fileSelectorUI).inflate(R.layout.f44866ad0, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new b(viewInflate);
        }
        if (i16 != 2) {
            View viewInflate2 = LayoutInflater.from(fileSelectorUI).inflate(R.layout.f44866ad0, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            return new b(viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(fileSelectorUI).inflate(R.layout.f44867ad1, parent, false);
        kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
        return new j(viewInflate3);
    }

    public final ArrayList v(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
                if (5 != galleryItem$MediaItem.getType()) {
                    arrayList.add(galleryItem$MediaItem);
                }
            }
        }
        return arrayList;
    }

    public final ArrayList w(List list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        String str = "";
        for (int i16 = 0; i16 < size; i16++) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) list.get(i16);
            String strA = m1.a(this.f272047d, galleryItem$MediaItem.f130048i);
            kotlin.jvm.internal.o.f(strA, "anotherFormatTimeInList(...)");
            if (!kotlin.jvm.internal.o.b(str, strA)) {
                GalleryItem$TimeMediaItem galleryItem$TimeMediaItem = new GalleryItem$TimeMediaItem();
                galleryItem$TimeMediaItem.f130049m = strA;
                arrayList.add(galleryItem$TimeMediaItem);
                str = strA;
            }
            galleryItem$MediaItem.f130049m = strA;
            arrayList.add(galleryItem$MediaItem);
        }
        return arrayList;
    }

    public final GalleryItem$MediaItem x(int i16) {
        if (i16 < this.f272050g.size()) {
            return (GalleryItem$MediaItem) this.f272050g.get(i16);
        }
        m2.s("MicroMsg.AlbumAdapter", "get item error, media items size[%d], adjustPos[%d]", Integer.valueOf(this.f272050g.size()), Integer.valueOf(i16));
        return null;
    }

    public final int y() {
        return this.f272050g.size();
    }
}
