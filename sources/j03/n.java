package j03;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.repairer.config.albumpicker.RepairerConfigAlbumItemDebugLabel;
import com.tencent.mm.sdk.platformtools.m2;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import v55.c1;

/* loaded from: classes10.dex */
public class n extends c2 {

    /* renamed from: e */
    public final Context f275321e;

    /* renamed from: h */
    public final j f275324h;

    /* renamed from: m */
    public int f275326m;

    /* renamed from: s */
    public final boolean f275332s;

    /* renamed from: t */
    public final View.OnLongClickListener f275333t;

    /* renamed from: u */
    public final View.OnClickListener f275334u;

    /* renamed from: v */
    public k f275335v;

    /* renamed from: w */
    public final View.OnClickListener f275336w;

    /* renamed from: d */
    public int f275320d = 9;

    /* renamed from: f */
    public final ArrayList f275322f = new ArrayList();

    /* renamed from: g */
    public final ArrayList f275323g = new ArrayList();

    /* renamed from: i */
    public final SimpleDateFormat f275325i = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

    /* renamed from: n */
    public final LinkedList f275327n = new LinkedList();

    /* renamed from: o */
    public final LinkedList f275328o = new LinkedList();

    /* renamed from: p */
    public boolean f275329p = false;

    /* renamed from: q */
    public boolean f275330q = false;

    /* renamed from: r */
    public boolean f275331r = true;

    public n(Context context, j jVar) {
        this.f275332s = false;
        b bVar = new b(this);
        this.f275333t = new d(this);
        this.f275334u = new e(this);
        this.f275336w = new f(this);
        this.f275321e = context;
        this.f275324h = jVar;
        e75.e.E.a(context, bVar, new a(this, context));
        this.f275332s = c1.f378898a.g(new RepairerConfigAlbumItemDebugLabel()) == 1;
        for (int i16 = 0; i16 < 32; i16++) {
            this.f275322f.add(new GalleryItem$ImageMediaItem());
        }
        notifyDataSetChanged();
    }

    public void A(int i16) {
        Iterator it = this.f275327n.iterator();
        while (it.hasNext()) {
            if (((i) it.next()).f275319a == i16) {
                it.remove();
            }
        }
    }

    public void C(int i16) {
        if (y() > i16) {
            v();
        } else if ((i16 == 1 || this.f275320d == 1) && !this.f275331r) {
            notifyDataSetChanged();
        }
        this.f275320d = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(int r12, com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j03.n.F(int, com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem, android.view.View):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return w() + this.f275328o.size() + this.f275322f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        LinkedList linkedList = this.f275327n;
        if (i16 < linkedList.size()) {
            return ((i) linkedList.get(i16)).f275319a;
        }
        int itemCount = getItemCount();
        LinkedList linkedList2 = this.f275328o;
        if (i16 < itemCount - linkedList2.size()) {
            return 1;
        }
        int itemCount2 = i16 - (getItemCount() - linkedList2.size());
        if (linkedList2.size() <= itemCount2) {
            m2.e("LiteAppAlbumAdapter", "getItemViewType: pos=%d, get footer type error", Integer.valueOf(i16));
            return -1;
        }
        s.e.a(linkedList2.get(itemCount2));
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x054b  */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r33, int r34) {
        /*
            Method dump skipped, instructions count: 1373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j03.n.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        m2.j("LiteAppAlbumAdapter", "onCreateViewHolder: viewType=%d", Integer.valueOf(i16));
        Context context = this.f275321e;
        return i16 != 2 ? new h(LayoutInflater.from(context).inflate(R.layout.e9k, viewGroup, false)) : new m(LayoutInflater.from(context).inflate(R.layout.e9h, viewGroup, false));
    }

    public void v() {
        this.f275323g.clear();
        notifyDataSetChanged();
        ((p) this.f275324h).m(y(), 0, 0, 1);
    }

    public int w() {
        return this.f275327n.size();
    }

    public GalleryItem$MediaItem x(int i16) {
        LinkedList linkedList = this.f275327n;
        if (i16 < linkedList.size()) {
            m2.j("LiteAppAlbumAdapter", "get header, pos[%d]", Integer.valueOf(i16));
            return null;
        }
        int iW = w();
        ArrayList arrayList = this.f275322f;
        if (i16 >= iW + arrayList.size()) {
            m2.j("LiteAppAlbumAdapter", "get footer, pos[%d]", Integer.valueOf(i16));
            return null;
        }
        int size = i16 - linkedList.size();
        if (size < arrayList.size()) {
            return (GalleryItem$MediaItem) arrayList.get(size);
        }
        m2.s("LiteAppAlbumAdapter", "get item error, media items size[%d], adjustPos[%d]", Integer.valueOf(arrayList.size()), Integer.valueOf(size));
        return null;
    }

    public int y() {
        return this.f275323g.size();
    }
}
